package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: loaded from: classes.dex */
public final class Bc0 {
    public static final long b = Cc0.a(CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP);
    public static final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f202a;

    public /* synthetic */ Bc0(long j) {
        this.f202a = j;
    }

    public static long a(float f, float f2, int i, long j) {
        if ((i & 1) != 0) {
            f = b(j);
        }
        if ((i & 2) != 0) {
            f2 = c(j);
        }
        return Cc0.a(f, f2);
    }

    public static final float b(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float c(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static final long d(long j, long j2) {
        return Cc0.a(b(j) - b(j2), c(j) - c(j2));
    }

    public static final long e(long j, long j2) {
        return Cc0.a(b(j2) + b(j), c(j2) + c(j));
    }

    public static String f(long j) {
        return "(" + b(j) + ", " + c(j) + ") px/sec";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Bc0) {
            return this.f202a == ((Bc0) obj).f202a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f202a);
    }

    public final String toString() {
        return f(this.f202a);
    }
}
