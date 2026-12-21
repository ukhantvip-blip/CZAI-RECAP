package a;

import android.view.KeyEvent;

/* JADX INFO: renamed from: a.Zz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0727Zz extends FH implements InterfaceC0701Yz {
    public InterfaceC0721Zt p;
    public InterfaceC0721Zt q;

    @Override // a.InterfaceC0701Yz
    public final boolean S(KeyEvent keyEvent) {
        InterfaceC0721Zt interfaceC0721Zt = this.p;
        if (interfaceC0721Zt != null) {
            return ((Boolean) interfaceC0721Zt.invoke(new C0597Uz(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // a.InterfaceC0701Yz
    public final boolean h(KeyEvent keyEvent) {
        InterfaceC0721Zt interfaceC0721Zt = this.q;
        if (interfaceC0721Zt != null) {
            return ((Boolean) interfaceC0721Zt.invoke(new C0597Uz(keyEvent))).booleanValue();
        }
        return false;
    }
}
