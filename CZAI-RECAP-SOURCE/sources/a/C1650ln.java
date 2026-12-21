package a;

/* JADX INFO: renamed from: a.ln, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1650ln {
    public static final long b;
    public static final long c = Cf0.d(Float.NaN, Float.NaN);
    public static final /* synthetic */ int d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2141a;

    static {
        float f = 0;
        b = Cf0.d(f, f);
    }

    public static final float a(long j) {
        if (j != c) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        throw new IllegalStateException("DpSize is unspecified".toString());
    }

    public static final float b(long j) {
        if (j != c) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        throw new IllegalStateException("DpSize is unspecified".toString());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1650ln) {
            return this.f2141a == ((C1650ln) obj).f2141a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2141a);
    }

    public final String toString() {
        long j = c;
        long j2 = this.f2141a;
        if (j2 == j) {
            return "DpSize.Unspecified";
        }
        return ((Object) C1417in.c(b(j2))) + " x " + ((Object) C1417in.c(a(j2)));
    }
}
