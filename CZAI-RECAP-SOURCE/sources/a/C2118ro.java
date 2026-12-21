package a;

/* JADX INFO: renamed from: a.ro, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2118ro extends AbstractC1315hT {
    public final InterfaceC2684z30 b;

    public C2118ro(InterfaceC0695Yt interfaceC0695Yt, InterfaceC2684z30 interfaceC2684z30) {
        super(interfaceC0695Yt);
        this.b = interfaceC2684z30;
    }

    @Override // a.AbstractC1315hT
    public final InterfaceC2608y40 b(Object obj, InterfaceC2608y40 interfaceC2608y40) {
        if (interfaceC2608y40 == null || !(interfaceC2608y40 instanceof ZI)) {
            return AbstractC0673Xx.O(obj, this.b);
        }
        ((ZI) interfaceC2608y40).setValue(obj);
        return interfaceC2608y40;
    }
}
