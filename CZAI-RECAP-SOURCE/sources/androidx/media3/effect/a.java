package androidx.media3.effect;

import androidx.media3.common.VideoFrameProcessingException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements VideoFrameProcessingTaskExecutor.Task {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2951a;
    public final /* synthetic */ BitmapTextureManager b;

    public /* synthetic */ a(BitmapTextureManager bitmapTextureManager, int i) {
        this.f2951a = i;
        this.b = bitmapTextureManager;
    }

    @Override // androidx.media3.effect.VideoFrameProcessingTaskExecutor.Task
    public final void run() throws VideoFrameProcessingException {
        switch (this.f2951a) {
            case 0:
                this.b.lambda$onReadyToAcceptInputFrame$0();
                break;
            case 1:
                this.b.lambda$signalEndOfCurrentInputStream$2();
                break;
            default:
                this.b.lambda$release$3();
                break;
        }
    }
}
