package a;

import com.recapai.app.ui.components.LaunchRiseOverlayKt;
import com.recapai.app.ui.screens.OverlayPreviewKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QA implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f977a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ QA(float f, float f2, float f3, int i) {
        this.f977a = i;
        this.b = f;
        this.c = f2;
        this.d = f3;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f977a) {
            case 0:
                return LaunchRiseOverlayKt.LaunchRiseOverlay$lambda$28$lambda$27$lambda$11$lambda$10(this.b, this.c, this.d, (InterfaceC0333Ku) obj);
            case 1:
                return OverlayPreviewKt.OverlayPreviewLayer$lambda$42$lambda$9$lambda$8(this.b, this.c, this.d, (InterfaceC1028dm) obj);
            default:
                return OverlayPreviewKt.OverlayPreviewLayer$lambda$42$lambda$25$lambda$24(this.b, this.c, this.d, (InterfaceC1028dm) obj);
        }
    }
}
