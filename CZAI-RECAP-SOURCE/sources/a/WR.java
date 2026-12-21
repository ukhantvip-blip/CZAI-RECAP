package a;

/* JADX INFO: loaded from: classes.dex */
public final class WR {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1336a;
    public final float b;
    public final float c;
    public final float d;

    public WR(float f, float f2, float f3, float f4) {
        this.f1336a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final float a() {
        return this.d;
    }

    public final float b() {
        return this.f1336a;
    }

    public final float c() {
        return this.b;
    }

    public final float d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WR)) {
            return false;
        }
        WR wr = (WR) obj;
        return Float.compare(this.f1336a, wr.f1336a) == 0 && Float.compare(this.b, wr.b) == 0 && Float.compare(this.c, wr.c) == 0 && Float.compare(this.d, wr.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC0329Kq.a(this.c, AbstractC0329Kq.a(this.b, Float.hashCode(this.f1336a) * 31, 31), 31);
    }

    public final String toString() {
        return "RectF(left=" + this.f1336a + ", top=" + this.b + ", width=" + this.c + ", height=" + this.d + ")";
    }
}
