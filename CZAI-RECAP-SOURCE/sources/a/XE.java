package a;

import com.recapai.app.data.license.LockReason;
import com.recapai.app.data.support.SupportRequestReview;
import com.recapai.app.ui.screens.LockedScreenKt;
import com.recapai.app.ui.screens.support.SupportPlan;
import com.recapai.app.ui.screens.support.SupportThankYouScreenKt;
import com.recapai.app.ui.screens.support.SupportWallet;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class XE implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1381a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ InterfaceC0695Yt c;
    public final /* synthetic */ InterfaceC0695Yt d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ XE(LockReason lockReason, String str, InterfaceC0695Yt interfaceC0695Yt, InterfaceC0721Zt interfaceC0721Zt, String str2, String str3, InterfaceC0695Yt interfaceC0695Yt2, int i, int i2) {
        this.g = lockReason;
        this.b = str;
        this.c = interfaceC0695Yt;
        this.k = interfaceC0721Zt;
        this.h = str2;
        this.j = str3;
        this.d = interfaceC0695Yt2;
        this.e = i;
        this.f = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1381a) {
            case 0:
                return LockedScreenKt.LockedScreen$lambda$8((LockReason) this.g, this.b, this.c, (InterfaceC0721Zt) this.k, (String) this.h, (String) this.j, this.d, this.e, this.f, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            default:
                return SupportThankYouScreenKt.SupportThankYouScreen$lambda$7((SupportPlan) this.g, (SupportWallet) this.h, this.b, this.c, (GH) this.j, (SupportRequestReview) this.k, this.d, this.e, this.f, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
        }
    }

    public /* synthetic */ XE(SupportPlan supportPlan, SupportWallet supportWallet, String str, InterfaceC0695Yt interfaceC0695Yt, GH gh, SupportRequestReview supportRequestReview, InterfaceC0695Yt interfaceC0695Yt2, int i, int i2) {
        this.g = supportPlan;
        this.h = supportWallet;
        this.b = str;
        this.c = interfaceC0695Yt;
        this.j = gh;
        this.k = supportRequestReview;
        this.d = interfaceC0695Yt2;
        this.e = i;
        this.f = i2;
    }
}
