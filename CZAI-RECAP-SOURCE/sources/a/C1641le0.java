package a;

/* JADX INFO: renamed from: a.le0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1641le0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2135a;
    public final float b;

    public C1641le0(float f, float f2) {
        this.f2135a = f;
        this.b = f2;
    }

    public final float[] a() {
        float f = this.f2135a;
        float f2 = this.b;
        return new float[]{f / f2, 1.0f, ((1.0f - f) - f2) / f2};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1641le0)) {
            return false;
        }
        C1641le0 c1641le0 = (C1641le0) obj;
        return Float.compare(this.f2135a, c1641le0.f2135a) == 0 && Float.compare(this.b, c1641le0.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f2135a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WhitePoint(x=");
        sb.append(this.f2135a);
        sb.append(", y=");
        return J7.l(sb, this.b, ')');
    }
}
