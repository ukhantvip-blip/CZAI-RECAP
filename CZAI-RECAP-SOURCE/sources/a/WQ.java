package a;

/* JADX INFO: loaded from: classes.dex */
public final class WQ extends PA implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1335a;
    public final /* synthetic */ NU b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WQ(NU nu, int i) {
        super(1);
        this.f1335a = i;
        this.b = nu;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f1335a) {
            case 0:
                XQ xq = (XQ) obj;
                NU nu = this.b;
                Object obj2 = nu.f820a;
                if (obj2 == null && xq.r) {
                    nu.f820a = xq;
                } else if (obj2 != null && xq.q && xq.r) {
                    nu.f820a = xq;
                }
                return Boolean.TRUE;
            case 1:
                XQ xq2 = (XQ) obj;
                Ga0 ga0 = Ga0.f465a;
                if (!xq2.r) {
                    return ga0;
                }
                this.b.f820a = xq2;
                return xq2.q ? Ga0.b : ga0;
            default:
                XQ xq3 = (XQ) obj;
                if (xq3.q && xq3.r) {
                    this.b.f820a = xq3;
                }
                return Boolean.TRUE;
        }
    }
}
