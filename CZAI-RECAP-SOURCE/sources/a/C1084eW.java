package a;

import com.recapai.app.data.SubtitleFontEntry;
import com.recapai.app.ui.screens.RenderScreenKt;
import com.recapai.app.ui.screens.RenderViewModel;

/* JADX INFO: renamed from: a.eW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1084eW implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1769a;
    public final /* synthetic */ RenderViewModel b;

    public /* synthetic */ C1084eW(RenderViewModel renderViewModel, int i) {
        this.f1769a = i;
        this.b = renderViewModel;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f1769a) {
            case 0:
                return RenderScreenKt.RenderScreen$lambda$140$lambda$139(this.b, (SubtitleFontEntry) obj);
            case 1:
                return RenderScreenKt.RenderScreen$lambda$147$lambda$146(this.b, (InterfaceC0721Zt) obj);
            default:
                return RenderViewModel.renderDurationGuard_delegate$lambda$2$lambda$0(this.b, (String) obj);
        }
    }
}
