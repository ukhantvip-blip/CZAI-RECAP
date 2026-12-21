package a;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class Mb0 extends Qb0 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Mb0(Unsafe unsafe, int i) {
        super(unsafe);
        this.b = i;
    }

    @Override // a.Qb0
    public final boolean c(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (Sb0.g) {
                    if (Sb0.h(j, obj) == 0) {
                        return false;
                    }
                } else if (Sb0.i(j, obj) == 0) {
                    return false;
                }
                return true;
            default:
                if (Sb0.g) {
                    if (Sb0.h(j, obj) == 0) {
                        return false;
                    }
                } else if (Sb0.i(j, obj) == 0) {
                    return false;
                }
                return true;
        }
    }

    @Override // a.Qb0
    public final byte d(long j, Object obj) {
        switch (this.b) {
            case 0:
                return Sb0.g ? Sb0.h(j, obj) : Sb0.i(j, obj);
            default:
                return Sb0.g ? Sb0.h(j, obj) : Sb0.i(j, obj);
        }
    }

    @Override // a.Qb0
    public final double e(long j, Object obj) {
        switch (this.b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(h(j, obj));
    }

    @Override // a.Qb0
    public final float f(long j, Object obj) {
        switch (this.b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(g(j, obj));
    }

    @Override // a.Qb0
    public final void k(boolean z, Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!Sb0.g) {
                    Sb0.p(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    Sb0.o(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!Sb0.g) {
                    Sb0.p(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    Sb0.o(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // a.Qb0
    public final void l(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!Sb0.g) {
                    Sb0.p(obj, j, b);
                } else {
                    Sb0.o(obj, j, b);
                }
                break;
            default:
                if (!Sb0.g) {
                    Sb0.p(obj, j, b);
                } else {
                    Sb0.o(obj, j, b);
                }
                break;
        }
    }

    @Override // a.Qb0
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

    @Override // a.Qb0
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

    @Override // a.Qb0
    public final boolean s() {
        switch (this.b) {
        }
        return false;
    }
}
