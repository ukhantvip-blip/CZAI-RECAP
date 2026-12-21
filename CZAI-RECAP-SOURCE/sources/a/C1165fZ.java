package a;

/* JADX INFO: renamed from: a.fZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1165fZ implements EK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2021qZ f1819a;
    public boolean b;

    public C1165fZ(C2021qZ c2021qZ, boolean z) {
        this.f1819a = c2021qZ;
        this.b = z;
    }

    @Override // a.EK
    public final long P(int i, long j, long j2) {
        if (!this.b) {
            return C0761aM.b;
        }
        C2021qZ c2021qZ = this.f1819a;
        if (c2021qZ.f2399a.c()) {
            return C0761aM.b;
        }
        InterfaceC1475jZ interfaceC1475jZ = c2021qZ.f2399a;
        float fD = c2021qZ.b == EnumC2242tN.b ? C0761aM.d(j2) : C0761aM.e(j2);
        if (c2021qZ.d) {
            fD *= -1;
        }
        float fD2 = interfaceC1475jZ.d(fD);
        if (c2021qZ.d) {
            fD2 *= -1;
        }
        return c2021qZ.d(fD2);
    }

    @Override // a.EK
    public final long m0(int i, long j) {
        if (AbstractC2438vw.M(i, 2)) {
            this.f1819a.g.setValue(Boolean.TRUE);
        }
        return C0761aM.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // a.EK
    public final Object o(long j, long j2, InterfaceC1567ki interfaceC1567ki) {
        C1087eZ c1087eZ;
        long jD;
        C1165fZ c1165fZ;
        if (interfaceC1567ki instanceof C1087eZ) {
            c1087eZ = (C1087eZ) interfaceC1567ki;
            int i = c1087eZ.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1087eZ.e = i - Integer.MIN_VALUE;
            } else {
                c1087eZ = new C1087eZ(this, interfaceC1567ki);
            }
        } else {
            c1087eZ = new C1087eZ(this, interfaceC1567ki);
        }
        Object objB = c1087eZ.c;
        EnumC0684Yi enumC0684Yi = EnumC0684Yi.f1459a;
        int i2 = c1087eZ.e;
        if (i2 == 0) {
            AbstractC2439vx.F(objB);
            if (this.b) {
                c1087eZ.f1771a = this;
                c1087eZ.b = j2;
                c1087eZ.e = 1;
                objB = this.f1819a.b(j2, c1087eZ);
                if (objB == enumC0684Yi) {
                    return enumC0684Yi;
                }
                c1165fZ = this;
            } else {
                jD = Bc0.b;
                c1165fZ = this;
            }
            Bc0 bc0 = new Bc0(jD);
            C2021qZ c2021qZ = c1165fZ.f1819a;
            c2021qZ.g.setValue(Boolean.FALSE);
            return bc0;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j2 = c1087eZ.b;
        c1165fZ = c1087eZ.f1771a;
        AbstractC2439vx.F(objB);
        jD = Bc0.d(j2, ((Bc0) objB).f202a);
        Bc0 bc1 = new Bc0(jD);
        C2021qZ c2021qZ2 = c1165fZ.f1819a;
        c2021qZ2.g.setValue(Boolean.FALSE);
        return bc1;
    }
}
