package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: renamed from: a.sj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2191sj implements InterfaceC2196so {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2519a;
    public final float b;
    public final float c;

    public C2191sj(float f, float f2, float f3) {
        this.f2519a = f;
        this.b = f2;
        this.c = f3;
        if (Float.isNaN(f) || Float.isNaN(f2) || Float.isNaN(f3) || Float.isNaN(1.0f)) {
            throw new IllegalArgumentException(("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f + ", " + f2 + ", " + f3 + ", 1.0.").toString());
        }
    }

    public static float b(float f, float f2, float f3) {
        float f4 = 3;
        float f5 = 1 - f3;
        return (f3 * f3 * f3) + (f4 * f2 * f5 * f3 * f3) + (f * f4 * f5 * f5 * f3);
    }

    @Override // a.InterfaceC2196so
    public final float a(float f) {
        float f2 = CrownDrawing.CENTER_Y_DP;
        if (f <= CrownDrawing.CENTER_Y_DP || f >= 1.0f) {
            return f;
        }
        float f3 = 1.0f;
        while (true) {
            float f4 = (f2 + f3) / 2;
            float fB = b(this.f2519a, this.c, f4);
            if (Math.abs(f - fB) < 0.001f) {
                return b(this.b, 1.0f, f4);
            }
            if (fB < f) {
                f2 = f4;
            } else {
                f3 = f4;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2191sj) {
            C2191sj c2191sj = (C2191sj) obj;
            if (this.f2519a == c2191sj.f2519a && this.b == c2191sj.b && this.c == c2191sj.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + AbstractC0329Kq.a(this.c, AbstractC0329Kq.a(this.b, Float.hashCode(this.f2519a) * 31, 31), 31);
    }
}
