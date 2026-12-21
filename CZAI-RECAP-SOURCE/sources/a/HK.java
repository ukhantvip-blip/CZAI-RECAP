package a;

/* JADX INFO: loaded from: classes.dex */
public final class HK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JH f504a;
    public InterfaceC0695Yt b = new C1275h(this, 26);
    public InterfaceC0658Xi c;

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(long j, long j2, InterfaceC1567ki interfaceC1567ki) {
        FK fk;
        long j3;
        if (interfaceC1567ki instanceof FK) {
            fk = (FK) interfaceC1567ki;
            int i = fk.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fk.c = i - Integer.MIN_VALUE;
            } else {
                fk = new FK(this, interfaceC1567ki);
            }
        } else {
            fk = new FK(this, interfaceC1567ki);
        }
        FK fk2 = fk;
        Object objO = fk2.f399a;
        EnumC0684Yi enumC0684Yi = EnumC0684Yi.f1459a;
        int i2 = fk2.c;
        if (i2 == 0) {
            AbstractC2439vx.F(objO);
            KK kkD = d();
            if (kkD != null) {
                fk2.c = 1;
                objO = kkD.o(j, j2, fk2);
                if (objO == enumC0684Yi) {
                    return enumC0684Yi;
                }
            } else {
                j3 = Bc0.b;
            }
            return new Bc0(j3);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC2439vx.F(objO);
        j3 = ((Bc0) objO).f202a;
        return new Bc0(j3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, InterfaceC1567ki interfaceC1567ki) {
        GK gk;
        long j2;
        if (interfaceC1567ki instanceof GK) {
            gk = (GK) interfaceC1567ki;
            int i = gk.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                gk.c = i - Integer.MIN_VALUE;
            } else {
                gk = new GK(this, interfaceC1567ki);
            }
        } else {
            gk = new GK(this, interfaceC1567ki);
        }
        Object objD0 = gk.f456a;
        EnumC0684Yi enumC0684Yi = EnumC0684Yi.f1459a;
        int i2 = gk.c;
        if (i2 == 0) {
            AbstractC2439vx.F(objD0);
            KK kkD = d();
            if (kkD != null) {
                gk.c = 1;
                objD0 = kkD.d0(j, gk);
                if (objD0 == enumC0684Yi) {
                    return enumC0684Yi;
                }
            } else {
                j2 = Bc0.b;
            }
            return new Bc0(j2);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC2439vx.F(objD0);
        j2 = ((Bc0) objD0).f202a;
        return new Bc0(j2);
    }

    public final InterfaceC0658Xi c() {
        InterfaceC0658Xi interfaceC0658Xi = (InterfaceC0658Xi) this.b.invoke();
        if (interfaceC0658Xi != null) {
            return interfaceC0658Xi;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    public final KK d() {
        JH jh = this.f504a;
        if (jh != null) {
            return (KK) jh.c(LK.f707a);
        }
        return null;
    }
}
