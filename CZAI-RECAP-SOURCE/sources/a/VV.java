package a;

import com.recapai.app.ui.screens.RenderScreenKt;
import com.recapai.app.ui.screens.StorageScreenKt;
import com.recapai.app.ui.screens.TranslationScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VV implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1285a;
    public final /* synthetic */ InterfaceC0695Yt b;
    public final /* synthetic */ ZI c;

    public /* synthetic */ VV(InterfaceC0695Yt interfaceC0695Yt, ZI zi, int i) {
        this.f1285a = i;
        this.b = interfaceC0695Yt;
        this.c = zi;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f1285a) {
            case 0:
                return RenderScreenKt.ReadyScreen$lambda$563$lambda$562$lambda$549$lambda$548$lambda$547(this.b, this.c);
            case 1:
                return StorageScreenKt.StorageSettingsScreen$lambda$108$lambda$105$lambda$74$lambda$73(this.b, this.c);
            default:
                return TranslationScreenKt.TranslationScreen$lambda$143$lambda$142(this.b, this.c);
        }
    }
}
