package a;

/* JADX INFO: renamed from: a.yc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2649yc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2847a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public C2649yc(float f, float f2, float f3, float f4, float f5) {
        this.f2847a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2649yc)) {
            return false;
        }
        C2649yc c2649yc = (C2649yc) obj;
        return C1417in.b(this.f2847a, c2649yc.f2847a) && C1417in.b(this.b, c2649yc.b) && C1417in.b(this.c, c2649yc.c) && C1417in.b(this.d, c2649yc.d) && C1417in.b(this.e, c2649yc.e);
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + AbstractC0329Kq.a(this.d, AbstractC0329Kq.a(this.c, AbstractC0329Kq.a(this.b, Float.hashCode(this.f2847a) * 31, 31), 31), 31);
    }
}
