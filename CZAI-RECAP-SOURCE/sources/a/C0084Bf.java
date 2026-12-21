package a;

import com.recapai.app.ui.screens.combine.CombineClipsScreenKt;
import com.recapai.app.ui.screens.support.SupportDesignKt;
import com.recapai.app.ui.screens.support.SupportSendScreenKt;

/* JADX INFO: renamed from: a.Bf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0084Bf implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f204a;
    public final /* synthetic */ InterfaceC0695Yt b;
    public final /* synthetic */ GH c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    public /* synthetic */ C0084Bf(InterfaceC0695Yt interfaceC0695Yt, GH gh, int i, int i2, int i3) {
        this.f204a = i3;
        this.b = interfaceC0695Yt;
        this.c = gh;
        this.d = i;
        this.e = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f204a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return CombineClipsScreenKt.EmptyStage$lambda$38(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return SupportDesignKt.SupportTopBar$lambda$23(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue2);
            case 2:
                int iIntValue3 = ((Integer) obj2).intValue();
                return SupportSendScreenKt.SupportWalletsLoading$lambda$37(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue3);
            default:
                int iIntValue4 = ((Integer) obj2).intValue();
                return SupportSendScreenKt.SupportPlansLoading$lambda$40(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue4);
        }
    }
}
