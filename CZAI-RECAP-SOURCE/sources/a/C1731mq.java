package a;

/* JADX INFO: renamed from: a.mq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1731mq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2200a;
    public final long b;

    public C1731mq(long j, long j2) {
        if (j2 == 0) {
            this.f2200a = 0L;
            this.b = 1L;
        } else {
            this.f2200a = j;
            this.b = j2;
        }
    }

    public final String toString() {
        return this.f2200a + "/" + this.b;
    }
}
