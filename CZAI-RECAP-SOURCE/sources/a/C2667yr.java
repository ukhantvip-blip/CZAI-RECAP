package a;

/* JADX INFO: renamed from: a.yr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2667yr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2861a;
    public final float b;
    public final long c;

    public C2667yr(float f, float f2, long j) {
        this.f2861a = f;
        this.b = f2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2667yr)) {
            return false;
        }
        C2667yr c2667yr = (C2667yr) obj;
        return Float.compare(this.f2861a, c2667yr.f2861a) == 0 && Float.compare(this.b, c2667yr.b) == 0 && this.c == c2667yr.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC0329Kq.a(this.b, Float.hashCode(this.f2861a) * 31, 31);
    }

    public final String toString() {
        return "FlingInfo(initialVelocity=" + this.f2861a + ", distance=" + this.b + ", duration=" + this.c + ')';
    }
}
