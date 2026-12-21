package a;

/* JADX INFO: loaded from: classes.dex */
public final class IG {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f553a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public IG(long j, long j2, long j3, long j4, long j5, long j6) {
        this.f553a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof IG)) {
            return false;
        }
        IG ig = (IG) obj;
        return C0576Ue.d(this.f553a, ig.f553a) && C0576Ue.d(this.b, ig.b) && C0576Ue.d(this.c, ig.c) && C0576Ue.d(this.d, ig.d) && C0576Ue.d(this.e, ig.e) && C0576Ue.d(this.f, ig.f);
    }

    public final int hashCode() {
        int i = C0576Ue.h;
        return Long.hashCode(this.f) + LM.b(LM.b(LM.b(LM.b(Long.hashCode(this.f553a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }
}
