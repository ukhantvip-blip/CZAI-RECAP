package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: loaded from: classes.dex */
public final class S7 extends T7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f1089a;
    public float b;
    public float c;
    public float d;

    public S7(float f, float f2, float f3, float f4) {
        this.f1089a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    @Override // a.T7
    public final float a(int i) {
        if (i == 0) {
            return this.f1089a;
        }
        if (i == 1) {
            return this.b;
        }
        if (i != 2) {
            return i != 3 ? CrownDrawing.CENTER_Y_DP : this.d;
        }
        return this.c;
    }

    @Override // a.T7
    public final int b() {
        return 4;
    }

    @Override // a.T7
    public final T7 c() {
        return new S7(CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP);
    }

    @Override // a.T7
    public final void d() {
        this.f1089a = CrownDrawing.CENTER_Y_DP;
        this.b = CrownDrawing.CENTER_Y_DP;
        this.c = CrownDrawing.CENTER_Y_DP;
        this.d = CrownDrawing.CENTER_Y_DP;
    }

    @Override // a.T7
    public final void e(float f, int i) {
        if (i == 0) {
            this.f1089a = f;
            return;
        }
        if (i == 1) {
            this.b = f;
        } else if (i == 2) {
            this.c = f;
        } else {
            if (i != 3) {
                return;
            }
            this.d = f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof S7) {
            S7 s7 = (S7) obj;
            if (s7.f1089a == this.f1089a && s7.b == this.b && s7.c == this.c && s7.d == this.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC0329Kq.a(this.c, AbstractC0329Kq.a(this.b, Float.hashCode(this.f1089a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.f1089a + ", v2 = " + this.b + ", v3 = " + this.c + ", v4 = " + this.d;
    }
}
