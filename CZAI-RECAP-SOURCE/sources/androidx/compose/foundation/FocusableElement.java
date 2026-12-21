package androidx.compose.foundation;

import a.AbstractC0155Dy;
import a.C0201Fs;
import a.C0227Gs;
import a.C0668Xs;
import a.C0720Zs;
import a.FH;
import a.II;
import a.JI;
import a.NH;

/* JADX INFO: loaded from: classes.dex */
final class FocusableElement extends NH {
    public final II b;

    public FocusableElement(II ii) {
        this.b = ii;
    }

    @Override // a.NH
    public final FH c() {
        return new C0720Zs(this.b);
    }

    @Override // a.NH
    public final void e(FH fh) {
        C0201Fs c0201Fs;
        C0668Xs c0668Xs = ((C0720Zs) fh).t;
        II ii = c0668Xs.p;
        II ii2 = this.b;
        if (AbstractC0155Dy.n(ii, ii2)) {
            return;
        }
        II ii3 = c0668Xs.p;
        if (ii3 != null && (c0201Fs = c0668Xs.q) != null) {
            ((JI) ii3).b(new C0227Gs(c0201Fs));
        }
        c0668Xs.q = null;
        c0668Xs.p = ii2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FocusableElement) {
            return AbstractC0155Dy.n(this.b, ((FocusableElement) obj).b);
        }
        return false;
    }

    @Override // a.NH
    public final int hashCode() {
        II ii = this.b;
        if (ii != null) {
            return ii.hashCode();
        }
        return 0;
    }
}
