package a;

import com.recapai.app.ui.screens.RenderScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TV implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1173a;
    public final /* synthetic */ InterfaceC0959cv b;
    public final /* synthetic */ InterfaceC0695Yt c;

    public /* synthetic */ TV(InterfaceC0959cv interfaceC0959cv, InterfaceC0695Yt interfaceC0695Yt, int i) {
        this.f1173a = i;
        this.b = interfaceC0959cv;
        this.c = interfaceC0695Yt;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f1173a) {
            case 0:
                return RenderScreenKt.Phase1CtaBar_x3qM97A$lambda$362$lambda$361(this.b, this.c);
            default:
                return RenderScreenKt.RatioChip$lambda$229$lambda$228(this.b, this.c);
        }
    }
}
