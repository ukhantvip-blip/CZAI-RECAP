package a;

/* JADX INFO: renamed from: a.Qj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0477Qj implements InterfaceC0304Jr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1006a;
    public final /* synthetic */ InterfaceC2481wS b;

    public /* synthetic */ C0477Qj(InterfaceC2481wS interfaceC2481wS, int i) {
        this.f1006a = i;
        this.b = interfaceC2481wS;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // a.InterfaceC0304Jr
    public final Object emit(Object obj, InterfaceC1567ki interfaceC1567ki) {
        C0589Ur c0589Ur;
        switch (this.f1006a) {
            case 0:
                Object objH = ((C2403vS) this.b).d.h(interfaceC1567ki, obj);
                return objH == EnumC0684Yi.f1459a ? objH : C2258tb0.f2566a;
            default:
                if (interfaceC1567ki instanceof C0589Ur) {
                    c0589Ur = (C0589Ur) interfaceC1567ki;
                    int i = c0589Ur.c;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0589Ur.c = i - Integer.MIN_VALUE;
                    } else {
                        c0589Ur = new C0589Ur(this, interfaceC1567ki);
                    }
                } else {
                    c0589Ur = new C0589Ur(this, interfaceC1567ki);
                }
                Object obj2 = c0589Ur.f1250a;
                EnumC0684Yi enumC0684Yi = EnumC0684Yi.f1459a;
                int i2 = c0589Ur.c;
                if (i2 == 0) {
                    AbstractC2439vx.F(obj2);
                    if (obj == null) {
                        obj = BG.m;
                    }
                    c0589Ur.c = 1;
                    if (((C2403vS) this.b).d.h(c0589Ur, obj) == enumC0684Yi) {
                        return enumC0684Yi;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2439vx.F(obj2);
                }
                return C2258tb0.f2566a;
        }
    }
}
