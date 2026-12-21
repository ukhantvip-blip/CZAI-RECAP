package a;

import com.recapai.app.ui.screens.ActivationScreenKt;
import com.recapai.app.ui.screens.BilibiliScreenKt;
import com.recapai.app.ui.screens.LookPanelKt;
import com.recapai.app.ui.screens.OverlayPanelKt;
import com.recapai.app.ui.screens.RenderScreenKt;
import com.recapai.app.ui.screens.StorageScreenKt;
import com.recapai.app.ui.screens.TranslationScreenKt;

/* JADX INFO: renamed from: a.m1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1666m1 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2151a;
    public final /* synthetic */ ZI b;

    public /* synthetic */ C1666m1(int i, ZI zi) {
        this.f2151a = i;
        this.b = zi;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f2151a) {
            case 0:
                return ActivationScreenKt.ActivationScreen$lambda$11$lambda$10$lambda$7$lambda$6(this.b, (String) obj);
            case 1:
                return BilibiliScreenKt.BilibiliScreen$lambda$15$lambda$14(this.b, ((Boolean) obj).booleanValue());
            case 2:
                return BilibiliScreenKt.CompactField_Yjv_luQ$lambda$47$lambda$46(this.b, (InterfaceC0538Ss) obj);
            case 3:
                return LookPanelKt.LookPanel$lambda$22$lambda$18$lambda$15$lambda$14(this.b, ((Integer) obj).intValue());
            case 4:
                return OverlayPanelKt.OverlayPanel$lambda$31$lambda$30(this.b, ((Integer) obj).intValue());
            case 5:
                return OverlayPanelKt.OverlayPanel$lambda$57$lambda$53$lambda$52$lambda$51(this.b, (String) obj);
            case 6:
                return RenderScreenKt.MovingWatermarkText$lambda$493$lambda$491$lambda$490(this.b, (C1351hy) obj);
            case 7:
                return StorageScreenKt.StorageSettingsScreen$lambda$108$lambda$105$lambda$104$lambda$103$lambda$102(this.b, (String) obj);
            default:
                return TranslationScreenKt.SplitStyleConfirmCard$lambda$275$lambda$262$lambda$261(this.b, ((Integer) obj).intValue());
        }
    }
}
