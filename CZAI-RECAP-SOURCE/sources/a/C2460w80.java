package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: renamed from: a.w80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2460w80 {
    public static final C2460w80 c = new C2460w80(1.0f, CrownDrawing.CENTER_Y_DP);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2715a;
    public final float b;

    public C2460w80(float f, float f2) {
        this.f2715a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2460w80)) {
            return false;
        }
        C2460w80 c2460w80 = (C2460w80) obj;
        return this.f2715a == c2460w80.f2715a && this.b == c2460w80.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f2715a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextGeometricTransform(scaleX=");
        sb.append(this.f2715a);
        sb.append(", skewX=");
        return J7.l(sb, this.b, ')');
    }
}
