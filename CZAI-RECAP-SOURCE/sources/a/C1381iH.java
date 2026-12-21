package a;

import android.window.OnBackInvokedCallback;

/* JADX INFO: renamed from: a.iH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1381iH implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1955a;
    public final /* synthetic */ InterfaceC0695Yt b;

    public /* synthetic */ C1381iH(InterfaceC0695Yt interfaceC0695Yt, int i) {
        this.f1955a = i;
        this.b = interfaceC0695Yt;
    }

    public final void onBackInvoked() {
        switch (this.f1955a) {
            case 0:
                this.b.invoke();
                break;
            default:
                InterfaceC0695Yt interfaceC0695Yt = this.b;
                AbstractC0155Dy.u(interfaceC0695Yt, "$onBackInvoked");
                interfaceC0695Yt.invoke();
                break;
        }
    }
}
