package a;

import com.recapai.app.ui.screens.BilibiliScreenKt;
import com.recapai.app.ui.screens.VideoImportScreenKt;

/* JADX INFO: renamed from: a.ab, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0777ab implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1561a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ InterfaceC0695Yt c;
    public final /* synthetic */ int d;

    public /* synthetic */ C0777ab(int i, int i2, InterfaceC0695Yt interfaceC0695Yt, boolean z) {
        this.f1561a = i2;
        this.b = z;
        this.c = interfaceC0695Yt;
        this.d = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f1561a;
        InterfaceC1411ih interfaceC1411ih = (InterfaceC1411ih) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                return BilibiliScreenKt.LoginButton$lambda$40(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
            default:
                return VideoImportScreenKt.VideoDropzone$lambda$40(this.b, this.c, this.d, interfaceC1411ih, iIntValue);
        }
    }
}
