package a;

/* JADX INFO: loaded from: classes.dex */
public final class X20 {
    public static final X20 e = new X20(0.0d, 0.0d, 0.0d, 0.0d, 15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f1368a;
    public final double b;
    public final double c;
    public final double d;

    public X20(double d, double d2, double d3, double d4, int i) {
        d = (i & 1) != 0 ? 0.0d : d;
        d2 = (i & 2) != 0 ? 0.0d : d2;
        d3 = (i & 4) != 0 ? 0.0d : d3;
        d4 = (i & 8) != 0 ? 1.0d : d4;
        this.f1368a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X20)) {
            return false;
        }
        X20 x20 = (X20) obj;
        return Double.compare(this.f1368a, x20.f1368a) == 0 && Double.compare(this.b, x20.b) == 0 && Double.compare(this.c, x20.c) == 0 && Double.compare(this.d, x20.d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.d) + AbstractC2146s70.c(AbstractC2146s70.c(Double.hashCode(this.f1368a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "TransitionParams(dipSec=" + this.f1368a + ", flashSec=" + this.b + ", flashPeak=" + this.c + ", punchZoom=" + this.d + ")";
    }
}
