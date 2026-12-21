package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: loaded from: classes.dex */
public final class BX {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f195a = CrownDrawing.CENTER_Y_DP;
    public boolean b = true;
    public AbstractC2504wk c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BX)) {
            return false;
        }
        BX bx = (BX) obj;
        return Float.compare(this.f195a, bx.f195a) == 0 && this.b == bx.b && AbstractC0155Dy.n(this.c, bx.c);
    }

    public final int hashCode() {
        int iE = AbstractC2146s70.e(Float.hashCode(this.f195a) * 31, 31, this.b);
        AbstractC2504wk abstractC2504wk = this.c;
        return iE + (abstractC2504wk == null ? 0 : abstractC2504wk.hashCode());
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.f195a + ", fill=" + this.b + ", crossAxisAlignment=" + this.c + ')';
    }
}
