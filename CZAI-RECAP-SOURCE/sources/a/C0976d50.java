package a;

import com.recapai.app.data.StorageScanResult;
import com.recapai.app.ui.screens.StorageScreenKt;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: a.d50, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0976d50 implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1698a;
    public final /* synthetic */ StorageScanResult b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ Set d;
    public final /* synthetic */ Set e;
    public final /* synthetic */ Set f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ InterfaceC1035du j;
    public final /* synthetic */ InterfaceC1035du k;
    public final /* synthetic */ InterfaceC1035du l;
    public final /* synthetic */ InterfaceC0721Zt m;
    public final /* synthetic */ int n;
    public final /* synthetic */ int p;

    public /* synthetic */ C0976d50(StorageScanResult storageScanResult, Map map, Set set, Set set2, Set set3, boolean z, boolean z2, InterfaceC1035du interfaceC1035du, InterfaceC1035du interfaceC1035du2, InterfaceC1035du interfaceC1035du3, InterfaceC0721Zt interfaceC0721Zt, int i, int i2, int i3) {
        this.f1698a = i3;
        this.b = storageScanResult;
        this.c = map;
        this.d = set;
        this.e = set2;
        this.f = set3;
        this.g = z;
        this.h = z2;
        this.j = interfaceC1035du;
        this.k = interfaceC1035du2;
        this.l = interfaceC1035du3;
        this.m = interfaceC0721Zt;
        this.n = i;
        this.p = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC1411ih interfaceC1411ih = (InterfaceC1411ih) obj;
        switch (this.f1698a) {
            case 0:
                return StorageScreenKt.StorageListCrossfade$lambda$117(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.j, this.k, this.l, this.m, this.n, this.p, interfaceC1411ih, ((Integer) obj2).intValue());
            default:
                return StorageScreenKt.StorageCardList$lambda$130(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.j, this.k, this.l, this.m, this.n, this.p, interfaceC1411ih, ((Integer) obj2).intValue());
        }
    }
}
