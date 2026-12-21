package a;

/* JADX INFO: loaded from: classes.dex */
public final class S20 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f1080a;
    public final double b;
    public final boolean c;

    public S20(double d, double d2, boolean z) {
        this.f1080a = d;
        this.b = d2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S20)) {
            return false;
        }
        S20 s20 = (S20) obj;
        return Double.compare(this.f1080a, s20.f1080a) == 0 && Double.compare(this.b, s20.b) == 0 && this.c == s20.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2146s70.c(Double.hashCode(this.f1080a) * 31, 31, this.b);
    }

    public final String toString() {
        return "MirrorWindow(start=" + this.f1080a + ", end=" + this.b + ", flip=" + this.c + ")";
    }
}
