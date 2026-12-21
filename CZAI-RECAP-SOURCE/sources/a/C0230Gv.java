package a;

import com.recapai.app.ui.screens.HomeScreenKt;
import com.recapai.app.ui.screens.LookPanelKt;
import com.recapai.app.ui.screens.RenderScreenKt;
import com.recapai.app.ui.screens.ThumbnailMakerScreenKt;

/* JADX INFO: renamed from: a.Gv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0230Gv implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f483a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ InterfaceC0695Yt d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    public /* synthetic */ C0230Gv(InterfaceC0695Yt interfaceC0695Yt, boolean z, String str, int i, int i2) {
        this.f483a = 0;
        this.d = interfaceC0695Yt;
        this.c = z;
        this.b = str;
        this.e = i;
        this.f = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f483a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return HomeScreenKt.SupportDaysChip$lambda$41(this.d, this.c, this.b, this.e, this.f, (InterfaceC1411ih) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return LookPanelKt.LookStepButton$lambda$58(this.b, this.c, this.d, this.e, this.f, (InterfaceC1411ih) obj, iIntValue2);
            case 2:
                int iIntValue3 = ((Integer) obj2).intValue();
                return RenderScreenKt.Phase1StepButton$lambda$191(this.b, this.d, this.c, this.e, this.f, (InterfaceC1411ih) obj, iIntValue3);
            default:
                int iIntValue4 = ((Integer) obj2).intValue();
                return ThumbnailMakerScreenKt.ThumbnailOutlineButton$lambda$83(this.b, this.d, this.c, this.e, this.f, (InterfaceC1411ih) obj, iIntValue4);
        }
    }

    public /* synthetic */ C0230Gv(String str, InterfaceC0695Yt interfaceC0695Yt, boolean z, int i, int i2, int i3) {
        this.f483a = i3;
        this.b = str;
        this.d = interfaceC0695Yt;
        this.c = z;
        this.e = i;
        this.f = i2;
    }

    public /* synthetic */ C0230Gv(String str, boolean z, InterfaceC0695Yt interfaceC0695Yt, int i, int i2) {
        this.f483a = 1;
        this.b = str;
        this.c = z;
        this.d = interfaceC0695Yt;
        this.e = i;
        this.f = i2;
    }
}
