package androidx.media3.effect;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements VideoFrameProcessingTaskExecutor.Task {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2964a;
    public final /* synthetic */ ExternalTextureManager b;

    public /* synthetic */ o(ExternalTextureManager externalTextureManager, int i) {
        this.f2964a = i;
        this.b = externalTextureManager;
    }

    @Override // androidx.media3.effect.VideoFrameProcessingTaskExecutor.Task
    public final void run() {
        switch (this.f2964a) {
            case 0:
                this.b.lambda$new$0();
                break;
            case 1:
                this.b.lambda$onReadyToAcceptInputFrame$4();
                break;
            case 2:
                this.b.lambda$signalEndOfCurrentInputStream$7();
                break;
            case 3:
                this.b.lambda$registerInputFrame$6();
                break;
            case 4:
                this.b.lambda$onInputFrameProcessed$5();
                break;
            default:
                this.b.forceSignalEndOfStream();
                break;
        }
    }
}
