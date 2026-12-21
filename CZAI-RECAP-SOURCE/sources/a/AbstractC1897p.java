package a;

/* JADX INFO: renamed from: a.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1897p implements InterfaceC0321Ki {
    private final InterfaceC0347Li key;

    public AbstractC1897p(InterfaceC0347Li interfaceC0347Li) {
        AbstractC0155Dy.u(interfaceC0347Li, "key");
        this.key = interfaceC0347Li;
    }

    @Override // a.InterfaceC0372Mi
    public <R> R fold(R r, InterfaceC1035du interfaceC1035du) {
        return (R) AbstractC0129Cy.w(this, r, interfaceC1035du);
    }

    @Override // a.InterfaceC0372Mi
    public <E extends InterfaceC0321Ki> E get(InterfaceC0347Li interfaceC0347Li) {
        return (E) AbstractC0129Cy.x(this, interfaceC0347Li);
    }

    @Override // a.InterfaceC0321Ki
    public InterfaceC0347Li getKey() {
        return this.key;
    }

    @Override // a.InterfaceC0372Mi
    public InterfaceC0372Mi minusKey(InterfaceC0347Li interfaceC0347Li) {
        return AbstractC0129Cy.E(this, interfaceC0347Li);
    }

    @Override // a.InterfaceC0372Mi
    public InterfaceC0372Mi plus(InterfaceC0372Mi interfaceC0372Mi) {
        return AbstractC0129Cy.L(this, interfaceC0372Mi);
    }
}
