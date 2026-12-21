package a;

/* JADX INFO: renamed from: a.w20, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2448w20 extends PA implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC2401vQ f2706a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ AbstractC2401vQ d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2448w20(AbstractC2401vQ abstractC2401vQ, int i, int i2, AbstractC2401vQ abstractC2401vQ2, int i3, int i4) {
        super(1);
        this.f2706a = abstractC2401vQ;
        this.b = i;
        this.c = i2;
        this.d = abstractC2401vQ2;
        this.e = i3;
        this.f = i4;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        AbstractC2323uQ abstractC2323uQ = (AbstractC2323uQ) obj;
        AbstractC2323uQ.g(abstractC2323uQ, this.f2706a, this.b, this.c);
        AbstractC2323uQ.g(abstractC2323uQ, this.d, this.e, this.f);
        return C2258tb0.f2566a;
    }
}
