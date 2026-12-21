package a;

import com.recapai.app.ui.components.LaunchRiseOverlayKt;
import com.recapai.app.ui.components.StepRowKt;
import com.recapai.app.ui.components.TranscriptionStepperKt;
import com.recapai.app.ui.screens.EpisodeMakerPremiumKt;
import com.recapai.app.ui.screens.RenderScreenKt;
import com.recapai.app.ui.screens.combine.CombineClipsScreenKt;

/* JADX INFO: renamed from: a.Af, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0058Af implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f151a;
    public final /* synthetic */ C1212g7 b;

    public /* synthetic */ C0058Af(C1212g7 c1212g7, int i) {
        this.f151a = i;
        this.b = c1212g7;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f151a) {
            case 0:
                return CombineClipsScreenKt.DoneStage$lambda$128$lambda$113$lambda$112(this.b, (InterfaceC0333Ku) obj);
            case 1:
                return EpisodeMakerPremiumKt.EpPartCard$lambda$63$lambda$62(this.b, (InterfaceC0333Ku) obj);
            case 2:
                return EpisodeMakerPremiumKt.EpFeatureCard$lambda$18$lambda$17(this.b, (InterfaceC0333Ku) obj);
            case 3:
                return LaunchRiseOverlayKt.LaunchRiseOverlay$lambda$28$lambda$9$lambda$8(this.b, (InterfaceC0333Ku) obj);
            case 4:
                return RenderScreenKt.Phase1RenderDot$lambda$615$lambda$614$lambda$612$lambda$611(this.b, (InterfaceC0333Ku) obj);
            case 5:
                return RenderScreenKt.RatioChip$lambda$227$lambda$226(this.b, (InterfaceC0333Ku) obj);
            case 6:
                return StepRowKt.StepRow_kWc7xho$lambda$8$lambda$7(this.b, (InterfaceC0333Ku) obj);
            default:
                return TranscriptionStepperKt.TranscriptionSegmentCard$lambda$30$lambda$29(this.b, (InterfaceC0333Ku) obj);
        }
    }
}
