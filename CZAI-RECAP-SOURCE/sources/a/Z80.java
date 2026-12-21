package a;

/* JADX INFO: loaded from: classes2.dex */
public final class Z80 implements InterfaceC0321Ki {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1485a;
    public final ThreadLocal b;
    public final C0827b90 c;

    public Z80(Integer num, ThreadLocal threadLocal) {
        this.f1485a = num;
        this.b = threadLocal;
        this.c = new C0827b90(threadLocal);
    }

    public final void c(Object obj) {
        this.b.set(obj);
    }

    public final Object e(InterfaceC0372Mi interfaceC0372Mi) {
        ThreadLocal threadLocal = this.b;
        Object obj = threadLocal.get();
        threadLocal.set(this.f1485a);
        return obj;
    }

    @Override // a.InterfaceC0372Mi
    public final Object fold(Object obj, InterfaceC1035du interfaceC1035du) {
        return interfaceC1035du.invoke(obj, this);
    }

    @Override // a.InterfaceC0372Mi
    public final InterfaceC0321Ki get(InterfaceC0347Li interfaceC0347Li) {
        if (AbstractC0155Dy.n(this.c, interfaceC0347Li)) {
            return this;
        }
        return null;
    }

    @Override // a.InterfaceC0321Ki
    public final InterfaceC0347Li getKey() {
        return this.c;
    }

    @Override // a.InterfaceC0372Mi
    public final InterfaceC0372Mi minusKey(InterfaceC0347Li interfaceC0347Li) {
        return AbstractC0155Dy.n(this.c, interfaceC0347Li) ? C0953cp.f1684a : this;
    }

    @Override // a.InterfaceC0372Mi
    public final InterfaceC0372Mi plus(InterfaceC0372Mi interfaceC0372Mi) {
        return AbstractC0129Cy.L(this, interfaceC0372Mi);
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.f1485a + ", threadLocal = " + this.b + ')';
    }
}
