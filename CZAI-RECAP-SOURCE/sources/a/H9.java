package a;

import com.recapai.app.ui.screens.AutoProgressScreenKt;
import com.recapai.app.ui.screens.MusicAnimationsKt;
import com.recapai.app.ui.screens.RenderHeatCardKt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class H9 implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f495a;
    public final /* synthetic */ float b;
    public final /* synthetic */ GH c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    public /* synthetic */ H9(float f, GH gh, int i, int i2, int i3) {
        this.f495a = i3;
        this.b = f;
        this.c = gh;
        this.d = i;
        this.e = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f495a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return AutoProgressScreenKt.GradientProgressRing$lambda$73(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return MusicAnimationsKt.MusicFloatingNotes__orJrPs$lambda$8(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue2);
            default:
                int iIntValue3 = ((Integer) obj2).intValue();
                return RenderHeatCardKt.PeakTempPill$lambda$11(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue3);
        }
    }
}
