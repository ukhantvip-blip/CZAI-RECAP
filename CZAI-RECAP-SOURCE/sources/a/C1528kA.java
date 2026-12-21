package a;

/* JADX INFO: renamed from: a.kA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1528kA extends AbstractC2670yu {
    private static final C1528kA DEFAULT_INSTANCE;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 3;
    private static volatile InterfaceC1543kP PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int outputPrefixType_;
    private String typeUrl_ = "";
    private AbstractC0366Mc value_ = AbstractC0366Mc.b;

    static {
        C1528kA c1528kA = new C1528kA();
        DEFAULT_INSTANCE = c1528kA;
        AbstractC2670yu.w(C1528kA.class, c1528kA);
    }

    public static void A(C1528kA c1528kA, C0315Kc c0315Kc) {
        c1528kA.getClass();
        c1528kA.value_ = c0315Kc;
    }

    public static void B(C1528kA c1528kA, SN sn) {
        c1528kA.getClass();
        c1528kA.outputPrefixType_ = sn.b();
    }

    public static C1528kA C() {
        return DEFAULT_INSTANCE;
    }

    public static C1450jA G() {
        return (C1450jA) DEFAULT_INSTANCE.j();
    }

    public static void z(C1528kA c1528kA, String str) {
        c1528kA.getClass();
        str.getClass();
        c1528kA.typeUrl_ = str;
    }

    public final SN D() {
        SN snA = SN.a(this.outputPrefixType_);
        return snA == null ? SN.UNRECOGNIZED : snA;
    }

    public final String E() {
        return this.typeUrl_;
    }

    public final AbstractC0366Mc F() {
        return this.value_;
    }

    @Override // a.AbstractC2670yu
    public final Object k(int i) {
        switch (J7.C(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new JT(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "outputPrefixType_"});
            case 3:
                return new C1528kA();
            case 4:
                return new C1450jA(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1543kP c2514wu = PARSER;
                if (c2514wu == null) {
                    synchronized (C1528kA.class) {
                        try {
                            c2514wu = PARSER;
                            if (c2514wu == null) {
                                c2514wu = new C2514wu();
                                PARSER = c2514wu;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return c2514wu;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
