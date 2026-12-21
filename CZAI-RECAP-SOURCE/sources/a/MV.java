package a;

import com.recapai.app.ui.components.VoicePickerComponentsKt;
import com.recapai.app.ui.screens.RenderScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MV implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f767a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ InterfaceC0695Yt d;
    public final /* synthetic */ GH e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;

    public /* synthetic */ MV(String str, boolean z, InterfaceC0695Yt interfaceC0695Yt, GH gh, int i, int i2, int i3) {
        this.f767a = i3;
        this.b = str;
        this.c = z;
        this.d = interfaceC0695Yt;
        this.e = gh;
        this.f = i;
        this.g = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f767a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return RenderScreenKt.MusicToggleCell$lambda$326(this.b, this.c, this.d, this.e, this.f, this.g, (InterfaceC1411ih) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return VoicePickerComponentsKt.PopoverGradientButton$lambda$49(this.b, this.c, this.d, this.e, this.f, this.g, (InterfaceC1411ih) obj, iIntValue2);
        }
    }
}
