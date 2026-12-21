package a;

/* JADX INFO: renamed from: a.hn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1340hn implements InterfaceC0372Mi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f1927a;
    public final /* synthetic */ InterfaceC0372Mi b;

    public C1340hn(InterfaceC0372Mi interfaceC0372Mi, Throwable th) {
        this.f1927a = th;
        this.b = interfaceC0372Mi;
    }

    @Override // a.InterfaceC0372Mi
    public final Object fold(Object obj, InterfaceC1035du interfaceC1035du) {
        return this.b.fold(obj, interfaceC1035du);
    }

    @Override // a.InterfaceC0372Mi
    public final InterfaceC0321Ki get(InterfaceC0347Li interfaceC0347Li) {
        return this.b.get(interfaceC0347Li);
    }

    @Override // a.InterfaceC0372Mi
    public final InterfaceC0372Mi minusKey(InterfaceC0347Li interfaceC0347Li) {
        return this.b.minusKey(interfaceC0347Li);
    }

    @Override // a.InterfaceC0372Mi
    public final InterfaceC0372Mi plus(InterfaceC0372Mi interfaceC0372Mi) {
        return this.b.plus(interfaceC0372Mi);
    }
}
