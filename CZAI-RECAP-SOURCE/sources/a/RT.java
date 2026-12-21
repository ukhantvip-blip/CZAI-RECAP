package a;

import com.recapai.app.ui.components.RecapButtonKt;
import com.recapai.app.ui.screens.TranscriptionScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RT implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1048a;
    public final /* synthetic */ String b;
    public final /* synthetic */ InterfaceC0695Yt c;
    public final /* synthetic */ GH d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ InterfaceC1035du f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;

    public /* synthetic */ RT(String str, InterfaceC0695Yt interfaceC0695Yt, GH gh, boolean z, InterfaceC1035du interfaceC1035du, int i, int i2, int i3) {
        this.f1048a = i3;
        this.b = str;
        this.c = interfaceC0695Yt;
        this.d = gh;
        this.e = z;
        this.f = interfaceC1035du;
        this.g = i;
        this.h = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1048a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return RecapButtonKt.RecapButton$lambda$0(this.b, this.c, this.d, this.e, this.f, this.g, this.h, (InterfaceC1411ih) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return TranscriptionScreenKt.Step2GradientButton$lambda$31(this.b, this.c, this.d, this.e, this.f, this.g, this.h, (InterfaceC1411ih) obj, iIntValue2);
        }
    }
}
