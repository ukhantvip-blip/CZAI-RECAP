package a;

import com.recapai.app.ui.screens.TranslationScreenKt;
import com.recapai.app.ui.screens.support.SupportSendScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Y50 implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1425a;
    public final /* synthetic */ InterfaceC0721Zt b;
    public final /* synthetic */ int c;

    public /* synthetic */ Y50(int i, int i2, InterfaceC0721Zt interfaceC0721Zt) {
        this.f1425a = i2;
        this.b = interfaceC0721Zt;
        this.c = i;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f1425a) {
            case 0:
                return SupportSendScreenKt.SupportSendScreen$lambda$17$lambda$10$lambda$9$lambda$4$lambda$3(this.b, this.c);
            case 1:
                return SupportSendScreenKt.SupportSendScreen$lambda$17$lambda$10$lambda$9$lambda$6$lambda$5(this.b, this.c);
            case 2:
                return SupportSendScreenKt.SupportSendScreen$lambda$17$lambda$10$lambda$9$lambda$8$lambda$7(this.b, this.c);
            default:
                return TranslationScreenKt.CompactStyleToggle$lambda$175$lambda$174$lambda$173$lambda$171$lambda$170(this.b, this.c);
        }
    }
}
