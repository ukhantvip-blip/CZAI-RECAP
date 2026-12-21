package a;

/* JADX INFO: renamed from: a.v90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2384v90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2655a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public C2384v90(long j, long j2, long j3, long j4, long j5) {
        this.f2655a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2384v90)) {
            return false;
        }
        C2384v90 c2384v90 = (C2384v90) obj;
        return C0576Ue.d(this.f2655a, c2384v90.f2655a) && C0576Ue.d(this.b, c2384v90.b) && C0576Ue.d(this.c, c2384v90.c) && C0576Ue.d(this.d, c2384v90.d) && C0576Ue.d(this.e, c2384v90.e);
    }

    public final int hashCode() {
        int i = C0576Ue.h;
        return Long.hashCode(this.e) + LM.b(LM.b(LM.b(Long.hashCode(this.f2655a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }
}
