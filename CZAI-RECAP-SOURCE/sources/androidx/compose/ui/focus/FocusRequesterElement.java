package androidx.compose.ui.focus;

import a.AbstractC0155Dy;
import a.C0460Ps;
import a.C0512Rs;
import a.FH;
import a.NH;

/* JADX INFO: loaded from: classes.dex */
final class FocusRequesterElement extends NH {
    public final C0460Ps b;

    public FocusRequesterElement(C0460Ps c0460Ps) {
        this.b = c0460Ps;
    }

    @Override // a.NH
    public final FH c() {
        C0512Rs c0512Rs = new C0512Rs();
        c0512Rs.p = this.b;
        return c0512Rs;
    }

    @Override // a.NH
    public final void e(FH fh) {
        C0512Rs c0512Rs = (C0512Rs) fh;
        c0512Rs.p.f956a.m(c0512Rs);
        C0460Ps c0460Ps = this.b;
        c0512Rs.p = c0460Ps;
        c0460Ps.f956a.c(c0512Rs);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusRequesterElement) && AbstractC0155Dy.n(this.b, ((FocusRequesterElement) obj).b);
    }

    @Override // a.NH
    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.b + ')';
    }
}
