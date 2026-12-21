package a;

/* JADX INFO: renamed from: a.s60, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2144s60 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2481a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final long l;
    public final long m;
    public final long n;
    public final long o;
    public final long p;

    public C2144s60(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        this.f2481a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
        this.i = j9;
        this.j = j10;
        this.k = j11;
        this.l = j12;
        this.m = j13;
        this.n = j14;
        this.o = j15;
        this.p = j16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2144s60)) {
            return false;
        }
        C2144s60 c2144s60 = (C2144s60) obj;
        return C0576Ue.d(this.f2481a, c2144s60.f2481a) && C0576Ue.d(this.b, c2144s60.b) && C0576Ue.d(this.c, c2144s60.c) && C0576Ue.d(this.d, c2144s60.d) && C0576Ue.d(this.e, c2144s60.e) && C0576Ue.d(this.f, c2144s60.f) && C0576Ue.d(this.g, c2144s60.g) && C0576Ue.d(this.h, c2144s60.h) && C0576Ue.d(this.i, c2144s60.i) && C0576Ue.d(this.j, c2144s60.j) && C0576Ue.d(this.k, c2144s60.k) && C0576Ue.d(this.l, c2144s60.l) && C0576Ue.d(this.m, c2144s60.m) && C0576Ue.d(this.n, c2144s60.n) && C0576Ue.d(this.o, c2144s60.o) && C0576Ue.d(this.p, c2144s60.p);
    }

    public final int hashCode() {
        int i = C0576Ue.h;
        return Long.hashCode(this.p) + LM.b(LM.b(LM.b(LM.b(LM.b(LM.b(LM.b(LM.b(LM.b(LM.b(LM.b(LM.b(LM.b(LM.b(Long.hashCode(this.f2481a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m), 31, this.n), 31, this.o);
    }
}
