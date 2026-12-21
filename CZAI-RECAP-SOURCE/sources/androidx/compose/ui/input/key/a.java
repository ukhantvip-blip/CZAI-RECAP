package androidx.compose.ui.input.key;

import a.GH;
import a.InterfaceC0721Zt;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final GH a(InterfaceC0721Zt interfaceC0721Zt) {
        return new KeyInputElement(interfaceC0721Zt, null);
    }

    public static final GH b(GH gh, InterfaceC0721Zt interfaceC0721Zt) {
        return gh.then(new KeyInputElement(null, interfaceC0721Zt));
    }
}
