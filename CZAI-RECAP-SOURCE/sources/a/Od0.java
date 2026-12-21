package a;

import com.recapai.app.ui.screens.VoiceOverScreenKt;
import com.recapai.app.ui.screens.VoiceoverViewModel;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Od0 implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f884a;
    public final /* synthetic */ VoiceoverViewModel b;

    public /* synthetic */ Od0(VoiceoverViewModel voiceoverViewModel, int i) {
        this.f884a = i;
        this.b = voiceoverViewModel;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f884a) {
            case 0:
                return VoiceOverScreenKt.VoiceOverScreen$lambda$108$lambda$107(this.b);
            case 1:
                return VoiceOverScreenKt.VoiceOverScreen$lambda$116$lambda$115(this.b);
            case 2:
                return VoiceOverScreenKt.VoiceOverScreen$lambda$130$lambda$129(this.b);
            case 3:
                return VoiceOverScreenKt.VoxcpmPanel$lambda$220$lambda$202$lambda$201$lambda$200(this.b);
            case 4:
                return VoiceOverScreenKt.VoxcpmPanel$lambda$220$lambda$209$lambda$208(this.b);
            default:
                return VoiceoverViewModel.stepGate_delegate$lambda$3(this.b);
        }
    }
}
