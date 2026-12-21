package a;

import com.recapai.app.ui.screens.RenderScreenKt;
import com.recapai.app.ui.screens.RenderViewModel;

/* JADX INFO: renamed from: a.xV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2562xV implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2788a;
    public final /* synthetic */ RenderViewModel b;

    public /* synthetic */ C2562xV(RenderViewModel renderViewModel, int i) {
        this.f2788a = i;
        this.b = renderViewModel;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f2788a) {
            case 0:
                return RenderScreenKt.RenderScreen$lambda$138$lambda$134$lambda$133(this.b);
            case 1:
                return RenderScreenKt.RenderScreen$lambda$153$lambda$152(this.b);
            case 2:
                return RenderViewModel.renderDurationGuard_delegate$lambda$2$lambda$1(this.b);
            case 3:
                return RenderViewModel.renderDurationGuard_delegate$lambda$2(this.b);
            default:
                return RenderViewModel.stepGate_delegate$lambda$3(this.b);
        }
    }
}
