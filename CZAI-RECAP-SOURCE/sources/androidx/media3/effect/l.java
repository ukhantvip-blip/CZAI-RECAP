package androidx.media3.effect;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements VideoFrameProcessingTaskExecutor.Task {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2961a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l(Object obj, int i) {
        this.f2961a = i;
        this.b = obj;
    }

    @Override // androidx.media3.effect.VideoFrameProcessingTaskExecutor.Task
    public final void run() {
        switch (this.f2961a) {
            case 0:
                ((CountDownLatch) this.b).countDown();
                break;
            case 1:
                ((FinalShaderProgramWrapper) this.b).flush();
                break;
            case 2:
                ((DefaultVideoFrameProcessor) this.b).releaseGlObjects();
                break;
            case 3:
                ((TexIdTextureManager) this.b).lambda$signalEndOfCurrentInputStream$2();
                break;
            case 4:
                ((FrameConsumptionManager) this.b).onReadyToAcceptInputFrame();
                break;
            default:
                ((TextureManager) this.b).flush();
                break;
        }
    }
}
