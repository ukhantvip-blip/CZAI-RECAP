package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: loaded from: classes.dex */
public final class P7 extends T7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f915a;

    public P7(float f) {
        this.f915a = f;
    }

    @Override // a.T7
    public final float a(int i) {
        return i == 0 ? this.f915a : CrownDrawing.CENTER_Y_DP;
    }

    @Override // a.T7
    public final int b() {
        return 1;
    }

    @Override // a.T7
    public final T7 c() {
        return new P7(CrownDrawing.CENTER_Y_DP);
    }

    @Override // a.T7
    public final void d() {
        this.f915a = CrownDrawing.CENTER_Y_DP;
    }

    @Override // a.T7
    public final void e(float f, int i) {
        if (i == 0) {
            this.f915a = f;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof P7) && ((P7) obj).f915a == this.f915a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f915a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.f915a;
    }
}
