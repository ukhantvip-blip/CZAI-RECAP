package a;

import com.recapai.app.ui.screens.LookPanelKt;
import com.recapai.app.ui.screens.support.SupportDesignKt;

/* JADX INFO: renamed from: a.pF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1923pF implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2331a;
    public final /* synthetic */ int b;
    public final /* synthetic */ GH c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    public /* synthetic */ C1923pF(int i, int i2, int i3, int i4, GH gh) {
        this.f2331a = i4;
        this.b = i;
        this.c = gh;
        this.d = i2;
        this.e = i3;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2331a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return LookPanelKt.GrainNoiseLayer$lambda$2(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return LookPanelKt.GrainNoiseLayer$lambda$10(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue2);
            case 2:
                int iIntValue3 = ((Integer) obj2).intValue();
                return SupportDesignKt.SupportStepper$lambda$20(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue3);
            default:
                int iIntValue4 = ((Integer) obj2).intValue();
                return SupportDesignKt.SupportConfetti$lambda$48(this.c, this.b, this.d, this.e, (InterfaceC1411ih) obj, iIntValue4);
        }
    }

    public /* synthetic */ C1923pF(GH gh, int i, int i2, int i3) {
        this.f2331a = 3;
        this.c = gh;
        this.b = i;
        this.d = i2;
        this.e = i3;
    }
}
