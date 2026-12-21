package a;

import com.recapai.app.ui.screens.LockedScreenKt;
import com.recapai.app.ui.screens.SettingsScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VE implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1272a;
    public final /* synthetic */ InterfaceC0721Zt b;
    public final /* synthetic */ String c;

    public /* synthetic */ VE(InterfaceC0721Zt interfaceC0721Zt, String str, int i) {
        this.f1272a = i;
        this.b = interfaceC0721Zt;
        this.c = str;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f1272a) {
            case 0:
                return LockedScreenKt.LockedScreen$lambda$7$lambda$6$lambda$1$lambda$0(this.b, this.c);
            default:
                return SettingsScreenKt.HydrogenThinkingSwitch$lambda$58$lambda$55$lambda$54(this.b, this.c);
        }
    }
}
