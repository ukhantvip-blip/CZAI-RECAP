package a;

/* JADX INFO: loaded from: classes2.dex */
public class ZS extends AbstractC0768aT implements InterfaceC0363Lz {
    public ZS(Class cls, String str, String str2) {
        super(AbstractC0600Vc.NO_RECEIVER, cls, str, str2, 1);
    }

    @Override // a.InterfaceC0363Lz
    public final void a() {
        ((InterfaceC0363Lz) getReflected()).a();
    }

    @Override // a.AbstractC0600Vc
    public final InterfaceC2753zz computeReflected() {
        OU.f875a.getClass();
        return this;
    }

    @Override // a.InterfaceC0363Lz
    public Object get(Object obj) {
        a();
        throw null;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        return get(obj);
    }
}
