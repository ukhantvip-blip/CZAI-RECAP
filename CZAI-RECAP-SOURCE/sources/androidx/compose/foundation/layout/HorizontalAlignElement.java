package androidx.compose.foundation.layout;

import a.AbstractC0155Dy;
import a.C0079Ba;
import a.C0359Lv;
import a.FH;
import a.I3;
import a.NH;

/* JADX INFO: loaded from: classes.dex */
public final class HorizontalAlignElement extends NH {
    public final I3 b;

    public HorizontalAlignElement(C0079Ba c0079Ba) {
        this.b = c0079Ba;
    }

    @Override // a.NH
    public final FH c() {
        C0359Lv c0359Lv = new C0359Lv();
        c0359Lv.p = this.b;
        return c0359Lv;
    }

    @Override // a.NH
    public final void e(FH fh) {
        ((C0359Lv) fh).p = this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        HorizontalAlignElement horizontalAlignElement = obj instanceof HorizontalAlignElement ? (HorizontalAlignElement) obj : null;
        if (horizontalAlignElement == null) {
            return false;
        }
        return AbstractC0155Dy.n(this.b, horizontalAlignElement.b);
    }

    @Override // a.NH
    public final int hashCode() {
        return this.b.hashCode();
    }
}
