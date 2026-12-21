package a;

import com.recapai.app.ui.screens.SettingsScreenKt;
import com.recapai.app.ui.screens.TranslationScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class T00 implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1141a;
    public final /* synthetic */ InterfaceC0721Zt b;
    public final /* synthetic */ ZI c;

    public /* synthetic */ T00(InterfaceC0721Zt interfaceC0721Zt, ZI zi, int i) {
        this.f1141a = i;
        this.b = interfaceC0721Zt;
        this.c = zi;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f1141a) {
            case 0:
                return SettingsScreenKt.VoxcpmUrlRow$lambda$281$lambda$280(this.b, this.c);
            case 1:
                return SettingsScreenKt.RenderServerUrlRow$lambda$308$lambda$307(this.b, this.c);
            default:
                return TranslationScreenKt.SplitStyleConfirmCard$lambda$275$lambda$274$lambda$273(this.b, this.c);
        }
    }
}
