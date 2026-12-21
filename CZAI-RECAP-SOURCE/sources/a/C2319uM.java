package a;

/* JADX INFO: renamed from: a.uM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2319uM extends PA implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2608a;
    public final /* synthetic */ BM b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2319uM(BM bm, int i) {
        super(0);
        this.f2608a = i;
        this.b = bm;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f2608a) {
            case 0:
                this.b.c();
                break;
            case 1:
                this.b.b();
                break;
            default:
                this.b.c();
                break;
        }
        return C2258tb0.f2566a;
    }
}
