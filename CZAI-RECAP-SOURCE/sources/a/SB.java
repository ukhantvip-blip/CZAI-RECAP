package a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SB extends AbstractC0768aT implements InterfaceC0338Kz {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SB(int i, int i2, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, i);
        this.b = i2;
    }

    @Override // a.AbstractC0600Vc
    public final InterfaceC2753zz computeReflected() {
        OU.f875a.getClass();
        return this;
    }

    @Override // a.InterfaceC0338Kz
    public final Object get() {
        switch (this.b) {
            case 0:
                return ((InterfaceC2608y40) this.receiver).getValue();
            case 1:
                return ((InterfaceC2608y40) this.receiver).getValue();
            case 2:
                return ((InterfaceC2608y40) this.receiver).getValue();
            default:
                return this.receiver.getClass().getSimpleName();
        }
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        return get();
    }
}
