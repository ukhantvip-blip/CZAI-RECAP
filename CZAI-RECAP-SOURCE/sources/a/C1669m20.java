package a;

/* JADX INFO: renamed from: a.m20, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1669m20 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2153a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;

    public C1669m20(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
        this.f2153a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
        this.i = j9;
        this.j = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1669m20)) {
            return false;
        }
        C1669m20 c1669m20 = (C1669m20) obj;
        return C0576Ue.d(this.f2153a, c1669m20.f2153a) && C0576Ue.d(this.b, c1669m20.b) && C0576Ue.d(this.c, c1669m20.c) && C0576Ue.d(this.d, c1669m20.d) && C0576Ue.d(this.e, c1669m20.e) && C0576Ue.d(this.f, c1669m20.f) && C0576Ue.d(this.g, c1669m20.g) && C0576Ue.d(this.h, c1669m20.h) && C0576Ue.d(this.i, c1669m20.i) && C0576Ue.d(this.j, c1669m20.j);
    }

    public final int hashCode() {
        int i = C0576Ue.h;
        return Long.hashCode(this.j) + LM.b(LM.b(LM.b(LM.b(LM.b(LM.b(LM.b(LM.b(Long.hashCode(this.f2153a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i);
    }
}
