package a;

import com.recapai.app.ui.components.ProcessingIndicatorKt;
import com.recapai.app.ui.screens.NaraTabKt;
import com.recapai.app.ui.screens.RenderHeatCardKt;

/* JADX INFO: renamed from: a.vJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2394vJ implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2665a;
    public final /* synthetic */ Float b;
    public final /* synthetic */ GH c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    public /* synthetic */ C2394vJ(Float f, GH gh, int i, int i2, int i3) {
        this.f2665a = i3;
        this.b = f;
        this.c = gh;
        this.d = i;
        this.e = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2665a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return NaraTabKt.PhoneHeatCard$lambda$19(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return ProcessingIndicatorKt.ProcessingBar$lambda$0(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue2);
            default:
                int iIntValue3 = ((Integer) obj2).intValue();
                return RenderHeatCardKt.RenderHeatCard$lambda$8(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue3);
        }
    }
}
