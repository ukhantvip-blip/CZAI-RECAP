package a;

/* JADX INFO: renamed from: a.sg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2188sg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f2516a;
    public double b;

    public C2188sg(double d, double d2) {
        this.f2516a = d;
        this.b = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2188sg)) {
            return false;
        }
        C2188sg c2188sg = (C2188sg) obj;
        return Double.compare(this.f2516a, c2188sg.f2516a) == 0 && Double.compare(this.b, c2188sg.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Double.hashCode(this.f2516a) * 31);
    }

    public final String toString() {
        return "ComplexDouble(_real=" + this.f2516a + ", _imaginary=" + this.b + ')';
    }
}
