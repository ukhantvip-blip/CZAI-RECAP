package a;

import com.recapai.app.ui.screens.OverlayPanelKt;
import com.recapai.app.ui.screens.RenderScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class XN implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1388a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ InterfaceC0721Zt c;
    public final /* synthetic */ int d;

    public /* synthetic */ XN(boolean z, InterfaceC0721Zt interfaceC0721Zt, int i, int i2) {
        this.f1388a = i2;
        this.b = z;
        this.c = interfaceC0721Zt;
        this.d = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f1388a;
        InterfaceC1411ih interfaceC1411ih = (InterfaceC1411ih) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                return OverlayPanelKt.OverlayLockToggle$lambda$14(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            default:
                return RenderScreenKt.Phase1Switch$lambda$209(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
        }
    }
}
