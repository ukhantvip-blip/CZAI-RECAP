package a;

/* JADX INFO: renamed from: a.kd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1560kd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2080a;
    public final long b;
    public final long c;
    public final long d;

    public C1560kd(long j, long j2, long j3, long j4) {
        this.f2080a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1560kd)) {
            return false;
        }
        C1560kd c1560kd = (C1560kd) obj;
        return C0576Ue.d(this.f2080a, c1560kd.f2080a) && C0576Ue.d(this.b, c1560kd.b) && C0576Ue.d(this.c, c1560kd.c) && C0576Ue.d(this.d, c1560kd.d);
    }

    public final int hashCode() {
        int i = C0576Ue.h;
        return Long.hashCode(this.d) + LM.b(LM.b(Long.hashCode(this.f2080a) * 31, 31, this.b), 31, this.c);
    }
}
