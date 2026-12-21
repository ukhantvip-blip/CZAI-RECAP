package a;

import com.recapai.app.ui.screens.AutoProgressScreenKt;
import com.recapai.app.ui.screens.limits.DailyLimitDialogKt;
import com.recapai.app.ui.screens.support.SupportSendScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class J9 implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f598a;
    public final /* synthetic */ InterfaceC0695Yt b;
    public final /* synthetic */ InterfaceC0695Yt c;
    public final /* synthetic */ GH d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    public /* synthetic */ J9(InterfaceC0695Yt interfaceC0695Yt, InterfaceC0695Yt interfaceC0695Yt2, GH gh, int i, int i2, int i3) {
        this.f598a = i3;
        this.b = interfaceC0695Yt;
        this.c = interfaceC0695Yt2;
        this.d = gh;
        this.e = i;
        this.f = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f598a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return AutoProgressScreenKt.AutoProgressEmptyState$lambda$119(this.b, this.c, this.d, this.e, this.f, (InterfaceC1411ih) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return DailyLimitDialogKt.DailyLimitDialog$lambda$0(this.b, this.c, this.d, this.e, this.f, (InterfaceC1411ih) obj, iIntValue2);
            case 2:
                int iIntValue3 = ((Integer) obj2).intValue();
                return SupportSendScreenKt.SupportWalletsError$lambda$43(this.b, this.c, this.d, this.e, this.f, (InterfaceC1411ih) obj, iIntValue3);
            default:
                int iIntValue4 = ((Integer) obj2).intValue();
                return SupportSendScreenKt.SupportPlansError$lambda$46(this.b, this.c, this.d, this.e, this.f, (InterfaceC1411ih) obj, iIntValue4);
        }
    }
}
