package androidx.media3.effect;

import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.VideoFrameProcessor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements VideoFrameProcessingTaskExecutor.ErrorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2955a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i) {
        this.f2955a = i;
        this.b = obj;
    }

    @Override // androidx.media3.effect.VideoFrameProcessingTaskExecutor.ErrorListener
    public final void onError(VideoFrameProcessingException videoFrameProcessingException) {
        switch (this.f2955a) {
            case 0:
                ((VideoCompositor.Listener) this.b).onError(videoFrameProcessingException);
                break;
            default:
                ((VideoFrameProcessor.Listener) this.b).onError(videoFrameProcessingException);
                break;
        }
    }
}
