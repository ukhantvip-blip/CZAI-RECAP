package a;

/* JADX INFO: loaded from: classes.dex */
public final class BC {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f182a;
    public final int b;

    public BC(int i, int i2) {
        this.f182a = i;
        this.b = i2;
        if (i < 0) {
            throw new IllegalArgumentException("negative start index".toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException("end index greater than start".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BC)) {
            return false;
        }
        BC bc = (BC) obj;
        return this.f182a == bc.f182a && this.b == bc.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f182a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Interval(start=");
        sb.append(this.f182a);
        sb.append(", end=");
        return J7.m(sb, this.b, ')');
    }
}
