package a;

/* JADX INFO: renamed from: a.je0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1485je0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2023a;
    public final float b;
    public final float c;
    public final float d;

    public C1485je0(float f, float f2, float f3, float f4) {
        this.f2023a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1485je0)) {
            return false;
        }
        C1485je0 c1485je0 = (C1485je0) obj;
        return Float.compare(this.f2023a, c1485je0.f2023a) == 0 && Float.compare(this.b, c1485je0.b) == 0 && Float.compare(this.c, c1485je0.c) == 0 && Float.compare(this.d, c1485je0.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC0329Kq.a(this.c, AbstractC0329Kq.a(this.b, Float.hashCode(this.f2023a) * 31, 31), 31);
    }

    public final String toString() {
        return "PicRect(left=" + this.f2023a + ", top=" + this.b + ", width=" + this.c + ", height=" + this.d + ")";
    }
}
