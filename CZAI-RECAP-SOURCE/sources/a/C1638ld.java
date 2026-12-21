package a;

/* JADX INFO: renamed from: a.ld, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1638ld {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2133a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public C1638ld(float f, float f2, float f3, float f4, float f5, float f6) {
        this.f2133a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1638ld)) {
            return false;
        }
        C1638ld c1638ld = (C1638ld) obj;
        return C1417in.b(this.f2133a, c1638ld.f2133a) && C1417in.b(this.b, c1638ld.b) && C1417in.b(this.c, c1638ld.c) && C1417in.b(this.d, c1638ld.d) && C1417in.b(this.e, c1638ld.e);
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + AbstractC0329Kq.a(this.d, AbstractC0329Kq.a(this.c, AbstractC0329Kq.a(this.b, Float.hashCode(this.f2133a) * 31, 31), 31), 31);
    }
}
