package androidx.media3.effect;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements VideoFrameProcessingTaskExecutor.Task {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2956a;
    public final /* synthetic */ DefaultVideoCompositor b;

    public /* synthetic */ g(DefaultVideoCompositor defaultVideoCompositor, int i) {
        this.f2956a = i;
        this.b = defaultVideoCompositor;
    }

    @Override // androidx.media3.effect.VideoFrameProcessingTaskExecutor.Task
    public final void run() {
        switch (this.f2956a) {
            case 0:
                this.b.setupGlObjects();
                break;
            case 1:
                this.b.releaseGlObjects();
                break;
            default:
                this.b.maybeComposite();
                break;
        }
    }
}
