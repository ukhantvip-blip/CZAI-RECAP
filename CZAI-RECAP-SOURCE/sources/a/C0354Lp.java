package a;

import com.recapai.app.ui.components.Part1ComponentsKt;
import com.recapai.app.ui.components.StepRowKt;
import com.recapai.app.ui.components.TranscriptionStepperKt;
import com.recapai.app.ui.screens.EpisodeMakerPremiumKt;
import com.recapai.app.ui.screens.MusicWaveformViewKt;
import com.recapai.app.ui.screens.ProjectDetailScreenKt;

/* JADX INFO: renamed from: a.Lp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0354Lp implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f733a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;

    public /* synthetic */ C0354Lp(boolean z, int i, int i2) {
        this.f733a = i2;
        this.b = z;
        this.c = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f733a;
        InterfaceC1411ih interfaceC1411ih = (InterfaceC1411ih) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                return EpisodeMakerPremiumKt.EpDoneRing$lambda$55(this.b, this.c, interfaceC1411ih, iIntValue);
            case 1:
                return EpisodeMakerPremiumKt.EpisodeFramesStage$lambda$22(this.b, this.c, interfaceC1411ih, iIntValue);
            case 2:
                return MusicWaveformViewKt.MusicToggleSwitch$lambda$31(this.b, this.c, interfaceC1411ih, iIntValue);
            case 3:
                return Part1ComponentsKt.Part1GlowBackground$lambda$1(this.b, this.c, interfaceC1411ih, iIntValue);
            case 4:
                return ProjectDetailScreenKt.StepConnector$lambda$57(this.b, this.c, interfaceC1411ih, iIntValue);
            case 5:
                return StepRowKt.DoneBadge$lambda$17(this.b, this.c, interfaceC1411ih, iIntValue);
            default:
                return TranscriptionStepperKt.StepperIndeterminateBar$lambda$18(this.b, this.c, interfaceC1411ih, iIntValue);
        }
    }
}
