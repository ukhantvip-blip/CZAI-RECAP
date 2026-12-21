package a;

import com.recapai.app.ui.components.Part1ComponentsKt;
import com.recapai.app.ui.screens.StorageScreenKt;
import com.recapai.app.ui.screens.support.SupportDesignKt;

/* JADX INFO: renamed from: a.rP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2088rP implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2443a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ GH c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    public /* synthetic */ C2088rP(GH gh, boolean z, int i, int i2) {
        this.f2443a = 2;
        this.c = gh;
        this.b = z;
        this.d = i;
        this.e = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2443a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return Part1ComponentsKt.Part1Radio$lambda$23(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return StorageScreenKt.StorageSkeletonCard$lambda$148(this.b, this.c, this.d, this.e, (InterfaceC1411ih) obj, iIntValue2);
            default:
                int iIntValue3 = ((Integer) obj2).intValue();
                return SupportDesignKt.SupportCup$lambda$41(this.c, this.b, this.d, this.e, (InterfaceC1411ih) obj, iIntValue3);
        }
    }

    public /* synthetic */ C2088rP(boolean z, GH gh, int i, int i2, int i3) {
        this.f2443a = i3;
        this.b = z;
        this.c = gh;
        this.d = i;
        this.e = i2;
    }
}
