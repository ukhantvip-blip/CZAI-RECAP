package a;

/* JADX INFO: renamed from: a.Yd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0679Yd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f1455a = 0;
    public C0679Yd b;

    public final void a(int i) {
        if (i < 64) {
            this.f1455a &= ~(1 << i);
            return;
        }
        C0679Yd c0679Yd = this.b;
        if (c0679Yd != null) {
            c0679Yd.a(i - 64);
        }
    }

    public final int b(int i) {
        C0679Yd c0679Yd = this.b;
        if (c0679Yd == null) {
            return i >= 64 ? Long.bitCount(this.f1455a) : Long.bitCount(this.f1455a & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.f1455a & ((1 << i) - 1));
        }
        return Long.bitCount(this.f1455a) + c0679Yd.b(i - 64);
    }

    public final void c() {
        if (this.b == null) {
            this.b = new C0679Yd();
        }
    }

    public final boolean d(int i) {
        if (i < 64) {
            return (this.f1455a & (1 << i)) != 0;
        }
        c();
        return this.b.d(i - 64);
    }

    public final void e(int i, boolean z) {
        if (i >= 64) {
            c();
            this.b.e(i - 64, z);
            return;
        }
        long j = this.f1455a;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.f1455a = ((j & (~j2)) << 1) | (j & j2);
        if (z) {
            h(i);
        } else {
            a(i);
        }
        if (z2 || this.b != null) {
            c();
            this.b.e(0, z2);
        }
    }

    public final boolean f(int i) {
        if (i >= 64) {
            c();
            return this.b.f(i - 64);
        }
        long j = 1 << i;
        long j2 = this.f1455a;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.f1455a = j3;
        long j4 = j - 1;
        this.f1455a = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
        C0679Yd c0679Yd = this.b;
        if (c0679Yd != null) {
            if (c0679Yd.d(0)) {
                h(63);
            }
            this.b.f(0);
        }
        return z;
    }

    public final void g() {
        this.f1455a = 0L;
        C0679Yd c0679Yd = this.b;
        if (c0679Yd != null) {
            c0679Yd.g();
        }
    }

    public final void h(int i) {
        if (i < 64) {
            this.f1455a |= 1 << i;
        } else {
            c();
            this.b.h(i - 64);
        }
    }

    public final String toString() {
        if (this.b == null) {
            return Long.toBinaryString(this.f1455a);
        }
        return this.b.toString() + "xx" + Long.toBinaryString(this.f1455a);
    }
}
