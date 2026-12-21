package a;

/* JADX INFO: loaded from: classes.dex */
public final class DB extends FH implements InterfaceC1389iP {
    public float p;
    public boolean q;

    @Override // a.InterfaceC1389iP
    public final Object n0(Object obj) {
        BX bx = obj instanceof BX ? (BX) obj : null;
        if (bx == null) {
            bx = new BX();
        }
        bx.f195a = this.p;
        bx.b = this.q;
        return bx;
    }
}
