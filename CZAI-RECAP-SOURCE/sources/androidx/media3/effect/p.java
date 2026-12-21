package androidx.media3.effect;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements VideoFrameProcessingTaskExecutor.Task {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2965a;
    public final /* synthetic */ ExternalTextureManager b;
    public final /* synthetic */ CountDownLatch c;

    public /* synthetic */ p(ExternalTextureManager externalTextureManager, CountDownLatch countDownLatch, int i) {
        this.f2965a = i;
        this.b = externalTextureManager;
        this.c = countDownLatch;
    }

    @Override // androidx.media3.effect.VideoFrameProcessingTaskExecutor.Task
    public final void run() {
        switch (this.f2965a) {
            case 0:
                this.b.lambda$releaseAllFramesFromMediaCodec$9(this.c);
                break;
            default:
                this.b.lambda$releaseAllRegisteredFrames$2(this.c);
                break;
        }
    }
}
