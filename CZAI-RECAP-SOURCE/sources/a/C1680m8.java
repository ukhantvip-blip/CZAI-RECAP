package a;

import com.recapai.app.ui.components.Part1ComponentsKt;
import com.recapai.app.ui.components.RecapTopBarKt;
import com.recapai.app.ui.navigation.RecapNavHostKt;
import com.recapai.app.ui.screens.AutoProgressScreenKt;
import com.recapai.app.ui.screens.BetterModeToggleCardKt;
import com.recapai.app.ui.screens.BilibiliScreenKt;
import com.recapai.app.ui.screens.EpisodeMakerPremiumKt;
import com.recapai.app.ui.screens.HistoryScreenKt;
import com.recapai.app.ui.screens.HomeScreenKt;
import com.recapai.app.ui.screens.NaraTabKt;
import com.recapai.app.ui.screens.RenderScreenKt;
import com.recapai.app.ui.screens.keys.ApiKeyRowKt;
import com.recapai.app.ui.screens.keys.SuspendedLockedCardKt;
import com.recapai.app.ui.screens.limits.DailyLimitDialogKt;
import com.recapai.app.ui.screens.limits.DailyUsageBadgeKt;
import com.recapai.app.ui.screens.limits.HistoryFullDialogKt;
import com.recapai.app.ui.screens.support.SupportChooseScreenKt;
import com.recapai.app.ui.screens.support.SupportFlowScreenKt;
import com.recapai.app.ui.screens.support.SupportHomeScreenKt;
import com.recapai.app.ui.screens.support.SupportProofScreenKt;
import com.recapai.app.ui.screens.support.SupportSendScreenKt;
import com.recapai.app.ui.screens.support.SupportThankYouScreenKt;

/* JADX INFO: renamed from: a.m8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1680m8 implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2162a;
    public final /* synthetic */ int b;

    public /* synthetic */ C1680m8(int i, int i2) {
        this.f2162a = i2;
        this.b = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f2162a;
        InterfaceC1411ih interfaceC1411ih = (InterfaceC1411ih) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                return ApiKeyRowKt.ApiKeyRowPreview$lambda$17(this.b, interfaceC1411ih, iIntValue);
            case 1:
                return ApiKeyRowKt.ApiKeyRowDarkPreview$lambda$19(this.b, interfaceC1411ih, iIntValue);
            case 2:
                return AutoProgressScreenKt.AutoProgressDonePreview$lambda$155(this.b, interfaceC1411ih, iIntValue);
            case 3:
                return AutoProgressScreenKt.AutoProgressStoppedPreview$lambda$144(this.b, interfaceC1411ih, iIntValue);
            case 4:
                return AutoProgressScreenKt.AutoProgressRunningPreview$lambda$133(this.b, interfaceC1411ih, iIntValue);
            case 5:
                return BetterModeToggleCardKt.BetterModeToggleCardOnPreview$lambda$35(this.b, interfaceC1411ih, iIntValue);
            case 6:
                return BetterModeToggleCardKt.BetterModeToggleCardLockedPreview$lambda$29(this.b, interfaceC1411ih, iIntValue);
            case 7:
                return BetterModeToggleCardKt.BetterModeToggleCardOffPreview$lambda$23(this.b, interfaceC1411ih, iIntValue);
            case 8:
                return BilibiliScreenKt.JobPausedChip$lambda$85(this.b, interfaceC1411ih, iIntValue);
            case 9:
                return DailyLimitDialogKt.DailyLimitDialogPreview$lambda$5(this.b, interfaceC1411ih, iIntValue);
            case 10:
                return DailyUsageBadgeKt.DailyUsageBadgePreview$lambda$2(this.b, interfaceC1411ih, iIntValue);
            case 11:
                return DailyUsageBadgeKt.DailyUsageBadgeFullPreview$lambda$3(this.b, interfaceC1411ih, iIntValue);
            case 12:
                return EpisodeMakerPremiumKt.EpStatDivider$lambda$48(this.b, interfaceC1411ih, iIntValue);
            case 13:
                return HistoryFullDialogKt.HistoryFullDialogPreview$lambda$5(this.b, interfaceC1411ih, iIntValue);
            case 14:
                return HistoryScreenKt.BetterModeBadge$lambda$27(this.b, interfaceC1411ih, iIntValue);
            case 15:
                return HomeScreenKt.AnimatedWaveformIcon$lambda$101(this.b, interfaceC1411ih, iIntValue);
            case 16:
                return NaraTabKt.NaraGeneratingChip$lambda$16(this.b, interfaceC1411ih, iIntValue);
            case 17:
                return Part1ComponentsKt.Part1Divider$lambda$25(this.b, interfaceC1411ih, iIntValue);
            case 18:
                return RecapNavHostKt.RestoredRouteLoading$lambda$73(this.b, interfaceC1411ih, iIntValue);
            case 19:
                return RecapTopBarKt.BrandTitle$lambda$4(this.b, interfaceC1411ih, iIntValue);
            case 20:
                return RenderScreenKt.Phase1ExtrasDivider$lambda$217(this.b, interfaceC1411ih, iIntValue);
            case 21:
                return SupportChooseScreenKt.SupportChooseScreenPreview$lambda$19(this.b, interfaceC1411ih, iIntValue);
            case 22:
                return SupportFlowScreenKt.SupportFlowScreenPreview$lambda$28(this.b, interfaceC1411ih, iIntValue);
            case 23:
                return SupportHomeScreenKt.SupportHomeScreenPreview$lambda$17(this.b, interfaceC1411ih, iIntValue);
            case 24:
                return SupportProofScreenKt.SupportProofScreenPreview$lambda$61(this.b, interfaceC1411ih, iIntValue);
            case 25:
                return SupportSendScreenKt.SupportSendScreenPreview$lambda$61(this.b, interfaceC1411ih, iIntValue);
            case 26:
                return SupportSendScreenKt.SupportSendQrPreview$lambda$76(this.b, interfaceC1411ih, iIntValue);
            case 27:
                return SupportThankYouScreenKt.PopCheckCircle$lambda$18(this.b, interfaceC1411ih, iIntValue);
            case 28:
                return SupportThankYouScreenKt.SupportThankYouScreenPreview$lambda$25(this.b, interfaceC1411ih, iIntValue);
            default:
                return SuspendedLockedCardKt.SuspendedLockedCardPreview$lambda$14(this.b, interfaceC1411ih, iIntValue);
        }
    }
}
