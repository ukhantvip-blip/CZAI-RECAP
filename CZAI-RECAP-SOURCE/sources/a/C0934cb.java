package a;

import com.recapai.app.ui.components.VideoPreviewDialogKt;
import com.recapai.app.ui.components.VoicePickerComponentsKt;
import com.recapai.app.ui.screens.BilibiliScreenKt;
import com.recapai.app.ui.screens.LicenseScreensCommonKt;
import com.recapai.app.ui.screens.NotificationsScreenKt;
import com.recapai.app.ui.screens.ThumbnailMakerScreenKt;
import com.recapai.app.ui.screens.support.SupportSendScreenKt;

/* JADX INFO: renamed from: a.cb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0934cb implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1671a;
    public final /* synthetic */ String b;
    public final /* synthetic */ InterfaceC0695Yt c;
    public final /* synthetic */ int d;

    public /* synthetic */ C0934cb(String str, InterfaceC0695Yt interfaceC0695Yt, int i, int i2) {
        this.f1671a = i2;
        this.b = str;
        this.c = interfaceC0695Yt;
        this.d = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f1671a;
        InterfaceC1411ih interfaceC1411ih = (InterfaceC1411ih) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                return BilibiliScreenKt.LinkAction$lambda$42(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            case 1:
                return LicenseScreensCommonKt.LicenseSecondaryButton$lambda$5(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            case 2:
                return NotificationsScreenKt.AnnouncementDetailScreen$lambda$31(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            case 3:
                return NotificationsScreenKt.AnnouncementImageViewerDialog$lambda$20(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            case 4:
                return SupportSendScreenKt.SupportWalletButton$lambda$34(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            case 5:
                return ThumbnailMakerScreenKt.ThumbnailGradientButton$lambda$81(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            case 6:
                return VideoPreviewDialogKt.VideoPreviewDialog$lambda$5(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            default:
                return VoicePickerComponentsKt.PopoverStepper$lambda$40(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
        }
    }
}
