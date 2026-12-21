package a;

import com.recapai.app.ui.screens.RenderScreenKt;
import com.recapai.app.ui.screens.TranslationScreenKt;
import com.recapai.app.ui.screens.support.SupportChooseScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PV implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f932a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ InterfaceC2608y40 c;

    public /* synthetic */ PV(boolean z, InterfaceC2608y40 interfaceC2608y40, int i) {
        this.f932a = i;
        this.b = z;
        this.c = interfaceC2608y40;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f932a) {
            case 0:
                return RenderScreenKt.Phase1RenderPrimaryButton$lambda$623$lambda$622(this.b, this.c, (InterfaceC0333Ku) obj);
            case 1:
                return SupportChooseScreenKt.SupportPlanCard$lambda$5$lambda$4(this.b, this.c, (InterfaceC0333Ku) obj);
            default:
                return TranslationScreenKt.CopyPromptButton$lambda$187$lambda$186(this.b, this.c, (InterfaceC0333Ku) obj);
        }
    }
}
