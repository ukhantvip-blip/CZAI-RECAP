package androidx.compose.ui.input.key;

import a.AbstractC0155Dy;
import a.C0727Zz;
import a.FH;
import a.InterfaceC0721Zt;
import a.NH;

/* JADX INFO: loaded from: classes.dex */
final class KeyInputElement extends NH {
    public final InterfaceC0721Zt b;
    public final InterfaceC0721Zt c;

    public KeyInputElement(InterfaceC0721Zt interfaceC0721Zt, InterfaceC0721Zt interfaceC0721Zt2) {
        this.b = interfaceC0721Zt;
        this.c = interfaceC0721Zt2;
    }

    @Override // a.NH
    public final FH c() {
        C0727Zz c0727Zz = new C0727Zz();
        c0727Zz.p = this.b;
        c0727Zz.q = this.c;
        return c0727Zz;
    }

    @Override // a.NH
    public final void e(FH fh) {
        C0727Zz c0727Zz = (C0727Zz) fh;
        c0727Zz.p = this.b;
        c0727Zz.q = this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyInputElement)) {
            return false;
        }
        KeyInputElement keyInputElement = (KeyInputElement) obj;
        return AbstractC0155Dy.n(this.b, keyInputElement.b) && AbstractC0155Dy.n(this.c, keyInputElement.c);
    }

    @Override // a.NH
    public final int hashCode() {
        InterfaceC0721Zt interfaceC0721Zt = this.b;
        int iHashCode = (interfaceC0721Zt == null ? 0 : interfaceC0721Zt.hashCode()) * 31;
        InterfaceC0721Zt interfaceC0721Zt2 = this.c;
        return iHashCode + (interfaceC0721Zt2 != null ? interfaceC0721Zt2.hashCode() : 0);
    }

    public final String toString() {
        return "KeyInputElement(onKeyEvent=" + this.b + ", onPreKeyEvent=" + this.c + ')';
    }
}
