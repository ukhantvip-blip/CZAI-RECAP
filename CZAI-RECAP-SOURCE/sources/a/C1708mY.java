package a;

/* JADX INFO: renamed from: a.mY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1708mY implements InterfaceC1552kY {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1035du f2186a;
    public final /* synthetic */ InterfaceC0721Zt b;

    public C1708mY(InterfaceC1035du interfaceC1035du, InterfaceC0721Zt interfaceC0721Zt) {
        this.f2186a = interfaceC1035du;
        this.b = interfaceC0721Zt;
    }

    @Override // a.InterfaceC1552kY
    public final Object d(Object obj) {
        return this.b.invoke(obj);
    }

    @Override // a.InterfaceC1552kY
    public final Object e(QX qx, Object obj) {
        return this.f2186a.invoke(qx, obj);
    }
}
