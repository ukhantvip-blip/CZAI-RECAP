package a;

import com.recapai.app.ui.screens.SettingsScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class S00 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1077a;
    public final /* synthetic */ InterfaceC0721Zt b;
    public final /* synthetic */ ZI c;

    public /* synthetic */ S00(InterfaceC0721Zt interfaceC0721Zt, ZI zi, int i) {
        this.f1077a = i;
        this.b = interfaceC0721Zt;
        this.c = zi;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f1077a) {
            case 0:
                return SettingsScreenKt.VoxcpmUrlRow$lambda$279$lambda$278(this.b, this.c, (String) obj);
            default:
                return SettingsScreenKt.RenderServerUrlRow$lambda$306$lambda$305(this.b, this.c, (String) obj);
        }
    }
}
