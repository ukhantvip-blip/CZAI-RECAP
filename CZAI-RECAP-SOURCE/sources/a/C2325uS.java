package a;

/* JADX INFO: renamed from: a.uS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2325uS implements InterfaceC2247tS, ZI {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0372Mi f2612a;
    public final /* synthetic */ ZI b;

    public C2325uS(ZI zi, InterfaceC0372Mi interfaceC0372Mi) {
        this.f2612a = interfaceC0372Mi;
        this.b = zi;
    }

    @Override // a.InterfaceC2608y40
    public final Object getValue() {
        return this.b.getValue();
    }

    @Override // a.InterfaceC0658Xi
    public final InterfaceC0372Mi k() {
        return this.f2612a;
    }

    @Override // a.ZI
    public final void setValue(Object obj) {
        this.b.setValue(obj);
    }
}
