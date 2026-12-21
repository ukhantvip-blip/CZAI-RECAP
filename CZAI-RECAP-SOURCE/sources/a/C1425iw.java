package a;

/* JADX INFO: renamed from: a.iw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1425iw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1983a;
    public final long b;
    public final long c;
    public final long d;

    public C1425iw(long j, long j2, long j3, long j4) {
        this.f1983a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1425iw)) {
            return false;
        }
        C1425iw c1425iw = (C1425iw) obj;
        return C0576Ue.d(this.f1983a, c1425iw.f1983a) && C0576Ue.d(this.b, c1425iw.b) && C0576Ue.d(this.c, c1425iw.c) && C0576Ue.d(this.d, c1425iw.d);
    }

    public final int hashCode() {
        int i = C0576Ue.h;
        return Long.hashCode(this.d) + LM.b(LM.b(Long.hashCode(this.f1983a) * 31, 31, this.b), 31, this.c);
    }
}
