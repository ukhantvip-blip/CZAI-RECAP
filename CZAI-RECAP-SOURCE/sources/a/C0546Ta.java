package a;

import com.recapai.app.ui.components.NoInternetPopupKt;
import com.recapai.app.ui.screens.BilibiliLoginScreenKt;
import com.recapai.app.ui.screens.BilibiliScreenKt;
import com.recapai.app.ui.screens.ThumbnailMakerScreenKt;

/* JADX INFO: renamed from: a.Ta, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0546Ta implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1177a;
    public final /* synthetic */ InterfaceC0695Yt b;
    public final /* synthetic */ InterfaceC0695Yt c;
    public final /* synthetic */ int d;

    public /* synthetic */ C0546Ta(InterfaceC0695Yt interfaceC0695Yt, InterfaceC0695Yt interfaceC0695Yt2, int i, int i2) {
        this.f1177a = i2;
        this.b = interfaceC0695Yt;
        this.c = interfaceC0695Yt2;
        this.d = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f1177a;
        InterfaceC1411ih interfaceC1411ih = (InterfaceC1411ih) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                return BilibiliLoginScreenKt.BilibiliLoginScreen$lambda$12(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            case 1:
                return BilibiliScreenKt.BilibiliScreen$lambda$36(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            case 2:
                return NoInternetPopupKt.NoInternetPopup$lambda$0(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            default:
                return ThumbnailMakerScreenKt.ThumbnailMakerScreen$lambda$4(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
        }
    }
}
