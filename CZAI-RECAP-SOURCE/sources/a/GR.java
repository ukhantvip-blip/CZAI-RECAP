package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: loaded from: classes.dex */
public final class GR extends AbstractC2748zu {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final GR DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile InterfaceC1621lP PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int bitField0_;
    private int valueCase_ = 0;
    private Object value_;

    static {
        GR gr = new GR();
        DEFAULT_INSTANCE = gr;
        AbstractC2748zu.m(GR.class, gr);
    }

    public static FR G() {
        return (FR) ((AbstractC2436vu) DEFAULT_INSTANCE.f(5));
    }

    public static void o(GR gr, long j) {
        gr.valueCase_ = 4;
        gr.value_ = Long.valueOf(j);
    }

    public static void p(GR gr, String str) {
        gr.getClass();
        str.getClass();
        gr.valueCase_ = 5;
        gr.value_ = str;
    }

    public static void q(GR gr, ER er) {
        gr.getClass();
        gr.value_ = er;
        gr.valueCase_ = 6;
    }

    public static void r(GR gr, double d) {
        gr.valueCase_ = 7;
        gr.value_ = Double.valueOf(d);
    }

    public static void s(GR gr, C0341Lc c0341Lc) {
        gr.getClass();
        gr.valueCase_ = 8;
        gr.value_ = c0341Lc;
    }

    public static void t(GR gr, boolean z) {
        gr.valueCase_ = 1;
        gr.value_ = Boolean.valueOf(z);
    }

    public static void u(GR gr, float f) {
        gr.valueCase_ = 2;
        gr.value_ = Float.valueOf(f);
    }

    public static void v(GR gr, int i) {
        gr.valueCase_ = 3;
        gr.value_ = Integer.valueOf(i);
    }

    public static GR y() {
        return DEFAULT_INSTANCE;
    }

    public final float A() {
        return this.valueCase_ == 2 ? ((Float) this.value_).floatValue() : CrownDrawing.CENTER_Y_DP;
    }

    public final int B() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public final long C() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    public final String D() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public final ER E() {
        return this.valueCase_ == 6 ? (ER) this.value_ : ER.p();
    }

    public final int F() {
        switch (this.valueCase_) {
            case 0:
                return 9;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            default:
                return 0;
        }
    }

    @Override // a.AbstractC2748zu
    public final Object f(int i) {
        switch (J7.C(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new KT(DEFAULT_INSTANCE, "\u0001\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001်\u0000\u0002ဴ\u0000\u0003့\u0000\u0004ဵ\u0000\u0005ျ\u0000\u0006ြ\u0000\u0007ဳ\u0000\bွ\u0000", new Object[]{"value_", "valueCase_", "bitField0_", ER.class});
            case 3:
                return new GR();
            case 4:
                return new FR(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1621lP c2592xu = PARSER;
                if (c2592xu == null) {
                    synchronized (GR.class) {
                        try {
                            c2592xu = PARSER;
                            if (c2592xu == null) {
                                c2592xu = new C2592xu();
                                PARSER = c2592xu;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return c2592xu;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final boolean w() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public final C0341Lc x() {
        return this.valueCase_ == 8 ? (C0341Lc) this.value_ : C0341Lc.c;
    }

    public final double z() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }
}
