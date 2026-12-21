package a;

import com.recapai.app.ui.screens.RenderScreenKt;
import com.recapai.app.ui.screens.TranslationScreenKt;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ZV implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1501a;
    public final /* synthetic */ List b;
    public final /* synthetic */ int c;
    public final /* synthetic */ InterfaceC0721Zt d;
    public final /* synthetic */ GH e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;

    public /* synthetic */ ZV(List list, int i, InterfaceC0721Zt interfaceC0721Zt, GH gh, int i2, int i3, int i4) {
        this.f1501a = i4;
        this.b = list;
        this.c = i;
        this.d = interfaceC0721Zt;
        this.e = gh;
        this.f = i2;
        this.g = i3;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1501a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return RenderScreenKt.Phase1Segmented$lambda$200(this.b, this.c, this.d, this.e, this.f, this.g, (InterfaceC1411ih) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return TranslationScreenKt.CompactStyleToggle$lambda$168(this.b, this.c, this.d, this.e, this.f, this.g, (InterfaceC1411ih) obj, iIntValue2);
            case 2:
                int iIntValue3 = ((Integer) obj2).intValue();
                return TranslationScreenKt.CompactStyleToggle$lambda$176(this.b, this.c, this.d, this.e, this.f, this.g, (InterfaceC1411ih) obj, iIntValue3);
            case 3:
                int iIntValue4 = ((Integer) obj2).intValue();
                return TranslationScreenKt.SlidingPillToggle$lambda$166(this.b, this.c, this.d, this.e, this.f, this.g, (InterfaceC1411ih) obj, iIntValue4);
            default:
                int iIntValue5 = ((Integer) obj2).intValue();
                return TranslationScreenKt.SlidingPillToggle$lambda$167(this.b, this.c, this.d, this.e, this.f, this.g, (InterfaceC1411ih) obj, iIntValue5);
        }
    }
}
