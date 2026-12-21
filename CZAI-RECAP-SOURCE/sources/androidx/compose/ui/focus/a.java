package androidx.compose.ui.focus;

import a.C0460Ps;
import a.GH;
import a.InterfaceC0721Zt;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final GH a(GH gh, C0460Ps c0460Ps) {
        return gh.then(new FocusRequesterElement(c0460Ps));
    }

    public static final GH b(GH gh, InterfaceC0721Zt interfaceC0721Zt) {
        return gh.then(new FocusChangedElement(interfaceC0721Zt));
    }
}
