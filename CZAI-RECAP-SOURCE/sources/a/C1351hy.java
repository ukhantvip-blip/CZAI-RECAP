package a;

/* JADX INFO: renamed from: a.hy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1351hy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1933a;

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static String b(long j) {
        return ((int) (j >> 32)) + " x " + ((int) (j & 4294967295L));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1351hy) {
            return this.f1933a == ((C1351hy) obj).f1933a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1933a);
    }

    public final String toString() {
        return b(this.f1933a);
    }
}
