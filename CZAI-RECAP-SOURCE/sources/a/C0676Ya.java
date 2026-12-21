package a;

import com.recapai.app.ui.components.StorageRingKt;
import com.recapai.app.ui.screens.BilibiliScreenKt;

/* JADX INFO: renamed from: a.Ya, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0676Ya implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1452a = 1;
    public final /* synthetic */ float b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ GH d;
    public final /* synthetic */ float e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ C0676Ya(float f, Float f2, boolean z, Float f3, GH gh, float f4, InterfaceC1113eu interfaceC1113eu, int i, int i2) {
        this.b = f;
        this.h = f2;
        this.c = z;
        this.j = f3;
        this.d = gh;
        this.e = f4;
        this.k = interfaceC1113eu;
        this.f = i;
        this.g = i2;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1452a) {
            case 0:
                return BilibiliScreenKt.GradientButton_3GLzNTs$lambda$63((String) this.h, this.c, (InterfaceC0695Yt) this.j, this.d, this.b, this.e, (C2672yw) this.k, this.f, this.g, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
            default:
                return StorageRingKt.StorageRing_PfoAEA0$lambda$3(this.b, (Float) this.h, this.c, (Float) this.j, this.d, this.e, (InterfaceC1113eu) this.k, this.f, this.g, (InterfaceC1411ih) obj, ((Integer) obj2).intValue());
        }
    }

    public /* synthetic */ C0676Ya(String str, boolean z, InterfaceC0695Yt interfaceC0695Yt, GH gh, float f, float f2, C2672yw c2672yw, int i, int i2) {
        this.h = str;
        this.c = z;
        this.j = interfaceC0695Yt;
        this.d = gh;
        this.b = f;
        this.e = f2;
        this.k = c2672yw;
        this.f = i;
        this.g = i2;
    }
}
