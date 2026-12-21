package a;

import com.recapai.app.ui.components.Part1ComponentsKt;
import com.recapai.app.ui.components.TranscriptionStepperKt;
import com.recapai.app.ui.screens.AutoProgressScreenKt;
import com.recapai.app.ui.screens.BetterModeToggleCardKt;
import com.recapai.app.ui.screens.HomeScreenKt;
import com.recapai.app.ui.screens.NotificationsScreenKt;
import com.recapai.app.ui.screens.RenderScreenKt;
import com.recapai.app.ui.screens.combine.CombineClipsScreenKt;
import com.recapai.app.ui.screens.keys.SuspendedLockedCardKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class M9 implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f753a;
    public final /* synthetic */ GH b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    public /* synthetic */ M9(int i, String str, GH gh, int i2) {
        this.f753a = 2;
        this.d = i;
        this.c = str;
        this.b = gh;
        this.e = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f753a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return AutoProgressScreenKt.AutoProgressListSectionHeader$lambda$18(this.c, this.b, this.d, this.e, (InterfaceC1411ih) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return BetterModeToggleCardKt.UprightCrownMark$lambda$14(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue2);
            case 2:
                int iIntValue3 = ((Integer) obj2).intValue();
                return CombineClipsScreenKt.StepTile$lambda$54(this.d, this.c, this.b, this.e, (InterfaceC1411ih) obj, iIntValue3);
            case 3:
                int iIntValue4 = ((Integer) obj2).intValue();
                return HomeScreenKt.AnnouncementImage$lambda$66(this.c, this.b, this.d, this.e, (InterfaceC1411ih) obj, iIntValue4);
            case 4:
                int iIntValue5 = ((Integer) obj2).intValue();
                return NotificationsScreenKt.NotificationAnnouncementImage$lambda$25(this.c, this.b, this.d, this.e, (InterfaceC1411ih) obj, iIntValue5);
            case 5:
                int iIntValue6 = ((Integer) obj2).intValue();
                return Part1ComponentsKt.Part1SectionLabel$lambda$2(this.c, this.b, this.d, this.e, (InterfaceC1411ih) obj, iIntValue6);
            case 6:
                int iIntValue7 = ((Integer) obj2).intValue();
                return RenderScreenKt.MusicChip$lambda$328(this.c, this.b, this.d, this.e, (InterfaceC1411ih) obj, iIntValue7);
            case 7:
                int iIntValue8 = ((Integer) obj2).intValue();
                return SuspendedLockedCardKt.SuspendedLockedCard$lambda$12(this.c, this.b, this.d, this.e, (InterfaceC1411ih) obj, iIntValue8);
            default:
                int iIntValue9 = ((Integer) obj2).intValue();
                return TranscriptionStepperKt.TranscriptionSummary$lambda$21(this.c, this.b, this.d, this.e, (InterfaceC1411ih) obj, iIntValue9);
        }
    }

    public /* synthetic */ M9(GH gh, String str, int i, int i2) {
        this.f753a = 1;
        this.b = gh;
        this.c = str;
        this.d = i;
        this.e = i2;
    }

    public /* synthetic */ M9(String str, GH gh, int i, int i2, int i3) {
        this.f753a = i3;
        this.c = str;
        this.b = gh;
        this.d = i;
        this.e = i2;
    }
}
