package a;

/* JADX INFO: renamed from: a.Fj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0192Fj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f420a;
    public float b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0192Fj)) {
            return false;
        }
        C0192Fj c0192Fj = (C0192Fj) obj;
        return this.f420a == c0192Fj.f420a && Float.compare(this.b, c0192Fj.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Long.hashCode(this.f420a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataPointAtTime(time=");
        sb.append(this.f420a);
        sb.append(", dataPoint=");
        return J7.l(sb, this.b, ')');
    }
}
