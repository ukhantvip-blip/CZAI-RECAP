package a;

import com.recapai.app.ui.components.ProcessingIndicatorKt;
import com.recapai.app.ui.components.TranscriptionStepperKt;
import com.recapai.app.ui.screens.HistoryScreenKt;
import com.recapai.app.ui.screens.HomeScreenKt;
import com.recapai.app.ui.screens.MusicWaveformViewKt;
import com.recapai.app.ui.screens.NaraTabKt;
import com.recapai.app.ui.screens.combine.CombineAnimationsKt;
import com.recapai.app.ui.screens.combine.CombineClipsScreenKt;
import com.recapai.app.ui.screens.support.SupportDesignKt;

/* JADX INFO: renamed from: a.vf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2421vf implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2685a;
    public final /* synthetic */ GH b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ C2421vf(GH gh, int i, int i2, int i3) {
        this.f2685a = i3;
        this.b = gh;
        this.c = i;
        this.d = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f2685a;
        InterfaceC1411ih interfaceC1411ih = (InterfaceC1411ih) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                return CombineAnimationsKt.SheenOverlay$lambda$13(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            case 1:
                return CombineAnimationsKt.SheenOverlay$lambda$18(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            case 2:
                return CombineClipsScreenKt.JoinHero$lambda$48(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            case 3:
                return HistoryScreenKt.HistoryEmptyState$lambda$26(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            case 4:
                return HomeScreenKt.HomeLockBadge$lambda$134(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            case 5:
                return HomeScreenKt.AnnouncementsEmptyState$lambda$167(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            case 6:
                return MusicWaveformViewKt.MusicWaveSkeleton$lambda$18(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            case 7:
                return NaraTabKt.NaraDisabledCard$lambda$8(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            case 8:
                return NaraTabKt.NaraWarningCard$lambda$6(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            case 9:
                return NaraTabKt.NaraCreditLine$lambda$7(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            case 10:
                return ProcessingIndicatorKt.ShimmerLine$lambda$2(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            case 11:
                return SupportDesignKt.SupportGlowBackground$lambda$7(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            default:
                return TranscriptionStepperKt.TranscriptionSkeletonCards$lambda$24(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
        }
    }
}
