package a;

/* JADX INFO: loaded from: classes.dex */
public final class Z9 implements EH {
    public boolean b;
    public KX c;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(InterfaceC1567ki interfaceC1567ki) {
        Y9 y9;
        InterfaceC1567ki interfaceC1567ki2;
        if (interfaceC1567ki instanceof Y9) {
            y9 = (Y9) interfaceC1567ki;
            int i = y9.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                y9.d = i - Integer.MIN_VALUE;
            } else {
                y9 = new Y9(this, interfaceC1567ki);
            }
        } else {
            y9 = new Y9(this, interfaceC1567ki);
        }
        Object obj = y9.b;
        EnumC0684Yi enumC0684Yi = EnumC0684Yi.f1459a;
        int i2 = y9.d;
        C2258tb0 c2258tb0 = C2258tb0.f2566a;
        if (i2 == 0) {
            AbstractC2439vx.F(obj);
            if (!this.b) {
                KX kx = this.c;
                y9.getClass();
                y9.f1431a = kx;
                y9.d = 1;
                KX kx2 = new KX(AbstractC2205sx.T(y9), EnumC0684Yi.b);
                this.c = kx2;
                if (kx2.a() == enumC0684Yi) {
                    return enumC0684Yi;
                }
                interfaceC1567ki2 = kx;
            }
            return c2258tb0;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC1567ki2 = y9.f1431a;
        AbstractC2439vx.F(obj);
        if (interfaceC1567ki2 != null) {
            interfaceC1567ki2.resumeWith(c2258tb0);
        }
        return c2258tb0;
    }
}
