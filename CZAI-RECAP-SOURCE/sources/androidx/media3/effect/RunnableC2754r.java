package androidx.media3.effect;

/* JADX INFO: renamed from: androidx.media3.effect.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2754r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2967a;
    public final /* synthetic */ Object b;

    public /* synthetic */ RunnableC2754r(Object obj, int i) {
        this.f2967a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2967a) {
            case 0:
                ((ExternalTextureManager) this.b).lambda$restartForceSignalEndOfStreamTimer$8();
                break;
            case 1:
                ((MultipleInputVideoGraph.AnonymousClass1) this.b).lambda$onEnded$1();
                break;
            default:
                ((SingleInputVideoGraph.AnonymousClass1) this.b).lambda$onEnded$3();
                break;
        }
    }
}
