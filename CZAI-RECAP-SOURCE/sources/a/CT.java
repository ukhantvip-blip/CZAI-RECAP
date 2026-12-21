package a;

/* JADX INFO: loaded from: classes.dex */
public final class CT {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f245a;
    public final long b;
    public final long c;
    public final long d;

    public CT(long j, long j2, long j3, long j4) {
        this.f245a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof CT)) {
            return false;
        }
        CT ct = (CT) obj;
        return C0576Ue.d(this.f245a, ct.f245a) && C0576Ue.d(this.b, ct.b) && C0576Ue.d(this.c, ct.c) && C0576Ue.d(this.d, ct.d);
    }

    public final int hashCode() {
        int i = C0576Ue.h;
        return Long.hashCode(this.d) + LM.b(LM.b(Long.hashCode(this.f245a) * 31, 31, this.b), 31, this.c);
    }
}
