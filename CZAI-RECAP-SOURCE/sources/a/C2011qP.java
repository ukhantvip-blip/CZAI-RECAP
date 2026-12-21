package a;

import com.recapai.app.ui.components.Part1ComponentsKt;
import com.recapai.app.ui.screens.StorageScreenKt;

/* JADX INFO: renamed from: a.qP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2011qP implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2392a = 1;
    public final /* synthetic */ GH b;
    public final /* synthetic */ InterfaceC0695Yt c;
    public final /* synthetic */ InterfaceC1035du d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    public /* synthetic */ C2011qP(InterfaceC0695Yt interfaceC0695Yt, GH gh, InterfaceC1035du interfaceC1035du, int i, int i2) {
        this.c = interfaceC0695Yt;
        this.b = gh;
        this.d = interfaceC1035du;
        this.e = i;
        this.f = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2392a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return Part1ComponentsKt.Part1UploadCard$lambda$29(this.c, this.b, this.d, this.e, this.f, (InterfaceC1411ih) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return StorageScreenKt.Rc33Card$lambda$3(this.b, this.c, this.d, this.e, this.f, (InterfaceC1411ih) obj, iIntValue2);
        }
    }

    public /* synthetic */ C2011qP(GH gh, InterfaceC0695Yt interfaceC0695Yt, InterfaceC1035du interfaceC1035du, int i, int i2) {
        this.b = gh;
        this.c = interfaceC0695Yt;
        this.d = interfaceC1035du;
        this.e = i;
        this.f = i2;
    }
}
