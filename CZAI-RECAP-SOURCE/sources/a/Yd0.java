package a;

import com.recapai.app.ui.components.VoicePickerComponentsKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Yd0 implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1456a;
    public final /* synthetic */ float b;
    public final /* synthetic */ InterfaceC0721Zt c;
    public final /* synthetic */ GH d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    public /* synthetic */ Yd0(float f, InterfaceC0721Zt interfaceC0721Zt, GH gh, int i, int i2, int i3) {
        this.f1456a = i3;
        this.b = f;
        this.c = interfaceC0721Zt;
        this.d = gh;
        this.e = i;
        this.f = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1456a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return VoicePickerComponentsKt.PitchSliderBar$lambda$81(this.b, this.c, this.d, this.e, this.f, (InterfaceC1411ih) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return VoicePickerComponentsKt.SpeedSliderBar$lambda$76(this.b, this.c, this.d, this.e, this.f, (InterfaceC1411ih) obj, iIntValue2);
        }
    }
}
