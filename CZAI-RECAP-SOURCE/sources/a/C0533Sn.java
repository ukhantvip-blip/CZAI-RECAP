package a;

/* JADX INFO: renamed from: a.Sn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0533Sn extends AbstractC1367i60 implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1129a;
    public /* synthetic */ Object b;
    public final /* synthetic */ C0559Tn c;
    public final /* synthetic */ InterfaceC1035du d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0533Sn(C0559Tn c0559Tn, C2520x c2520x, InterfaceC1567ki interfaceC1567ki) {
        super(2, interfaceC1567ki);
        this.c = c0559Tn;
        this.d = c2520x;
    }

    @Override // a.AbstractC1632la
    public final InterfaceC1567ki create(Object obj, InterfaceC1567ki interfaceC1567ki) {
        C0533Sn c0533Sn = new C0533Sn(this.c, (C2520x) this.d, interfaceC1567ki);
        c0533Sn.b = obj;
        return c0533Sn;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        return ((C0533Sn) create((InterfaceC0274In) obj, (InterfaceC1567ki) obj2)).invokeSuspend(C2258tb0.f2566a);
    }

    @Override // a.AbstractC1632la
    public final Object invokeSuspend(Object obj) {
        EnumC0684Yi enumC0684Yi = EnumC0684Yi.f1459a;
        int i = this.f1129a;
        if (i == 0) {
            AbstractC2439vx.F(obj);
            InterfaceC0274In interfaceC0274In = (InterfaceC0274In) this.b;
            C0559Tn c0559Tn = this.c;
            c0559Tn.K = interfaceC0274In;
            C0507Rn c0507Rn = c0559Tn.L;
            this.f1129a = 1;
            if (this.d.invoke(c0507Rn, this) == enumC0684Yi) {
                return enumC0684Yi;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC2439vx.F(obj);
        }
        return C2258tb0.f2566a;
    }
}
