package a;

import com.recapai.app.ui.screens.TranscriptionScreenKt;
import com.recapai.app.ui.screens.TranscriptionViewModel;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class M90 implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f754a;
    public final /* synthetic */ TranscriptionViewModel b;

    public /* synthetic */ M90(TranscriptionViewModel transcriptionViewModel, int i) {
        this.f754a = i;
        this.b = transcriptionViewModel;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f754a) {
            case 0:
                return TranscriptionScreenKt.TranscriptionScreen$lambda$25$lambda$24(this.b);
            default:
                return TranscriptionViewModel.stepGate_delegate$lambda$0(this.b);
        }
    }
}
