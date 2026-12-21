package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: renamed from: a.kE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1532kE {
    public static final C1532kE c = new C1532kE(AbstractC1454jE.b, 17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2061a;
    public final int b;

    public C1532kE(float f, int i) {
        this.f2061a = f;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1532kE)) {
            return false;
        }
        C1532kE c1532kE = (C1532kE) obj;
        float f = c1532kE.f2061a;
        float f2 = AbstractC1454jE.f2001a;
        return Float.compare(this.f2061a, f) == 0 && this.b == c1532kE.b;
    }

    public final int hashCode() {
        float f = AbstractC1454jE.f2001a;
        return Integer.hashCode(this.b) + (Float.hashCode(this.f2061a) * 31);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("LineHeightStyle(alignment=");
        float f = this.f2061a;
        if (f == CrownDrawing.CENTER_Y_DP) {
            float f2 = AbstractC1454jE.f2001a;
            str = "LineHeightStyle.Alignment.Top";
        } else if (f == AbstractC1454jE.f2001a) {
            str = "LineHeightStyle.Alignment.Center";
        } else if (f == AbstractC1454jE.b) {
            str = "LineHeightStyle.Alignment.Proportional";
        } else if (f == AbstractC1454jE.c) {
            str = "LineHeightStyle.Alignment.Bottom";
        } else {
            str = "LineHeightStyle.Alignment(topPercentage = " + f + ')';
        }
        sb.append((Object) str);
        sb.append(", trim=");
        int i = this.b;
        if (i == 1) {
            str2 = "LineHeightStyle.Trim.FirstLineTop";
        } else if (i == 16) {
            str2 = "LineHeightStyle.Trim.LastLineBottom";
        } else if (i == 17) {
            str2 = "LineHeightStyle.Trim.Both";
        } else {
            str2 = i == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        }
        sb.append((Object) str2);
        sb.append(')');
        return sb.toString();
    }
}
