package a;

import com.recapai.app.ui.screens.AutoProgressScreenKt;
import com.recapai.app.ui.screens.limits.LimitsCommonKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A9 implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f122a;
    public final /* synthetic */ String b;
    public final /* synthetic */ InterfaceC0695Yt c;
    public final /* synthetic */ GH d;
    public final /* synthetic */ C2672yw e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;

    public /* synthetic */ A9(String str, InterfaceC0695Yt interfaceC0695Yt, GH gh, C2672yw c2672yw, int i, int i2, int i3) {
        this.f122a = i3;
        this.b = str;
        this.c = interfaceC0695Yt;
        this.d = gh;
        this.e = c2672yw;
        this.f = i;
        this.g = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f122a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return AutoProgressScreenKt.AutoProgressListCircleAction$lambda$28(this.b, this.c, this.d, this.e, this.f, this.g, (InterfaceC1411ih) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return AutoProgressScreenKt.GradientButton$lambda$122(this.b, this.c, this.d, this.e, this.f, this.g, (InterfaceC1411ih) obj, iIntValue2);
            default:
                int iIntValue3 = ((Integer) obj2).intValue();
                return LimitsCommonKt.LimitsGradientButton$lambda$0(this.b, this.c, this.d, this.e, this.f, this.g, (InterfaceC1411ih) obj, iIntValue3);
        }
    }
}
