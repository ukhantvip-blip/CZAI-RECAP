package a;

import com.recapai.app.ui.components.WatermarkPopupKt;
import com.recapai.app.ui.screens.AutoProgressScreenKt;
import com.recapai.app.ui.screens.AutoProgressSettingsUi;
import com.recapai.app.ui.screens.EpisodeMakerPremiumKt;
import com.recapai.app.ui.screens.OverlayPanelKt;
import com.recapai.app.ui.theme.Part1Colors;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class N9 implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f806a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ N9(AutoProgressSettingsUi autoProgressSettingsUi, boolean z, InterfaceC0695Yt interfaceC0695Yt, InterfaceC0721Zt interfaceC0721Zt, int i) {
        this.e = autoProgressSettingsUi;
        this.b = z;
        this.c = interfaceC0695Yt;
        this.f = interfaceC0721Zt;
        this.d = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f806a) {
            case 0:
                return AutoProgressScreenKt.SettingsCard$lambda$111((AutoProgressSettingsUi) this.e, this.b, (InterfaceC0695Yt) this.c, (InterfaceC0721Zt) this.f, this.d, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            case 1:
                return EpisodeMakerPremiumKt.EpisodePickPremium$lambda$14(this.b, (String) this.e, (String) this.f, (InterfaceC0695Yt) this.c, this.d, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            case 2:
                return OverlayPanelKt.FontDialogRow$lambda$92((String) this.e, this.b, (Part1Colors) this.f, (InterfaceC0695Yt) this.c, this.d, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            default:
                return WatermarkPopupKt.SheetToggleRow$lambda$9((String) this.e, (String) this.c, this.b, (InterfaceC0721Zt) this.f, this.d, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
        }
    }

    public /* synthetic */ N9(String str, String str2, boolean z, InterfaceC0721Zt interfaceC0721Zt, int i) {
        this.e = str;
        this.c = str2;
        this.b = z;
        this.f = interfaceC0721Zt;
        this.d = i;
    }

    public /* synthetic */ N9(String str, boolean z, Part1Colors part1Colors, InterfaceC0695Yt interfaceC0695Yt, int i) {
        this.e = str;
        this.b = z;
        this.f = part1Colors;
        this.c = interfaceC0695Yt;
        this.d = i;
    }

    public /* synthetic */ N9(boolean z, String str, String str2, InterfaceC0695Yt interfaceC0695Yt, int i) {
        this.b = z;
        this.e = str;
        this.f = str2;
        this.c = interfaceC0695Yt;
        this.d = i;
    }
}
