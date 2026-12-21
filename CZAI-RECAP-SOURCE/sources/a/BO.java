package a;

/* JADX INFO: loaded from: classes.dex */
public final class BO extends PA implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f191a;
    public final /* synthetic */ KU b;
    public final /* synthetic */ XY c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BO(KU ku, XY xy, int i) {
        super(2);
        this.f191a = i;
        this.b = ku;
        this.c = xy;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f191a) {
            case 0:
                float fFloatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                KU ku = this.b;
                ku.f662a += this.c.a(fFloatValue - ku.f662a);
                break;
            default:
                float fFloatValue2 = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                KU ku2 = this.b;
                float f = ku2.f662a;
                ku2.f662a = this.c.a(fFloatValue2 - f) + f;
                break;
        }
        return C2258tb0.f2566a;
    }
}
