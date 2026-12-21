package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: renamed from: a.aM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0761aM {
    public static final long b = AbstractC0569Tx.f(CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP);
    public static final long c = AbstractC0569Tx.f(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final long d = AbstractC0569Tx.f(Float.NaN, Float.NaN);
    public static final /* synthetic */ int e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1549a;

    public /* synthetic */ C0761aM(long j) {
        this.f1549a = j;
    }

    public static long a(int i, long j) {
        int i2 = i & 1;
        float fE = CrownDrawing.CENTER_Y_DP;
        float fD = i2 != 0 ? d(j) : 0.0f;
        if ((i & 2) != 0) {
            fE = e(j);
        }
        return AbstractC0569Tx.f(fD, fE);
    }

    public static final boolean b(long j, long j2) {
        return j == j2;
    }

    public static final float c(long j) {
        return (float) Math.sqrt((e(j) * e(j)) + (d(j) * d(j)));
    }

    public static final float d(long j) {
        if (j != d) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        throw new IllegalStateException("Offset is unspecified".toString());
    }

    public static final float e(long j) {
        if (j != d) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        throw new IllegalStateException("Offset is unspecified".toString());
    }

    public static final long f(long j, long j2) {
        return AbstractC0569Tx.f(d(j) - d(j2), e(j) - e(j2));
    }

    public static final long g(long j, long j2) {
        return AbstractC0569Tx.f(d(j2) + d(j), e(j2) + e(j));
    }

    public static final long h(float f, long j) {
        return AbstractC0569Tx.f(d(j) * f, e(j) * f);
    }

    public static String i(long j) {
        if (!AbstractC0569Tx.G(j)) {
            return "Offset.Unspecified";
        }
        return "Offset(" + AbstractC1768nG.V(d(j)) + ", " + AbstractC1768nG.V(e(j)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0761aM) {
            return this.f1549a == ((C0761aM) obj).f1549a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1549a);
    }

    public final String toString() {
        return i(this.f1549a);
    }
}
