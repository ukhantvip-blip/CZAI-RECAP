package a;

import com.recapai.app.ui.components.PremiumPopupKt;
import com.recapai.app.ui.screens.TranslationScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class JR implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f610a;
    public final /* synthetic */ ZI b;
    public final /* synthetic */ ZI c;

    public /* synthetic */ JR(ZI zi, ZI zi2, int i) {
        this.f610a = i;
        this.b = zi;
        this.c = zi2;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f610a) {
            case 0:
                return PremiumPopupKt.PremiumPopup$lambda$8$lambda$7(this.b, this.c);
            default:
                return TranslationScreenKt.TranslationScreen$lambda$131$lambda$130(this.b, this.c);
        }
    }
}
