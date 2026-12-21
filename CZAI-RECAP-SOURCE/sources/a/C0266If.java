package a;

import com.recapai.app.ui.navigation.RecapNavHostKt;
import com.recapai.app.ui.screens.EpisodeMakerScreenKt;
import com.recapai.app.ui.screens.HelpAboutScreenKt;
import com.recapai.app.ui.screens.SettingsScreenKt;
import com.recapai.app.ui.screens.ThumbnailMakerScreenKt;
import com.recapai.app.ui.screens.combine.CombineClipsScreenKt;
import com.recapai.app.ui.screens.support.SupportHomeScreenKt;

/* JADX INFO: renamed from: a.If, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0266If implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f572a;
    public final /* synthetic */ InterfaceC0695Yt b;
    public final /* synthetic */ int c;

    public /* synthetic */ C0266If(InterfaceC0695Yt interfaceC0695Yt, int i, int i2) {
        this.f572a = i2;
        this.b = interfaceC0695Yt;
        this.c = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f572a;
        InterfaceC1411ih interfaceC1411ih = (InterfaceC1411ih) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                return CombineClipsScreenKt.CombineClipsScreen$lambda$10(this.b, this.c, interfaceC1411ih, iIntValue);
            case 1:
                return EpisodeMakerScreenKt.EpisodeMakerScreen$lambda$26(this.b, this.c, interfaceC1411ih, iIntValue);
            case 2:
                return EpisodeMakerScreenKt.EpisodeMakerScreen$lambda$31(this.b, this.c, interfaceC1411ih, iIntValue);
            case 3:
                return EpisodeMakerScreenKt.EpisodeMakerScreen$lambda$37(this.b, this.c, interfaceC1411ih, iIntValue);
            case 4:
                return HelpAboutScreenKt.HelpSettingsScreen$lambda$18(this.b, this.c, interfaceC1411ih, iIntValue);
            case 5:
                return RecapNavHostKt.ReportContentReady$lambda$70(this.b, this.c, interfaceC1411ih, iIntValue);
            case 6:
                return SettingsScreenKt.ApiKeysSettingsScreen$lambda$177(this.b, this.c, interfaceC1411ih, iIntValue);
            case 7:
                return SettingsScreenKt.FontsSettingsScreen$lambda$251(this.b, this.c, interfaceC1411ih, iIntValue);
            case 8:
                return SettingsScreenKt.BackgroundSettingsScreen$lambda$259(this.b, this.c, interfaceC1411ih, iIntValue);
            case 9:
                return SettingsScreenKt.ServersSettingsScreen$lambda$214(this.b, this.c, interfaceC1411ih, iIntValue);
            case 10:
                return SupportHomeScreenKt.SupportChip$lambda$14(this.b, this.c, interfaceC1411ih, iIntValue);
            default:
                return ThumbnailMakerScreenKt.ThumbnailLockedView$lambda$6(this.b, this.c, interfaceC1411ih, iIntValue);
        }
    }
}
