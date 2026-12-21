package a;

/* JADX INFO: renamed from: a.eF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1067eF extends PA implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1757a;
    public final /* synthetic */ E70 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1067eF(E70 e70, int i) {
        super(0);
        this.f1757a = i;
        this.b = e70;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f1757a) {
            case 0:
                this.b.a();
                break;
            default:
                this.b.d();
                break;
        }
        return C2258tb0.f2566a;
    }
}
