package a;

/* JADX INFO: renamed from: a.gD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1221gD implements GC {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0721Zt f1858a;
    public final InterfaceC0721Zt b;
    public final InterfaceC1191fu c;

    public C1221gD(InterfaceC0721Zt interfaceC0721Zt, InterfaceC0721Zt interfaceC0721Zt2, C0319Kg c0319Kg) {
        this.f1858a = interfaceC0721Zt;
        this.b = interfaceC0721Zt2;
        this.c = c0319Kg;
    }

    @Override // a.GC
    public final InterfaceC0721Zt getKey() {
        return this.f1858a;
    }

    @Override // a.GC
    public final InterfaceC0721Zt getType() {
        return this.b;
    }
}
