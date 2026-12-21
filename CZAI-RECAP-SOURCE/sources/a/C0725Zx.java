package a;

/* JADX INFO: renamed from: a.Zx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0725Zx {
    public static final long b = AbstractC2438vw.d(0, 0);
    public static final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1523a;

    public /* synthetic */ C0725Zx(long j) {
        this.f1523a = j;
    }

    public static long a(long j, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = (int) (j >> 32);
        }
        if ((i3 & 2) != 0) {
            i2 = (int) (j & 4294967295L);
        }
        return AbstractC2438vw.d(i, i2);
    }

    public static final boolean b(long j, long j2) {
        return j == j2;
    }

    public static String c(long j) {
        StringBuilder sb = new StringBuilder("(");
        sb.append((int) (j >> 32));
        sb.append(", ");
        return J7.m(sb, (int) (j & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0725Zx) {
            return this.f1523a == ((C0725Zx) obj).f1523a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1523a);
    }

    public final String toString() {
        return c(this.f1523a);
    }
}
