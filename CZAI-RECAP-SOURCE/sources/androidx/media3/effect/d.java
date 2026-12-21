package androidx.media3.effect;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements VideoFrameProcessingTaskExecutor.Task {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2954a;
    public final /* synthetic */ GlShaderProgram b;

    public /* synthetic */ d(GlShaderProgram glShaderProgram, int i) {
        this.f2954a = i;
        this.b = glShaderProgram;
    }

    @Override // androidx.media3.effect.VideoFrameProcessingTaskExecutor.Task
    public final void run() {
        switch (this.f2954a) {
            case 0:
                this.b.flush();
                break;
            default:
                this.b.signalEndOfCurrentInputStream();
                break;
        }
    }
}
