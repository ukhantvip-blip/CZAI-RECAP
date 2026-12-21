package a;

/* JADX INFO: loaded from: classes.dex */
public final class XP extends ZP implements YP {
    public static final XP d = new XP(Ka0.e, 0);

    @Override // a.ZP
    /* JADX INFO: renamed from: a */
    public final C0844bQ h() {
        WP wp = new WP(this);
        wp.g = this;
        return wp;
    }

    @Override // a.ZP, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC1315hT) {
            return super.containsKey((AbstractC1315hT) obj);
        }
        return false;
    }

    @Override // a.Y, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof InterfaceC2608y40) {
            return super.containsValue((InterfaceC2608y40) obj);
        }
        return false;
    }

    @Override // a.ZP, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC1315hT) {
            return (InterfaceC2608y40) super.get((AbstractC1315hT) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC1315hT) ? obj2 : (InterfaceC2608y40) super.getOrDefault((AbstractC1315hT) obj, (InterfaceC2608y40) obj2);
    }

    @Override // a.ZP, a.InterfaceC1466jQ
    public final InterfaceC1390iQ h() {
        WP wp = new WP(this);
        wp.g = this;
        return wp;
    }
}
