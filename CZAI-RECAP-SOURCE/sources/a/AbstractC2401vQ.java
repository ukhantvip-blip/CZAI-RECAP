package a;

/* JADX INFO: renamed from: a.vQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2401vQ {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2670a;
    public int b;
    public long c = AbstractC1194fx.a(0, 0);
    public long d = AbstractC2479wQ.f2728a;
    public long e;

    public AbstractC2401vQ() {
        int i = C0725Zx.c;
        this.e = C0725Zx.b;
    }

    public final void B0(long j) {
        if (C0397Nh.b(this.d, j)) {
            return;
        }
        this.d = j;
        n0();
    }

    public abstract int h0(C0385Mv c0385Mv);

    public int k0() {
        return (int) (this.c & 4294967295L);
    }

    public Object l() {
        return null;
    }

    public int m0() {
        return (int) (this.c >> 32);
    }

    public final void n0() {
        this.f2670a = AbstractC2205sx.z((int) (this.c >> 32), C0397Nh.j(this.d), C0397Nh.h(this.d));
        int iZ = AbstractC2205sx.z((int) (this.c & 4294967295L), C0397Nh.i(this.d), C0397Nh.g(this.d));
        this.b = iZ;
        int i = this.f2670a;
        long j = this.c;
        this.e = AbstractC2438vw.d((i - ((int) (j >> 32))) / 2, (iZ - ((int) (j & 4294967295L))) / 2);
    }

    public abstract void o0(long j, float f, InterfaceC0721Zt interfaceC0721Zt);

    public final void q0(long j) {
        if (C1351hy.a(this.c, j)) {
            return;
        }
        this.c = j;
        n0();
    }
}
