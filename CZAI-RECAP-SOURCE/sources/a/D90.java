package a;

import com.recapai.app.ui.components.TranscriptionStepperKt;
import com.recapai.app.ui.components.VoicePickerComponentsKt;
import com.recapai.app.ui.screens.TranscriptionProgressViewsKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class D90 implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f291a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ GH d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ D90(int i, Object obj, boolean z, GH gh, int i2, int i3, int i4) {
        this.f291a = i4;
        this.b = i;
        this.g = obj;
        this.c = z;
        this.d = gh;
        this.e = i2;
        this.f = i3;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f291a) {
            case 0:
                return TranscriptionProgressViewsKt.CompletedTranscriptionCard$lambda$9(this.b, (Long) this.g, this.c, this.d, this.e, this.f, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            case 1:
                return TranscriptionStepperKt.TranscriptionStepper$lambda$4(this.b, (String) this.g, this.c, this.d, this.e, this.f, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            default:
                return VoicePickerComponentsKt.WaveformPlaybackBar$lambda$72(this.c, (InterfaceC0695Yt) this.g, this.d, this.b, this.e, this.f, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
        }
    }

    public /* synthetic */ D90(boolean z, InterfaceC0695Yt interfaceC0695Yt, GH gh, int i, int i2, int i3) {
        this.f291a = 2;
        this.c = z;
        this.g = interfaceC0695Yt;
        this.d = gh;
        this.b = i;
        this.e = i2;
        this.f = i3;
    }
}
