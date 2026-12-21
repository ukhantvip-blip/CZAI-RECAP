package a;

/* JADX INFO: loaded from: classes.dex */
public final class N5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f799a;
    public final float b;

    public N5(float f, float f2) {
        this.f799a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N5)) {
            return false;
        }
        N5 n5 = (N5) obj;
        return Float.compare(this.f799a, n5.f799a) == 0 && Float.compare(this.b, n5.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f799a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlingResult(distanceCoefficient=");
        sb.append(this.f799a);
        sb.append(", velocityCoefficient=");
        return J7.l(sb, this.b, ')');
    }
}
