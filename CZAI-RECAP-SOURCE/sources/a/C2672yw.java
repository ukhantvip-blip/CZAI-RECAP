package a;

/* JADX INFO: renamed from: a.yw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2672yw {
    public static final C2119rp k = new C2119rp(10);
    public static int l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2865a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final C2104rc0 f;
    public final long g;
    public final int h;
    public final boolean i;
    public final int j;

    public C2672yw(String str, float f, float f2, float f3, float f4, C2104rc0 c2104rc0, long j, int i, boolean z) {
        int i2;
        synchronized (k) {
            i2 = l;
            l = i2 + 1;
        }
        this.f2865a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = c2104rc0;
        this.g = j;
        this.h = i;
        this.i = z;
        this.j = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2672yw)) {
            return false;
        }
        C2672yw c2672yw = (C2672yw) obj;
        return AbstractC0155Dy.n(this.f2865a, c2672yw.f2865a) && C1417in.b(this.b, c2672yw.b) && C1417in.b(this.c, c2672yw.c) && this.d == c2672yw.d && this.e == c2672yw.e && AbstractC0155Dy.n(this.f, c2672yw.f) && C0576Ue.d(this.g, c2672yw.g) && AbstractC0129Cy.v(this.h, c2672yw.h) && this.i == c2672yw.i;
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + AbstractC0329Kq.a(this.e, AbstractC0329Kq.a(this.d, AbstractC0329Kq.a(this.c, AbstractC0329Kq.a(this.b, this.f2865a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i = C0576Ue.h;
        return Boolean.hashCode(this.i) + AbstractC0329Kq.b(this.h, LM.b(iHashCode, 31, this.g), 31);
    }
}
