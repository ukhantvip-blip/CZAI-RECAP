package a;

import com.recapai.app.ui.screens.SettingsScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class V00 implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1256a;
    public final /* synthetic */ String b;
    public final /* synthetic */ InterfaceC0721Zt c;
    public final /* synthetic */ InterfaceC0695Yt d;
    public final /* synthetic */ InterfaceC0695Yt e;
    public final /* synthetic */ InterfaceC1035du f;
    public final /* synthetic */ int g;

    public /* synthetic */ V00(String str, InterfaceC0721Zt interfaceC0721Zt, InterfaceC0695Yt interfaceC0695Yt, InterfaceC0695Yt interfaceC0695Yt2, InterfaceC1035du interfaceC1035du, int i, int i2) {
        this.f1256a = i2;
        this.b = str;
        this.c = interfaceC0721Zt;
        this.d = interfaceC0695Yt;
        this.e = interfaceC0695Yt2;
        this.f = interfaceC1035du;
        this.g = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1256a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return SettingsScreenKt.VoxcpmUrlDialog$lambda$295(this.b, this.c, this.d, this.e, this.f, this.g, (InterfaceC1411ih) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return SettingsScreenKt.RenderServerUrlDialog$lambda$322(this.b, this.c, this.d, this.e, this.f, this.g, (InterfaceC1411ih) obj, iIntValue2);
        }
    }
}
