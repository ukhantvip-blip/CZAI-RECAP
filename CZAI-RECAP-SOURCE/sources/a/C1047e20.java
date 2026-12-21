package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: renamed from: a.e20, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1047e20 {
    public static final long b = AbstractC0673Xx.b(CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP);
    public static final long c = AbstractC0673Xx.b(Float.NaN, Float.NaN);
    public static final /* synthetic */ int d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1740a;

    public /* synthetic */ C1047e20(long j) {
        this.f1740a = j;
    }

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static final float b(long j) {
        if (j != c) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        throw new IllegalStateException("Size is unspecified".toString());
    }

    public static final float c(long j) {
        return Math.min(Math.abs(d(j)), Math.abs(b(j)));
    }

    public static final float d(long j) {
        if (j != c) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        throw new IllegalStateException("Size is unspecified".toString());
    }

    public static final boolean e(long j) {
        return d(j) <= CrownDrawing.CENTER_Y_DP || b(j) <= CrownDrawing.CENTER_Y_DP;
    }

    public static String f(long j) {
        if (j == c) {
            return "Size.Unspecified";
        }
        return "Size(" + AbstractC1768nG.V(d(j)) + ", " + AbstractC1768nG.V(b(j)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1047e20) {
            return this.f1740a == ((C1047e20) obj).f1740a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1740a);
    }

    public final String toString() {
        return f(this.f1740a);
    }
}
