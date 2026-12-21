package androidx.media3.effect;

import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Size;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2959a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j(Object obj, int i, Object obj2) {
        this.f2959a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2959a) {
            case 0:
                ((DefaultVideoFrameProcessor) this.b).lambda$configureEffects$5((DefaultVideoFrameProcessor.InputStreamInfo) this.c);
                break;
            case 1:
                ((ExternalTextureManager) this.b).lambda$releaseAllFramesFromMediaCodec$10((CountDownLatch) this.c);
                break;
            case 2:
                ((FinalShaderProgramWrapper) this.b).lambda$ensureConfigured$6((Size) this.c);
                break;
            case 3:
                ((FinalShaderProgramWrapper) this.b).lambda$setOutputSurfaceInfo$3((InterruptedException) this.c);
                break;
            case 4:
                ((FinalShaderProgramWrapper) this.b).lambda$destroyOutputEglSurface$4((GlUtil.GlException) this.c);
                break;
            case 5:
                ((SingleInputVideoGraph.AnonymousClass1) this.b).lambda$onError$2((VideoFrameProcessingException) this.c);
                break;
            default:
                ((VideoFrameProcessingTaskExecutor) this.b).lambda$invoke$0((VideoFrameProcessingTaskExecutor.Task) this.c);
                break;
        }
    }
}
