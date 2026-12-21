package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: loaded from: classes.dex */
public final class MR {
    public static final MR g = new MR(CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, 63);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f764a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public MR(float f, float f2, float f3, float f4, float f5, float f6, int i) {
        f = (i & 1) != 0 ? 0.0f : f;
        f2 = (i & 2) != 0 ? 1.0f : f2;
        f3 = (i & 4) != 0 ? 1.0f : f3;
        f4 = (i & 8) != 0 ? 0.0f : f4;
        f5 = (i & 16) != 0 ? 0.0f : f5;
        f6 = (i & 32) != 0 ? 0.0f : f6;
        this.f764a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
    }

    public final boolean a() {
        return this.f764a == CrownDrawing.CENTER_Y_DP && this.b == 1.0f && this.c == 1.0f && this.d == CrownDrawing.CENTER_Y_DP && this.e == CrownDrawing.CENTER_Y_DP && this.f == CrownDrawing.CENTER_Y_DP;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MR)) {
            return false;
        }
        MR mr = (MR) obj;
        return Float.compare(this.f764a, mr.f764a) == 0 && Float.compare(this.b, mr.b) == 0 && Float.compare(this.c, mr.c) == 0 && Float.compare(this.d, mr.d) == 0 && Float.compare(this.e, mr.e) == 0 && Float.compare(this.f, mr.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + AbstractC0329Kq.a(this.e, AbstractC0329Kq.a(this.d, AbstractC0329Kq.a(this.c, AbstractC0329Kq.a(this.b, Float.hashCode(this.f764a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "PresetParams(brightness=" + this.f764a + ", contrast=" + this.b + ", saturation=" + this.c + ", temperature=" + this.d + ", tint=" + this.e + ", fade=" + this.f + ")";
    }
}
