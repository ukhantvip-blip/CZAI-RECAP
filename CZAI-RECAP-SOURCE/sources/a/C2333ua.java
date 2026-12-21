package a;

import com.recapai.app.ui.screens.BetterModeToggleCardKt;
import com.recapai.app.ui.screens.EpisodeMakerScreenKt;
import com.recapai.app.ui.screens.NotificationsScreenKt;
import com.recapai.app.ui.screens.OverlayPanelKt;
import com.recapai.app.ui.screens.RenderScreenKt;
import com.recapai.app.ui.screens.TranscriptionScreenKt;
import com.recapai.app.ui.screens.VideoImportScreenKt;
import com.recapai.app.ui.screens.support.SupportProofScreenKt;

/* JADX INFO: renamed from: a.ua, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2333ua implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2618a;
    public final /* synthetic */ InterfaceC0695Yt b;

    public /* synthetic */ C2333ua(InterfaceC0695Yt interfaceC0695Yt, int i) {
        this.f2618a = i;
        this.b = interfaceC0695Yt;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f2618a) {
            case 0:
                return BetterModeToggleCardKt.BetterModeToggleCard$lambda$4$lambda$3$lambda$2$lambda$1(this.b);
            case 1:
                return EpisodeMakerScreenKt.CutterRenderProgress$lambda$68$lambda$67$lambda$64$lambda$63(this.b);
            case 2:
                return NotificationsScreenKt.SupportNoticeCard$lambda$16$lambda$15(this.b);
            case 3:
                return OverlayPanelKt.FontDialogRow$lambda$90$lambda$89(this.b);
            case 4:
                return RenderScreenKt.PreviewCard_EQppvBE$lambda$467$lambda$466$lambda$460(this.b);
            case 5:
                return RenderScreenKt.MusicToggleCell$lambda$324$lambda$323(this.b);
            case 6:
                return SupportProofScreenKt.SupportProofScreen$lambda$32$lambda$31$lambda$24$lambda$23$lambda$21$lambda$20(this.b);
            case 7:
                return TranscriptionScreenKt.Step2GradientButton$lambda$28$lambda$27(this.b);
            default:
                return VideoImportScreenKt.VideoImportContent$lambda$36$lambda$35$lambda$34$lambda$33(this.b);
        }
    }
}
