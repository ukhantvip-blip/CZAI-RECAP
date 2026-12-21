package a;

import com.recapai.app.data.TranslationRepository;
import com.recapai.app.ui.screens.SettingsScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class U00 implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1199a;
    public final /* synthetic */ String b;

    public /* synthetic */ U00(String str, int i) {
        this.f1199a = i;
        this.b = str;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f1199a) {
            case 0:
                return SettingsScreenKt.VoxcpmUrlDialog$lambda$286$lambda$285(this.b);
            case 1:
                return SettingsScreenKt.RenderServerUrlDialog$lambda$313$lambda$312(this.b);
            case 2:
                return TranslationRepository.translateSegments$lambda$88$fixedClientFor$lambda$80(this.b);
            case 3:
                return TranslationRepository.translateSegments$lambda$88$fixedClientFor$lambda$82(this.b);
            case 4:
                return TranslationRepository.buildRunner$lambda$47$lambda$41(this.b);
            default:
                return TranslationRepository.buildRunner$lambda$47$lambda$43(this.b);
        }
    }
}
