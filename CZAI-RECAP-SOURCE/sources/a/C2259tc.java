package a;

/* JADX INFO: renamed from: a.tc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2259tc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2567a;
    public final long b;
    public final long c;
    public final long d;

    public C2259tc(long j, long j2, long j3, long j4) {
        this.f2567a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final C2259tc a(long j, long j2, long j3, long j4) {
        long j5 = C0576Ue.g;
        return new C2259tc(j != j5 ? j : this.f2567a, j2 != j5 ? j2 : this.b, j3 != j5 ? j3 : this.c, j4 != j5 ? j4 : this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2259tc)) {
            return false;
        }
        C2259tc c2259tc = (C2259tc) obj;
        return C0576Ue.d(this.f2567a, c2259tc.f2567a) && C0576Ue.d(this.b, c2259tc.b) && C0576Ue.d(this.c, c2259tc.c) && C0576Ue.d(this.d, c2259tc.d);
    }

    public final int hashCode() {
        int i = C0576Ue.h;
        return Long.hashCode(this.d) + LM.b(LM.b(Long.hashCode(this.f2567a) * 31, 31, this.b), 31, this.c);
    }
}
