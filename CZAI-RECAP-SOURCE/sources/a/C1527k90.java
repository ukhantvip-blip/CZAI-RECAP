package a;

import com.recapai.app.ui.screens.ThumbnailMakerScreenKt;
import com.recapai.app.ui.screens.UpdateRequiredScreenKt;

/* JADX INFO: renamed from: a.k90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1527k90 implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2057a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ InterfaceC0695Yt d;
    public final /* synthetic */ int e;

    public /* synthetic */ C1527k90(String str, String str2, InterfaceC0695Yt interfaceC0695Yt, int i, int i2) {
        this.f2057a = i2;
        this.b = str;
        this.c = str2;
        this.d = interfaceC0695Yt;
        this.e = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2057a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return ThumbnailMakerScreenKt.ThumbnailCopyRow$lambda$79(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return UpdateRequiredScreenKt.UpdateRequiredScreen$lambda$5(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue2);
        }
    }
}
