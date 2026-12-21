package a;

import com.recapai.app.ui.screens.RenderScreenKt;
import com.recapai.app.ui.screens.SettingsScreenKt;
import com.recapai.app.ui.screens.TranslationScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Q00 implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f961a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ InterfaceC0695Yt d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ String f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;

    public /* synthetic */ Q00(String str, InterfaceC0695Yt interfaceC0695Yt, GH gh, boolean z, boolean z2, int i, int i2) {
        this.f = str;
        this.d = interfaceC0695Yt;
        this.e = gh;
        this.b = z;
        this.c = z2;
        this.g = i;
        this.h = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f961a) {
            case 0:
                return SettingsScreenKt.SettingsPillButton$lambda$264(this.f, this.b, this.d, (GH) this.e, this.c, this.g, this.h, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            case 1:
                return TranslationScreenKt.CopyPromptButton$lambda$192(this.b, this.c, this.d, (GH) this.e, this.f, this.g, this.h, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            case 2:
                return TranslationScreenKt.Step3GradientButton$lambda$200(this.f, this.d, (GH) this.e, this.b, this.c, this.g, this.h, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            default:
                return RenderScreenKt.Phase1RenderPrimaryButton$lambda$624(this.f, (C2672yw) this.e, this.d, this.b, this.c, this.g, this.h, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
        }
    }

    public /* synthetic */ Q00(String str, C2672yw c2672yw, InterfaceC0695Yt interfaceC0695Yt, boolean z, boolean z2, int i, int i2) {
        this.f = str;
        this.e = c2672yw;
        this.d = interfaceC0695Yt;
        this.b = z;
        this.c = z2;
        this.g = i;
        this.h = i2;
    }

    public /* synthetic */ Q00(String str, boolean z, InterfaceC0695Yt interfaceC0695Yt, GH gh, boolean z2, int i, int i2) {
        this.f = str;
        this.b = z;
        this.d = interfaceC0695Yt;
        this.e = gh;
        this.c = z2;
        this.g = i;
        this.h = i2;
    }

    public /* synthetic */ Q00(boolean z, boolean z2, InterfaceC0695Yt interfaceC0695Yt, GH gh, String str, int i, int i2) {
        this.b = z;
        this.c = z2;
        this.d = interfaceC0695Yt;
        this.e = gh;
        this.f = str;
        this.g = i;
        this.h = i2;
    }
}
