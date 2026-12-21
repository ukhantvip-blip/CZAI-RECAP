package androidx.compose.ui.input.rotary;

import a.AbstractC0155Dy;
import a.C2133s1;
import a.C2252tX;
import a.FH;
import a.InterfaceC0721Zt;
import a.NH;

/* JADX INFO: loaded from: classes.dex */
final class RotaryInputElement extends NH {
    public final InterfaceC0721Zt b = C2133s1.d;

    @Override // a.NH
    public final FH c() {
        C2252tX c2252tX = new C2252tX();
        c2252tX.p = this.b;
        c2252tX.q = null;
        return c2252tX;
    }

    @Override // a.NH
    public final void e(FH fh) {
        C2252tX c2252tX = (C2252tX) fh;
        c2252tX.p = this.b;
        c2252tX.q = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RotaryInputElement) {
            return AbstractC0155Dy.n(this.b, ((RotaryInputElement) obj).b) && AbstractC0155Dy.n(null, null);
        }
        return false;
    }

    @Override // a.NH
    public final int hashCode() {
        InterfaceC0721Zt interfaceC0721Zt = this.b;
        return (interfaceC0721Zt == null ? 0 : interfaceC0721Zt.hashCode()) * 31;
    }

    public final String toString() {
        return "RotaryInputElement(onRotaryScrollEvent=" + this.b + ", onPreRotaryScrollEvent=null)";
    }
}
