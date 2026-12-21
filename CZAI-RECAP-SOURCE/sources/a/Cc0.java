package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: loaded from: classes.dex */
public abstract class Cc0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static C2672yw f256a = null;
    public static final int b = 9;
    public static final int c = 6;
    public static final int d = 10;
    public static final int e = 5;
    public static final int f = 15;
    public static final int g = 48;

    public static final long a(float f2, float f3) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
        int i = Bc0.c;
        return jFloatToRawIntBits;
    }

    public static final C2672yw b() {
        C2672yw c2672yw = f256a;
        if (c2672yw != null) {
            return c2672yw;
        }
        C2594xw c2594xw = new C2594xw("Filled.Visibility", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = AbstractC2182sc0.f2509a;
        R30 r30 = new R30(C0576Ue.b);
        C2478wP c2478wPD = AbstractC1324hb.d(12.0f, 4.5f);
        c2478wPD.c(7.0f, 4.5f, 2.73f, 7.61f, 1.0f, 12.0f);
        c2478wPD.d(1.73f, 4.39f, 6.0f, 7.5f, 11.0f, 7.5f);
        c2478wPD.k(9.27f, -3.11f, 11.0f, -7.5f);
        c2478wPD.d(-1.73f, -4.39f, -6.0f, -7.5f, -11.0f, -7.5f);
        c2478wPD.b();
        c2478wPD.i(12.0f, 17.0f);
        c2478wPD.d(-2.76f, CrownDrawing.CENTER_Y_DP, -5.0f, -2.24f, -5.0f, -5.0f);
        c2478wPD.k(2.24f, -5.0f, 5.0f, -5.0f);
        c2478wPD.k(5.0f, 2.24f, 5.0f, 5.0f);
        c2478wPD.k(-2.24f, 5.0f, -5.0f, 5.0f);
        c2478wPD.b();
        c2478wPD.i(12.0f, 9.0f);
        c2478wPD.d(-1.66f, CrownDrawing.CENTER_Y_DP, -3.0f, 1.34f, -3.0f, 3.0f);
        c2478wPD.k(1.34f, 3.0f, 3.0f, 3.0f);
        c2478wPD.k(3.0f, -1.34f, 3.0f, -3.0f);
        c2478wPD.k(-1.34f, -3.0f, -3.0f, -3.0f);
        c2478wPD.b();
        C2594xw.a(c2594xw, c2478wPD.f2727a, r30, 1.0f, 2, 1.0f);
        C2672yw c2672ywB = c2594xw.b();
        f256a = c2672ywB;
        return c2672ywB;
    }

    public static final void c(StringBuilder sb, String str) {
        if (sb.length() > 0) {
            sb.append('+');
        }
        sb.append(str);
    }
}
