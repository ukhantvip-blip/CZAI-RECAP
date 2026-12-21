package a;

/* JADX INFO: renamed from: a.co, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0952co extends InterfaceC1028dm {
    static void D(InterfaceC0952co interfaceC0952co, long j, long j2, long j3, long j4, C2454w50 c2454w50, int i) {
        long j5 = (i & 2) != 0 ? C0761aM.b : j2;
        interfaceC0952co.y0(j, j5, (i & 4) != 0 ? z0(interfaceC0952co.b(), j5) : j3, j4, (i & 16) != 0 ? C1498jr.f2035a : c2454w50, 1.0f, null, 3);
    }

    static void E(InterfaceC0952co interfaceC0952co, long j, long j2, long j3, float f, int i) {
        long j4 = (i & 2) != 0 ? C0761aM.b : j2;
        interfaceC0952co.A0(j, j4, (i & 4) != 0 ? z0(interfaceC0952co.b(), j4) : j3, (i & 8) != 0 ? 1.0f : f, C1498jr.f2035a, null, (i & 64) != 0 ? 3 : 0);
    }

    static void J(InterfaceC0952co interfaceC0952co, AbstractC1015dc abstractC1015dc, float f, float f2, long j, long j2, C2454w50 c2454w50, int i) {
        long j3 = (i & 16) != 0 ? C0761aM.b : j;
        interfaceC0952co.G(abstractC1015dc, f, f2, j3, (i & 32) != 0 ? z0(interfaceC0952co.b(), j3) : j2, 1.0f, c2454w50, null, 3);
    }

    static void T(InterfaceC0952co interfaceC0952co, AbstractC1015dc abstractC1015dc, long j, long j2, float f, AbstractC1107eo abstractC1107eo, int i, int i2) {
        long j3 = (i2 & 2) != 0 ? C0761aM.b : j;
        interfaceC0952co.g0(abstractC1015dc, j3, (i2 & 4) != 0 ? z0(interfaceC0952co.b(), j3) : j2, (i2 & 8) != 0 ? 1.0f : f, (i2 & 16) != 0 ? C1498jr.f2035a : abstractC1107eo, null, (i2 & 64) != 0 ? 3 : i);
    }

    static void U(InterfaceC0952co interfaceC0952co, long j, float f, float f2, long j2, long j3, float f3, AbstractC1107eo abstractC1107eo, int i) {
        long j4 = (i & 16) != 0 ? C0761aM.b : j2;
        interfaceC0952co.x0(j, f, f2, j4, (i & 32) != 0 ? z0(interfaceC0952co.b(), j4) : j3, (i & 64) != 0 ? 1.0f : f3, abstractC1107eo, null, 3);
    }

    static /* synthetic */ void W(InterfaceC0952co interfaceC0952co, InterfaceC2400vP interfaceC2400vP, long j, float f, C2454w50 c2454w50, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        AbstractC1107eo abstractC1107eo = c2454w50;
        if ((i & 8) != 0) {
            abstractC1107eo = C1498jr.f2035a;
        }
        interfaceC0952co.x(interfaceC2400vP, j, f2, abstractC1107eo, null, 3);
    }

    static void e(InterfaceC0952co interfaceC0952co, InterfaceC2204sw interfaceC2204sw, long j, float f, C1402ib c1402ib, int i) {
        if ((i & 2) != 0) {
            j = C0761aM.b;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        C1498jr c1498jr = C1498jr.f2035a;
        if ((i & 16) != 0) {
            c1402ib = null;
        }
        interfaceC0952co.M(interfaceC2204sw, j2, f2, c1498jr, c1402ib, 3);
    }

    static void e0(InterfaceC0952co interfaceC0952co, AbstractC1015dc abstractC1015dc, long j, long j2, long j3, AbstractC1107eo abstractC1107eo, int i) {
        long j4 = (i & 2) != 0 ? C0761aM.b : j;
        interfaceC0952co.r0(abstractC1015dc, j4, (i & 4) != 0 ? z0(interfaceC0952co.b(), j4) : j2, j3, 1.0f, (i & 32) != 0 ? C1498jr.f2035a : abstractC1107eo, null, 3);
    }

    static /* synthetic */ void i0(InterfaceC0952co interfaceC0952co, AbstractC1123f10 abstractC1123f10, float f, long j, int i) {
        if ((i & 2) != 0) {
            f = C1047e20.c(interfaceC0952co.b()) / 2.0f;
        }
        float f2 = f;
        if ((i & 4) != 0) {
            j = interfaceC0952co.V();
        }
        interfaceC0952co.m(abstractC1123f10, f2, j, 1.0f, C1498jr.f2035a, null, 3);
    }

    static void j0(InterfaceC0952co interfaceC0952co, InterfaceC2204sw interfaceC2204sw, long j, long j2, long j3, long j4, float f, AbstractC0628We abstractC0628We, int i, int i2, int i3) {
        long jA;
        long j5 = (i3 & 2) != 0 ? C0725Zx.b : j;
        if ((i3 & 4) != 0) {
            Q5 q5 = (Q5) interfaceC2204sw;
            jA = AbstractC1194fx.a(q5.f967a.getWidth(), q5.f967a.getHeight());
        } else {
            jA = j2;
        }
        interfaceC0952co.L(interfaceC2204sw, j5, jA, (i3 & 8) != 0 ? C0725Zx.b : j3, (i3 & 16) != 0 ? jA : j4, (i3 & 32) != 0 ? 1.0f : f, C1498jr.f2035a, (i3 & 128) != 0 ? null : abstractC0628We, (i3 & 256) != 0 ? 3 : i, (i3 & 512) != 0 ? 1 : i2);
    }

    static /* synthetic */ void r(InterfaceC0952co interfaceC0952co, InterfaceC2400vP interfaceC2400vP, AbstractC1015dc abstractC1015dc, float f, C2454w50 c2454w50, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        AbstractC1107eo abstractC1107eo = c2454w50;
        if ((i & 8) != 0) {
            abstractC1107eo = C1498jr.f2035a;
        }
        interfaceC0952co.t0(interfaceC2400vP, abstractC1015dc, f2, abstractC1107eo, null, (i & 32) != 0 ? 3 : 0);
    }

    static void v0(InterfaceC0952co interfaceC0952co, long j, long j2, long j3) {
        interfaceC0952co.u(j, j2, j3, 1.0f, C1498jr.f2035a, null, 3);
    }

    static long z0(long j, long j2) {
        return AbstractC0673Xx.b(C1047e20.d(j) - C0761aM.d(j2), C1047e20.b(j) - C0761aM.e(j2));
    }

    void A0(long j, long j2, long j3, float f, AbstractC1107eo abstractC1107eo, AbstractC0628We abstractC0628We, int i);

    void G(AbstractC1015dc abstractC1015dc, float f, float f2, long j, long j2, float f3, AbstractC1107eo abstractC1107eo, AbstractC0628We abstractC0628We, int i);

    C1516k4 H();

    void L(InterfaceC2204sw interfaceC2204sw, long j, long j2, long j3, long j4, float f, AbstractC1107eo abstractC1107eo, AbstractC0628We abstractC0628We, int i, int i2);

    void M(InterfaceC2204sw interfaceC2204sw, long j, float f, AbstractC1107eo abstractC1107eo, AbstractC0628We abstractC0628We, int i);

    default long V() {
        return AbstractC0673Xx.x(H().u());
    }

    default long b() {
        return H().u();
    }

    void g0(AbstractC1015dc abstractC1015dc, long j, long j2, float f, AbstractC1107eo abstractC1107eo, AbstractC0628We abstractC0628We, int i);

    YA getLayoutDirection();

    void k(long j, float f, long j2, float f2, AbstractC1107eo abstractC1107eo, AbstractC0628We abstractC0628We, int i);

    void m(AbstractC1123f10 abstractC1123f10, float f, long j, float f2, AbstractC1107eo abstractC1107eo, AbstractC0628We abstractC0628We, int i);

    void p0(long j, long j2, long j3, float f, int i, C1288h6 c1288h6, float f2, AbstractC0628We abstractC0628We, int i2);

    void r0(AbstractC1015dc abstractC1015dc, long j, long j2, long j3, float f, AbstractC1107eo abstractC1107eo, AbstractC0628We abstractC0628We, int i);

    void t(AbstractC1015dc abstractC1015dc, long j, long j2, float f, int i, C1288h6 c1288h6, float f2, AbstractC0628We abstractC0628We, int i2);

    void t0(InterfaceC2400vP interfaceC2400vP, AbstractC1015dc abstractC1015dc, float f, AbstractC1107eo abstractC1107eo, AbstractC0628We abstractC0628We, int i);

    void u(long j, long j2, long j3, float f, AbstractC1107eo abstractC1107eo, AbstractC0628We abstractC0628We, int i);

    void x(InterfaceC2400vP interfaceC2400vP, long j, float f, AbstractC1107eo abstractC1107eo, AbstractC0628We abstractC0628We, int i);

    void x0(long j, float f, float f2, long j2, long j3, float f3, AbstractC1107eo abstractC1107eo, AbstractC0628We abstractC0628We, int i);

    void y0(long j, long j2, long j3, long j4, AbstractC1107eo abstractC1107eo, float f, AbstractC0628We abstractC0628We, int i);
}
