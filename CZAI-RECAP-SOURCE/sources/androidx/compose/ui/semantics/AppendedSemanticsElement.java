package androidx.compose.ui.semantics;

import a.AbstractC0155Dy;
import a.C1801ni;
import a.FH;
import a.InterfaceC0721Zt;
import a.NH;
import a.SZ;
import a.TZ;

/* JADX INFO: loaded from: classes.dex */
public final class AppendedSemanticsElement extends NH implements TZ {
    public final boolean b;
    public final InterfaceC0721Zt c;

    public AppendedSemanticsElement(boolean z, InterfaceC0721Zt interfaceC0721Zt) {
        this.b = z;
        this.c = interfaceC0721Zt;
    }

    @Override // a.TZ
    public final SZ b() {
        SZ sz = new SZ();
        sz.b = this.b;
        this.c.invoke(sz);
        return sz;
    }

    @Override // a.NH
    public final FH c() {
        return new C1801ni(this.b, false, this.c);
    }

    @Override // a.NH
    public final void e(FH fh) {
        C1801ni c1801ni = (C1801ni) fh;
        c1801ni.p = this.b;
        c1801ni.r = this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppendedSemanticsElement)) {
            return false;
        }
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) obj;
        return this.b == appendedSemanticsElement.b && AbstractC0155Dy.n(this.c, appendedSemanticsElement.c);
    }

    @Override // a.NH
    public final int hashCode() {
        return this.c.hashCode() + (Boolean.hashCode(this.b) * 31);
    }

    public final String toString() {
        return "AppendedSemanticsElement(mergeDescendants=" + this.b + ", properties=" + this.c + ')';
    }
}
