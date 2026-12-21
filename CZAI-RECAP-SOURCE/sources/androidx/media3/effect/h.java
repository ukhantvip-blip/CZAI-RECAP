package androidx.media3.effect;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements VideoFrameProcessingTaskExecutor.Task {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2957a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h(Object obj, long j, int i) {
        this.f2957a = i;
        this.c = obj;
        this.b = j;
    }

    @Override // androidx.media3.effect.VideoFrameProcessingTaskExecutor.Task
    public final void run() {
        switch (this.f2957a) {
            case 0:
                ((DefaultVideoCompositor) this.c).lambda$releaseOutputTexture$0(this.b);
                break;
            case 1:
                ((DefaultVideoFrameProcessor) this.c).lambda$renderOutputFrame$4(this.b);
                break;
            default:
                ((FinalShaderProgramWrapper) this.c).lambda$releaseOutputTexture$1(this.b);
                break;
        }
    }
}
