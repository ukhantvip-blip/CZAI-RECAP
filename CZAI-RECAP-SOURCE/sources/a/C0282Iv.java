package a;

import com.recapai.app.ui.screens.HomeScreenKt;
import com.recapai.app.ui.screens.TranslationScreenKt;

/* JADX INFO: renamed from: a.Iv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0282Iv implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f581a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ float c;
    public final /* synthetic */ GH d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    public /* synthetic */ C0282Iv(long j, float f, GH gh, int i, int i2) {
        this.b = j;
        this.c = f;
        this.d = gh;
        this.e = i;
        this.f = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f581a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return HomeScreenKt.HomeCardSheen$lambda$79(this.b, this.d, this.c, this.e, this.f, (InterfaceC1411ih) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return TranslationScreenKt.DrawnCheck_vJenqF0$lambda$182(this.b, this.c, this.d, this.e, this.f, (InterfaceC1411ih) obj, iIntValue2);
        }
    }

    public /* synthetic */ C0282Iv(long j, GH gh, float f, int i, int i2) {
        this.b = j;
        this.d = gh;
        this.c = f;
        this.e = i;
        this.f = i2;
    }
}
