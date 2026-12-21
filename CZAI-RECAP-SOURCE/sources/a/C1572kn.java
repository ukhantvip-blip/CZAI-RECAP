package a;

/* JADX INFO: renamed from: a.kn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1572kn {
    public static final long b;
    public static final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2088a;

    static {
        float f = 0;
        Cf0.c(f, f);
        b = Cf0.c(Float.NaN, Float.NaN);
    }

    public /* synthetic */ C1572kn(long j) {
        this.f2088a = j;
    }

    public static final float a(long j) {
        if (j != b) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        throw new IllegalStateException("DpOffset is unspecified".toString());
    }

    public static final float b(long j) {
        if (j != b) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        throw new IllegalStateException("DpOffset is unspecified".toString());
    }

    public static String c(long j) {
        if (j == b) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) C1417in.c(a(j))) + ", " + ((Object) C1417in.c(b(j))) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1572kn) {
            return this.f2088a == ((C1572kn) obj).f2088a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2088a);
    }

    public final String toString() {
        return c(this.f2088a);
    }
}
