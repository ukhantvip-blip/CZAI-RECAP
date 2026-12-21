package a;

/* JADX INFO: renamed from: a.Ci, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0113Ci extends PA implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f261a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0113Ci(C1837o80 c1837o80, C0460Ps c0460Ps, boolean z) {
        super(0);
        this.c = c1837o80;
        this.d = c0460Ps;
        this.b = z;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        O30 o30;
        switch (this.f261a) {
            case 0:
                boolean z = !this.b;
                C1837o80 c1837o80 = (C1837o80) this.c;
                if (!c1837o80.b()) {
                    ((C0460Ps) this.d).a();
                } else if (z && (o30 = c1837o80.c) != null) {
                    ((C0609Vl) o30).a();
                }
                return Boolean.TRUE;
            default:
                if (this.b) {
                    C1164fY c1164fY = (C1164fY) this.c;
                    c1164fY.getClass();
                    String str = (String) this.d;
                    AbstractC0155Dy.u(str, "key");
                    c1164fY.f1818a.f(str);
                }
                return C2258tb0.f2566a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0113Ci(boolean z, C1164fY c1164fY, String str) {
        super(0);
        this.b = z;
        this.c = c1164fY;
        this.d = str;
    }
}
