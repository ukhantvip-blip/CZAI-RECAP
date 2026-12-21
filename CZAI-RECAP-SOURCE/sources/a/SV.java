package a;

import com.recapai.app.data.support.SupportRequestStatus;
import com.recapai.app.ui.screens.RenderScreenKt;
import com.recapai.app.ui.screens.SettingsScreenKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SV implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1110a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ SV(SupportRequestStatus supportRequestStatus, InterfaceC0695Yt interfaceC0695Yt, long j, int i, int i2) {
        this.e = supportRequestStatus;
        this.f = interfaceC0695Yt;
        this.b = j;
        this.c = i;
        this.d = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1110a) {
            case 0:
                return RenderScreenKt.Phase1BumpNumber_5fiNW4Q$lambda$176((String) this.e, this.b, (GH) this.f, this.c, this.d, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            default:
                return SettingsScreenKt.LastSupportRow$lambda$61((SupportRequestStatus) this.e, (InterfaceC0695Yt) this.f, this.b, this.c, this.d, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
        }
    }

    public /* synthetic */ SV(String str, long j, GH gh, int i, int i2) {
        this.e = str;
        this.b = j;
        this.f = gh;
        this.c = i;
        this.d = i2;
    }
}
