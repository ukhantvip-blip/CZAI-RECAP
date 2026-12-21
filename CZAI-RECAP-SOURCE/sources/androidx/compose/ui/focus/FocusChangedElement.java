package androidx.compose.ui.focus;

import a.AbstractC0155Dy;
import a.C0123Cs;
import a.FH;
import a.InterfaceC0721Zt;
import a.NH;

/* JADX INFO: loaded from: classes.dex */
final class FocusChangedElement extends NH {
    public final InterfaceC0721Zt b;

    public FocusChangedElement(InterfaceC0721Zt interfaceC0721Zt) {
        this.b = interfaceC0721Zt;
    }

    @Override // a.NH
    public final FH c() {
        C0123Cs c0123Cs = new C0123Cs();
        c0123Cs.p = this.b;
        return c0123Cs;
    }

    @Override // a.NH
    public final void e(FH fh) {
        ((C0123Cs) fh).p = this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusChangedElement) && AbstractC0155Dy.n(this.b, ((FocusChangedElement) obj).b);
    }

    @Override // a.NH
    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "FocusChangedElement(onFocusChanged=" + this.b + ')';
    }
}
