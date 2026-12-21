package androidx.media3.effect;

import a.AbstractC0386Mw;
import a.AbstractC2439vx;
import a.C0309Jw;
import a.C0648Wy;
import a.C0674Xy;
import a.C2746zs;
import a.InterfaceC2168sR;
import a.WU;
import android.content.Context;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.SparseArray;
import androidx.media3.common.C;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.GlObjectsProvider;
import androidx.media3.common.GlTextureInfo;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.GlProgram;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.LongArrayQueue;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.recapai.app.data.render.OverlayBlend;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class DefaultVideoCompositor implements VideoCompositor {
    private static final String TAG = "DefaultVideoCompositor";
    private static final String THREAD_NAME = "Effect:DefaultVideoCompositor:GlThread";
    private boolean allInputsEnded;
    private final CompositorGlProgram compositorGlProgram;
    private ColorInfo configuredColorInfo;
    private EGLContext eglContext;
    private EGLDisplay eglDisplay;
    private final GlObjectsProvider glObjectsProvider;
    private final VideoCompositor.Listener listener;
    private final TexturePool outputTexturePool;
    private final LongArrayQueue outputTextureTimestamps;
    private EGLSurface placeholderEglSurface;
    private final VideoCompositorSettings settings;
    private final LongArrayQueue syncObjects;
    private final GlTextureProducer.Listener textureOutputListener;
    private final VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor;
    private int primaryInputIndex = -1;
    private final SparseArray<InputSource> inputSources = new SparseArray<>();

    public static final class CompositorGlProgram {
        private static final String FRAGMENT_SHADER_PATH = "shaders/fragment_shader_alpha_scale_es2.glsl";
        private static final String TAG = "CompositorGlProgram";
        private static final String VERTEX_SHADER_PATH = "shaders/vertex_shader_transformation_es2.glsl";
        private final Context context;
        private GlProgram glProgram;
        private final OverlayMatrixProvider overlayMatrixProvider = new OverlayMatrixProvider();

        public CompositorGlProgram(Context context) {
            this.context = context;
        }

        private void blendOntoFocusedTexture(InputFrameInfo inputFrameInfo) {
            GlProgram glProgram = (GlProgram) Assertions.checkNotNull(this.glProgram);
            GlTextureInfo glTextureInfo = inputFrameInfo.texture;
            glProgram.setSamplerTexIdUniform("uTexSampler", glTextureInfo.texId, 0);
            glProgram.setFloatsUniform("uTransformationMatrix", this.overlayMatrixProvider.getTransformationMatrix(new Size(glTextureInfo.width, glTextureInfo.height), inputFrameInfo.overlaySettings));
            glProgram.setFloatUniform("uAlphaScale", inputFrameInfo.overlaySettings.alphaScale);
            glProgram.bindAttributesAndUniforms();
            GLES20.glDrawArrays(5, 0, 4);
            GlUtil.checkGlError();
        }

        private void ensureConfigured() throws VideoFrameProcessingException {
            if (this.glProgram != null) {
                return;
            }
            try {
                GlProgram glProgram = new GlProgram(this.context, VERTEX_SHADER_PATH, FRAGMENT_SHADER_PATH);
                this.glProgram = glProgram;
                glProgram.setBufferAttribute("aFramePosition", GlUtil.getNormalizedCoordinateBounds(), 4);
                this.glProgram.setFloatsUniform("uTexTransformationMatrix", GlUtil.create4x4IdentityMatrix());
            } catch (IOException e) {
                throw new VideoFrameProcessingException(e);
            }
        }

        public void drawFrame(List<InputFrameInfo> list, GlTextureInfo glTextureInfo) throws VideoFrameProcessingException {
            ensureConfigured();
            GlUtil.focusFramebufferUsingCurrentContext(glTextureInfo.fboId, glTextureInfo.width, glTextureInfo.height);
            this.overlayMatrixProvider.configure(new Size(glTextureInfo.width, glTextureInfo.height));
            GlUtil.clearFocusedBuffers();
            ((GlProgram) Assertions.checkNotNull(this.glProgram)).use();
            GLES20.glEnable(3042);
            GLES20.glBlendFuncSeparate(770, OverlayBlend.DST_FACTOR, 1, OverlayBlend.DST_FACTOR);
            GlUtil.checkGlError();
            for (int size = list.size() - 1; size >= 0; size--) {
                blendOntoFocusedTexture(list.get(size));
            }
            GLES20.glDisable(3042);
            GlUtil.checkGlError();
        }

        public void release() {
            try {
                GlProgram glProgram = this.glProgram;
                if (glProgram != null) {
                    glProgram.delete();
                }
            } catch (GlUtil.GlException e) {
                Log.e(TAG, "Error releasing GL Program", e);
            }
        }
    }

    public static final class InputFrameInfo {
        public final OverlaySettings overlaySettings;
        public final long presentationTimeUs;
        public final GlTextureInfo texture;
        public final GlTextureProducer textureProducer;

        public InputFrameInfo(GlTextureProducer glTextureProducer, GlTextureInfo glTextureInfo, long j, OverlaySettings overlaySettings) {
            this.textureProducer = glTextureProducer;
            this.texture = glTextureInfo;
            this.presentationTimeUs = j;
            this.overlaySettings = overlaySettings;
        }
    }

    public static final class InputSource {
        public final Queue<InputFrameInfo> frameInfos = new ArrayDeque();
        public boolean isInputEnded;
    }

    public DefaultVideoCompositor(Context context, GlObjectsProvider glObjectsProvider, VideoCompositorSettings videoCompositorSettings, ExecutorService executorService, VideoCompositor.Listener listener, GlTextureProducer.Listener listener2, int i) {
        this.listener = listener;
        this.textureOutputListener = listener2;
        this.glObjectsProvider = glObjectsProvider;
        this.settings = videoCompositorSettings;
        this.compositorGlProgram = new CompositorGlProgram(context);
        this.outputTexturePool = new TexturePool(false, i);
        this.outputTextureTimestamps = new LongArrayQueue(i);
        this.syncObjects = new LongArrayQueue(i);
        boolean z = executorService == null;
        ExecutorService executorServiceNewSingleThreadExecutor = z ? Util.newSingleThreadExecutor(THREAD_NAME) : (ExecutorService) Assertions.checkNotNull(executorService);
        Objects.requireNonNull(listener);
        VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor = new VideoFrameProcessingTaskExecutor(executorServiceNewSingleThreadExecutor, z, new f(listener, 0));
        this.videoFrameProcessingTaskExecutor = videoFrameProcessingTaskExecutor;
        videoFrameProcessingTaskExecutor.submit(new g(this, 0));
    }

    private synchronized AbstractC0386Mw getFramesToComposite() {
        if (this.outputTexturePool.freeTextureCount() == 0) {
            C2746zs c2746zs = AbstractC0386Mw.b;
            return WU.e;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= this.inputSources.size()) {
                C0309Jw c0309Jw = new C0309Jw(4);
                InputFrameInfo inputFrameInfoElement = this.inputSources.get(this.primaryInputIndex).frameInfos.element();
                c0309Jw.a(inputFrameInfoElement);
                while (true) {
                    if (i >= this.inputSources.size()) {
                        WU wuH = c0309Jw.h();
                        if (wuH.d == this.inputSources.size()) {
                            return wuH;
                        }
                        return WU.e;
                    }
                    if (this.inputSources.keyAt(i) != this.primaryInputIndex) {
                        InputSource inputSourceValueAt = this.inputSources.valueAt(i);
                        if (inputSourceValueAt.frameInfos.size() == 1 && !inputSourceValueAt.isInputEnded) {
                            C2746zs c2746zs2 = AbstractC0386Mw.b;
                            return WU.e;
                        }
                        Iterator<InputFrameInfo> it = inputSourceValueAt.frameInfos.iterator();
                        long j = Long.MAX_VALUE;
                        InputFrameInfo inputFrameInfo = null;
                        while (it.hasNext()) {
                            InputFrameInfo next = it.next();
                            long j2 = next.presentationTimeUs;
                            long jAbs = Math.abs(j2 - inputFrameInfoElement.presentationTimeUs);
                            if (jAbs < j) {
                                inputFrameInfo = next;
                                j = jAbs;
                            }
                            if (j2 > inputFrameInfoElement.presentationTimeUs || (!it.hasNext() && inputSourceValueAt.isInputEnded)) {
                                c0309Jw.a((InputFrameInfo) Assertions.checkNotNull(inputFrameInfo));
                                break;
                            }
                        }
                    }
                    i++;
                }
            } else {
                if (this.inputSources.valueAt(i2).frameInfos.isEmpty()) {
                    C2746zs c2746zs3 = AbstractC0386Mw.b;
                    return WU.e;
                }
                i2++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$releaseExcessFramesInSecondaryStream$1(long j, InputFrameInfo inputFrameInfo) {
        return inputFrameInfo.presentationTimeUs <= j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void maybeComposite() {
        try {
            AbstractC0386Mw framesToComposite = getFramesToComposite();
            if (framesToComposite.isEmpty()) {
                return;
            }
            InputFrameInfo inputFrameInfo = (InputFrameInfo) framesToComposite.get(this.primaryInputIndex);
            C0309Jw c0309Jw = new C0309Jw();
            for (int i = 0; i < framesToComposite.size(); i++) {
                GlTextureInfo glTextureInfo = ((InputFrameInfo) framesToComposite.get(i)).texture;
                c0309Jw.c(new Size(glTextureInfo.width, glTextureInfo.height));
            }
            Size outputSize = this.settings.getOutputSize(c0309Jw.h());
            this.outputTexturePool.ensureConfigured(this.glObjectsProvider, outputSize.getWidth(), outputSize.getHeight());
            GlTextureInfo glTextureInfoUseTexture = this.outputTexturePool.useTexture();
            long j = inputFrameInfo.presentationTimeUs;
            this.outputTextureTimestamps.add(j);
            this.compositorGlProgram.drawFrame(framesToComposite, glTextureInfoUseTexture);
            long jCreateGlSyncFence = GlUtil.createGlSyncFence();
            this.syncObjects.add(jCreateGlSyncFence);
            this.textureOutputListener.onTextureRendered(this, glTextureInfoUseTexture, j, jCreateGlSyncFence);
            InputSource inputSource = this.inputSources.get(this.primaryInputIndex);
            releaseFrames(inputSource, 1);
            releaseExcessFramesInAllSecondaryStreams();
            if (this.allInputsEnded && inputSource.frameInfos.isEmpty()) {
                this.listener.onEnded();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void releaseExcessFramesInAllSecondaryStreams() {
        for (int i = 0; i < this.inputSources.size(); i++) {
            if (this.inputSources.keyAt(i) != this.primaryInputIndex) {
                releaseExcessFramesInSecondaryStream(this.inputSources.valueAt(i));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [androidx.media3.effect.i] */
    private synchronized void releaseExcessFramesInSecondaryStream(InputSource inputSource) {
        int iD;
        InputSource inputSource2 = this.inputSources.get(this.primaryInputIndex);
        if (inputSource2.frameInfos.isEmpty() && inputSource2.isInputEnded) {
            releaseFrames(inputSource, inputSource.frameInfos.size());
            return;
        }
        InputFrameInfo inputFrameInfoPeek = inputSource2.frameInfos.peek();
        final long j = inputFrameInfoPeek != null ? inputFrameInfoPeek.presentationTimeUs : C.TIME_UNSET;
        Queue<InputFrameInfo> queue = inputSource.frameInfos;
        ?? r3 = new InterfaceC2168sR() { // from class: androidx.media3.effect.i
            @Override // a.InterfaceC2168sR
            public final boolean apply(Object obj) {
                return DefaultVideoCompositor.lambda$releaseExcessFramesInSecondaryStream$1(j, (DefaultVideoCompositor.InputFrameInfo) obj);
            }
        };
        queue.getClass();
        Iterable c0648Wy = new C0648Wy(queue, r3);
        if (c0648Wy instanceof Collection) {
            iD = ((Collection) c0648Wy).size();
        } else {
            Iterator it = c0648Wy.iterator();
            long j2 = 0;
            while (true) {
                C0674Xy c0674Xy = (C0674Xy) it;
                if (!c0674Xy.hasNext()) {
                    break;
                }
                c0674Xy.next();
                j2++;
            }
            iD = AbstractC2439vx.D(j2);
        }
        releaseFrames(inputSource, Math.max(iD - 1, 0));
    }

    private synchronized void releaseFrames(InputSource inputSource, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            InputFrameInfo inputFrameInfoRemove = inputSource.frameInfos.remove();
            inputFrameInfoRemove.textureProducer.releaseOutputTexture(inputFrameInfoRemove.presentationTimeUs);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseGlObjects() {
        try {
            try {
                try {
                    this.compositorGlProgram.release();
                    this.outputTexturePool.deleteAllTextures();
                    GlUtil.destroyEglSurface(this.eglDisplay, this.placeholderEglSurface);
                    this.glObjectsProvider.release((EGLDisplay) Assertions.checkNotNull(this.eglDisplay));
                } catch (GlUtil.GlException e) {
                    Log.e(TAG, "Error releasing GL objects", e);
                }
            } catch (GlUtil.GlException e2) {
                Log.e(TAG, "Error releasing GL resources", e2);
                this.glObjectsProvider.release((EGLDisplay) Assertions.checkNotNull(this.eglDisplay));
            }
        } catch (Throwable th) {
            try {
                this.glObjectsProvider.release((EGLDisplay) Assertions.checkNotNull(this.eglDisplay));
            } catch (GlUtil.GlException e3) {
                Log.e(TAG, "Error releasing GL objects", e3);
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: releaseOutputTextureInternal, reason: merged with bridge method [inline-methods] */
    public synchronized void lambda$releaseOutputTexture$0(long j) {
        while (this.outputTexturePool.freeTextureCount() < this.outputTexturePool.capacity() && this.outputTextureTimestamps.element() <= j) {
            try {
                this.outputTexturePool.freeTexture();
                this.outputTextureTimestamps.remove();
                GlUtil.deleteSyncObject(this.syncObjects.remove());
            } catch (Throwable th) {
                throw th;
            }
        }
        maybeComposite();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupGlObjects() {
        EGLDisplay defaultEglDisplay = GlUtil.getDefaultEglDisplay();
        this.eglDisplay = defaultEglDisplay;
        EGLContext eGLContextCreateEglContext = this.glObjectsProvider.createEglContext(defaultEglDisplay, 2, GlUtil.EGL_CONFIG_ATTRIBUTES_RGBA_8888);
        this.eglContext = eGLContextCreateEglContext;
        this.placeholderEglSurface = this.glObjectsProvider.createFocusedPlaceholderEglSurface(eGLContextCreateEglContext, this.eglDisplay);
    }

    @Override // androidx.media3.effect.VideoCompositor
    public synchronized void queueInputTexture(int i, GlTextureProducer glTextureProducer, GlTextureInfo glTextureInfo, ColorInfo colorInfo, long j) {
        try {
            Assertions.checkState(Util.contains(this.inputSources, i));
            InputSource inputSource = this.inputSources.get(i);
            Assertions.checkState(!inputSource.isInputEnded);
            Assertions.checkStateNotNull(Boolean.valueOf(!ColorInfo.isTransferHdr(colorInfo)), "HDR input is not supported.");
            if (this.configuredColorInfo == null) {
                this.configuredColorInfo = colorInfo;
            }
            Assertions.checkState(this.configuredColorInfo.equals(colorInfo), "Mixing different ColorInfos is not supported.");
            inputSource.frameInfos.add(new InputFrameInfo(glTextureProducer, glTextureInfo, j, this.settings.getOverlaySettings(i, j)));
            if (i == this.primaryInputIndex) {
                releaseExcessFramesInAllSecondaryStreams();
            } else {
                releaseExcessFramesInSecondaryStream(inputSource);
            }
            this.videoFrameProcessingTaskExecutor.submit(new g(this, 2));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // androidx.media3.effect.VideoCompositor
    public synchronized void registerInputSource(int i) {
        Assertions.checkState(!Util.contains(this.inputSources, i));
        this.inputSources.put(i, new InputSource());
        if (this.primaryInputIndex == -1) {
            this.primaryInputIndex = i;
        }
    }

    @Override // androidx.media3.effect.VideoCompositor
    public synchronized void release() {
        Assertions.checkState(this.allInputsEnded);
        try {
            this.videoFrameProcessingTaskExecutor.release(new g(this, 1));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
    }

    @Override // androidx.media3.effect.GlTextureProducer
    public void releaseOutputTexture(long j) {
        this.videoFrameProcessingTaskExecutor.submit(new h(this, j, 0));
    }

    @Override // androidx.media3.effect.VideoCompositor
    public synchronized void signalEndOfInputSource(int i) {
        try {
            Assertions.checkState(Util.contains(this.inputSources, i));
            boolean z = false;
            Assertions.checkState(this.primaryInputIndex != -1);
            this.inputSources.get(i).isInputEnded = true;
            int i2 = 0;
            while (true) {
                if (i2 >= this.inputSources.size()) {
                    z = true;
                    break;
                } else if (!this.inputSources.valueAt(i2).isInputEnded) {
                    break;
                } else {
                    i2++;
                }
            }
            this.allInputsEnded = z;
            if (this.inputSources.get(this.primaryInputIndex).frameInfos.isEmpty()) {
                if (i == this.primaryInputIndex) {
                    releaseExcessFramesInAllSecondaryStreams();
                }
                if (z) {
                    this.listener.onEnded();
                    return;
                }
            }
            if (i != this.primaryInputIndex && this.inputSources.get(i).frameInfos.size() == 1) {
                this.videoFrameProcessingTaskExecutor.submit(new g(this, 2));
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
