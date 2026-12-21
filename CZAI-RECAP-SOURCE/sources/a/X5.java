package a;

/* JADX INFO: loaded from: classes.dex */
public final class X5 extends PA implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1371a;
    public final /* synthetic */ AbstractC2401vQ b;
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X5(int i, int i2, AbstractC2401vQ abstractC2401vQ) {
        super(1);
        this.f1371a = i2;
        this.b = abstractC2401vQ;
        this.c = i;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f1371a) {
            case 0:
                AbstractC2323uQ abstractC2323uQ = (AbstractC2323uQ) obj;
                int i = (-this.c) / 2;
                AbstractC2401vQ abstractC2401vQ = this.b;
                AbstractC2323uQ.k(abstractC2323uQ, abstractC2401vQ, i - ((abstractC2401vQ.f2670a - abstractC2401vQ.m0()) / 2), i - ((abstractC2401vQ.b - abstractC2401vQ.k0()) / 2), null, 12);
                break;
            case 1:
                int i2 = this.c / 2;
                AbstractC2323uQ.d((AbstractC2323uQ) obj, this.b, i2, i2);
                break;
            default:
                AbstractC2323uQ.d((AbstractC2323uQ) obj, this.b, 0, -this.c);
                break;
        }
        return C2258tb0.f2566a;
    }
}
