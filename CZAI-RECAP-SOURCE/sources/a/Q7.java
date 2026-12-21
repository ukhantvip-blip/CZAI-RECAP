package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: loaded from: classes.dex */
public final class Q7 extends T7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f971a;
    public float b;

    public Q7(float f, float f2) {
        this.f971a = f;
        this.b = f2;
    }

    @Override // a.T7
    public final float a(int i) {
        if (i != 0) {
            return i != 1 ? CrownDrawing.CENTER_Y_DP : this.b;
        }
        return this.f971a;
    }

    @Override // a.T7
    public final int b() {
        return 2;
    }

    @Override // a.T7
    public final T7 c() {
        return new Q7(CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP);
    }

    @Override // a.T7
    public final void d() {
        this.f971a = CrownDrawing.CENTER_Y_DP;
        this.b = CrownDrawing.CENTER_Y_DP;
    }

    @Override // a.T7
    public final void e(float f, int i) {
        if (i == 0) {
            this.f971a = f;
        } else {
            if (i != 1) {
                return;
            }
            this.b = f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Q7) {
            Q7 q7 = (Q7) obj;
            if (q7.f971a == this.f971a && q7.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f971a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.f971a + ", v2 = " + this.b;
    }
}
