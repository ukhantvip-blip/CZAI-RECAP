package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: loaded from: classes.dex */
public final class R7 extends T7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f1028a;
    public float b;
    public float c;

    public R7(float f, float f2, float f3) {
        this.f1028a = f;
        this.b = f2;
        this.c = f3;
    }

    @Override // a.T7
    public final float a(int i) {
        if (i == 0) {
            return this.f1028a;
        }
        if (i != 1) {
            return i != 2 ? CrownDrawing.CENTER_Y_DP : this.c;
        }
        return this.b;
    }

    @Override // a.T7
    public final int b() {
        return 3;
    }

    @Override // a.T7
    public final T7 c() {
        return new R7(CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP);
    }

    @Override // a.T7
    public final void d() {
        this.f1028a = CrownDrawing.CENTER_Y_DP;
        this.b = CrownDrawing.CENTER_Y_DP;
        this.c = CrownDrawing.CENTER_Y_DP;
    }

    @Override // a.T7
    public final void e(float f, int i) {
        if (i == 0) {
            this.f1028a = f;
        } else if (i == 1) {
            this.b = f;
        } else {
            if (i != 2) {
                return;
            }
            this.c = f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof R7) {
            R7 r7 = (R7) obj;
            if (r7.f1028a == this.f1028a && r7.b == this.b && r7.c == this.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + AbstractC0329Kq.a(this.b, Float.hashCode(this.f1028a) * 31, 31);
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.f1028a + ", v2 = " + this.b + ", v3 = " + this.c;
    }
}
