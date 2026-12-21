package a;

/* JADX INFO: renamed from: a.ie0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1409ie0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f1970a;
    public final float b;
    public final float c;

    public C1409ie0(double d, float f, float f2) {
        this.f1970a = d;
        this.b = f;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1409ie0)) {
            return false;
        }
        C1409ie0 c1409ie0 = (C1409ie0) obj;
        return Double.compare(this.f1970a, c1409ie0.f1970a) == 0 && Float.compare(this.b, c1409ie0.b) == 0 && Float.compare(this.c, c1409ie0.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + AbstractC0329Kq.a(this.b, Double.hashCode(this.f1970a) * 31, 31);
    }

    public final String toString() {
        return "Keyframe(timeSec=" + this.f1970a + ", x=" + this.b + ", y=" + this.c + ")";
    }
}
