package a;

/* JADX INFO: renamed from: a.vF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2390vF extends AbstractC2323uQ {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2661a;
    public final Object b;

    public /* synthetic */ C2390vF(Object obj, int i) {
        this.f2661a = i;
        this.b = obj;
    }

    @Override // a.AbstractC2323uQ
    public final YA a() {
        switch (this.f2661a) {
            case 0:
                return ((AbstractC2312uF) this.b).getLayoutDirection();
            default:
                return ((R4) ((InterfaceC1076eO) this.b)).getLayoutDirection();
        }
    }

    @Override // a.AbstractC2323uQ
    public final int b() {
        switch (this.f2661a) {
            case 0:
                return ((AbstractC2312uF) this.b).m0();
            default:
                return ((R4) ((InterfaceC1076eO) this.b)).getRoot().B.o.f2670a;
        }
    }
}
