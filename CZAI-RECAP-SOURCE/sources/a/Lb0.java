package a;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class Lb0 extends Pb0 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Lb0(Unsafe unsafe, int i) {
        super(unsafe);
        this.b = i;
    }

    @Override // a.Pb0
    public final boolean c(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (Rb0.g) {
                    if (Rb0.h(j, obj) == 0) {
                        return false;
                    }
                } else if (Rb0.i(j, obj) == 0) {
                    return false;
                }
                return true;
            default:
                if (Rb0.g) {
                    if (Rb0.h(j, obj) == 0) {
                        return false;
                    }
                } else if (Rb0.i(j, obj) == 0) {
                    return false;
                }
                return true;
        }
    }

    @Override // a.Pb0
    public final byte d(long j, Object obj) {
        switch (this.b) {
            case 0:
                return Rb0.g ? Rb0.h(j, obj) : Rb0.i(j, obj);
            default:
                return Rb0.g ? Rb0.h(j, obj) : Rb0.i(j, obj);
        }
    }

    @Override // a.Pb0
    public final double e(long j, Object obj) {
        switch (this.b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(h(j, obj));
    }

    @Override // a.Pb0
    public final float f(long j, Object obj) {
        switch (this.b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(g(j, obj));
    }

    @Override // a.Pb0
    public final void k(boolean z, Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!Rb0.g) {
                    Rb0.q(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    Rb0.p(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!Rb0.g) {
                    Rb0.q(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    Rb0.p(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // a.Pb0
    public final void l(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!Rb0.g) {
                    Rb0.q(obj, j, b);
                } else {
                    Rb0.p(obj, j, b);
                }
                break;
            default:
                if (!Rb0.g) {
                    Rb0.q(obj, j, b);
                } else {
                    Rb0.p(obj, j, b);
                }
                break;
        }
    }

    @Override // a.Pb0
    public final void m(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                p(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                p(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // a.Pb0
    public final void n(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                o(Float.floatToIntBits(f), j, obj);
                break;
            default:
                o(Float.floatToIntBits(f), j, obj);
                break;
        }
    }

    @Override // a.Pb0
    public final boolean s() {
        switch (this.b) {
        }
        return false;
    }
}
