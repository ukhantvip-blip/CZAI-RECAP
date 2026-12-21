package a;

import com.recapai.app.ui.screens.BilibiliScreenKt;
import com.recapai.app.ui.screens.HelpAboutScreenKt;

/* JADX INFO: renamed from: a.bb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0856bb implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1614a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ GH e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;

    public /* synthetic */ C0856bb(String str, int i, String str2, String str3, GH gh, int i2, int i3) {
        this.b = str;
        this.c = i;
        this.d = str2;
        this.h = str3;
        this.e = gh;
        this.f = i2;
        this.g = i3;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1614a) {
            case 0:
                return BilibiliScreenKt.CompactField_Yjv_luQ$lambda$49(this.b, (InterfaceC0721Zt) this.h, this.d, this.e, this.c, this.f, this.g, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            default:
                return HelpAboutScreenKt.ContactTile$lambda$23(this.b, this.c, this.d, (String) this.h, this.e, this.f, this.g, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
        }
    }

    public /* synthetic */ C0856bb(String str, InterfaceC0721Zt interfaceC0721Zt, String str2, GH gh, int i, int i2, int i3) {
        this.b = str;
        this.h = interfaceC0721Zt;
        this.d = str2;
        this.e = gh;
        this.c = i;
        this.f = i2;
        this.g = i3;
    }
}
