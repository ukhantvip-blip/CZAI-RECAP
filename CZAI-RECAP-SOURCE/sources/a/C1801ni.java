package a;

/* JADX INFO: renamed from: a.ni, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1801ni extends FH implements VZ {
    public boolean p;
    public final boolean q;
    public InterfaceC0721Zt r;

    public C1801ni(boolean z, boolean z2, InterfaceC0721Zt interfaceC0721Zt) {
        this.p = z;
        this.q = z2;
        this.r = interfaceC0721Zt;
    }

    @Override // a.VZ
    public final void B(InterfaceC1121f00 interfaceC1121f00) {
        this.r.invoke(interfaceC1121f00);
    }

    @Override // a.VZ
    public final boolean h0() {
        return this.q;
    }

    @Override // a.VZ
    public final boolean k0() {
        return this.p;
    }
}
