package a;

import com.recapai.app.ui.screens.OverlayPreviewKt;
import com.recapai.app.ui.screens.RenderScreenKt;
import com.recapai.app.ui.screens.combine.CombineAnimationsKt;
import com.recapai.app.ui.screens.combine.CombineClipsScreenKt;

/* JADX INFO: renamed from: a.yf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2655yf implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2850a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;

    public /* synthetic */ C2655yf(int i, float f, float f2) {
        this.f2850a = i;
        this.b = f;
        this.c = f2;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f2850a) {
            case 0:
                return CombineAnimationsKt.DoneBurst_kHDZbjc$lambda$32$lambda$28$lambda$27(this.b, this.c, (InterfaceC0333Ku) obj);
            case 1:
                return CombineClipsScreenKt.JoinHero$lambda$47$lambda$42$lambda$41(this.b, this.c, (InterfaceC0333Ku) obj);
            case 2:
                return CombineClipsScreenKt.JoinHero$lambda$47$lambda$44$lambda$43(this.b, this.c, (InterfaceC0333Ku) obj);
            case 3:
                return OverlayPreviewKt.OverlayPreviewLayer$lambda$42$lambda$41$lambda$29$lambda$28(this.b, this.c, (InterfaceC1028dm) obj);
            case 4:
                return RenderScreenKt.BlurBoxPreview$lambda$501$lambda$500(this.b, this.c, (InterfaceC1028dm) obj);
            default:
                return RenderScreenKt.MovingWatermarkText$lambda$493$lambda$487$lambda$486(this.b, this.c, (InterfaceC1028dm) obj);
        }
    }
}
