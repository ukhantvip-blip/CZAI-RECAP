package a;

import com.recapai.app.data.CutterSavedPart;
import com.recapai.app.ui.screens.CutterReadyScreenKt;
import com.recapai.app.ui.screens.HomeScreenKt;

/* JADX INFO: renamed from: a.xj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2581xj implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2801a;
    public final /* synthetic */ float b;
    public final /* synthetic */ InterfaceC0695Yt c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ C2581xj(Object obj, float f, InterfaceC0695Yt interfaceC0695Yt, int i, int i2) {
        this.f2801a = i2;
        this.e = obj;
        this.b = f;
        this.c = interfaceC0695Yt;
        this.d = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2801a) {
            case 0:
                return CutterReadyScreenKt.CutterPartGridItem$lambda$8((CutterSavedPart) this.e, this.b, this.c, this.d, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            default:
                return HomeScreenKt.HomeDaysRingChip$lambda$132((String) this.e, this.b, this.c, this.d, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
        }
    }
}
