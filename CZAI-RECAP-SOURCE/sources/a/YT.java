package a;

/* JADX INFO: loaded from: classes.dex */
public final class YT {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1446a;
    public C2345uh b;
    public O3 c;
    public InterfaceC1035du d;
    public int e;
    public PI f;
    public UI g;

    public YT(C2345uh c2345uh) {
        this.b = c2345uh;
    }

    public final boolean a() {
        if (this.b == null) {
            return false;
        }
        O3 o3 = this.c;
        return o3 != null ? o3.a() : false;
    }

    public final int b(Object obj) {
        int iP;
        C2345uh c2345uh = this.b;
        if (c2345uh == null || (iP = c2345uh.p(this, obj)) == 0) {
            return 1;
        }
        return iP;
    }

    public final void c(boolean z) {
        if (z) {
            this.f1446a |= 32;
        } else {
            this.f1446a &= -33;
        }
    }

    public final void d(InterfaceC1035du interfaceC1035du) {
        this.d = interfaceC1035du;
    }
}
