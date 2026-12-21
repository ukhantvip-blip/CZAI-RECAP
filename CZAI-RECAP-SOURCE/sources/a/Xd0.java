package a;

import com.recapai.app.ui.components.VoicePickerComponentsKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Xd0 implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1400a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ InterfaceC0721Zt c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ GH e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;

    public /* synthetic */ Xd0(boolean z, InterfaceC0721Zt interfaceC0721Zt, boolean z2, GH gh, int i, int i2, int i3) {
        this.f1400a = i3;
        this.b = z;
        this.c = interfaceC0721Zt;
        this.d = z2;
        this.e = gh;
        this.f = i;
        this.g = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1400a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return VoicePickerComponentsKt.KeepOriginalVideoToggle$lambda$95(this.b, this.c, this.d, this.e, this.f, this.g, (InterfaceC1411ih) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return VoicePickerComponentsKt.ShortPausesToggle$lambda$88(this.b, this.c, this.d, this.e, this.f, this.g, (InterfaceC1411ih) obj, iIntValue2);
        }
    }
}
