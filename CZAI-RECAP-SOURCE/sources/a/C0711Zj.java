package a;

/* JADX INFO: renamed from: a.Zj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0711Zj implements InterfaceC0304Jr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1514a;
    public final /* synthetic */ InterfaceC0304Jr b;

    public /* synthetic */ C0711Zj(InterfaceC0304Jr interfaceC0304Jr, int i) {
        this.f1514a = i;
        this.b = interfaceC0304Jr;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // a.InterfaceC0304Jr
    public final Object emit(Object obj, InterfaceC1567ki interfaceC1567ki) throws Throwable {
        C0685Yj c0685Yj;
        C2200ss c2200ss;
        switch (this.f1514a) {
            case 0:
                if (interfaceC1567ki instanceof C0685Yj) {
                    c0685Yj = (C0685Yj) interfaceC1567ki;
                    int i = c0685Yj.b;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0685Yj.b = i - Integer.MIN_VALUE;
                    } else {
                        c0685Yj = new C0685Yj(this, interfaceC1567ki);
                    }
                } else {
                    c0685Yj = new C0685Yj(this, interfaceC1567ki);
                }
                Object obj2 = c0685Yj.f1460a;
                EnumC0684Yi enumC0684Yi = EnumC0684Yi.f1459a;
                int i2 = c0685Yj.b;
                if (i2 == 0) {
                    AbstractC2439vx.F(obj2);
                    AbstractC2530x40 abstractC2530x40 = (AbstractC2530x40) obj;
                    if (abstractC2530x40 instanceof LT) {
                        throw ((LT) abstractC2530x40).b;
                    }
                    if (!(abstractC2530x40 instanceof C0062Aj)) {
                        if (abstractC2530x40 instanceof C1966pr ? true : abstractC2530x40 instanceof C1557kb0) {
                            throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542".toString());
                        }
                        throw new C2033qg();
                    }
                    Object obj3 = ((C0062Aj) abstractC2530x40).b;
                    c0685Yj.b = 1;
                    if (this.b.emit(obj3, c0685Yj) == enumC0684Yi) {
                        return enumC0684Yi;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2439vx.F(obj2);
                }
                return C2258tb0.f2566a;
            default:
                if (interfaceC1567ki instanceof C2200ss) {
                    c2200ss = (C2200ss) interfaceC1567ki;
                    int i3 = c2200ss.b;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        c2200ss.b = i3 - Integer.MIN_VALUE;
                    } else {
                        c2200ss = new C2200ss(this, interfaceC1567ki);
                    }
                } else {
                    c2200ss = new C2200ss(this, interfaceC1567ki);
                }
                Object obj4 = c2200ss.f2524a;
                EnumC0684Yi enumC0684Yi2 = EnumC0684Yi.f1459a;
                int i4 = c2200ss.b;
                if (i4 == 0) {
                    AbstractC2439vx.F(obj4);
                    if (obj != null) {
                        c2200ss.b = 1;
                        if (this.b.emit(obj, c2200ss) == enumC0684Yi2) {
                            return enumC0684Yi2;
                        }
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2439vx.F(obj4);
                }
                return C2258tb0.f2566a;
        }
    }
}
