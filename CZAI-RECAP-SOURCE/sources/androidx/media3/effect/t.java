package androidx.media3.effect;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2969a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t(Object obj, long j, int i) {
        this.f2969a = i;
        this.c = obj;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2969a) {
            case 0:
                ((FinalShaderProgramWrapper) this.c).lambda$queueInputFrame$0(this.b);
                break;
            default:
                ((SingleInputVideoGraph.AnonymousClass1) this.c).lambda$onOutputFrameAvailableForRendering$1(this.b);
                break;
        }
    }
}
