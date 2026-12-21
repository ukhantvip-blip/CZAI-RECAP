package a;

import androidx.media3.common.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class YY implements InterfaceC1475jZ {
    public static final C1516k4 i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1077eP f1450a;
    public float e;
    public final C1077eP b = AbstractC0491Qx.G(0);
    public final JI c = new JI();
    public final C1077eP d = AbstractC0491Qx.G(Log.LOG_LEVEL_OFF);
    public final C0298Jl f = new C0298Jl(new FO(this, 7));
    public final C1649lm g = AbstractC0673Xx.p(new TY(this, 3));
    public final C1649lm h = AbstractC0673Xx.p(new TY(this, 2));

    static {
        C1861oV c1861oV = C1861oV.C;
        C2015qT c2015qT = C2015qT.C;
        C1516k4 c1516k4 = AbstractC1630lY.f2129a;
        i = new C1516k4(c1861oV, 17, c2015qT);
    }

    public YY(int i2) {
        this.f1450a = AbstractC0491Qx.G(i2);
    }

    @Override // a.InterfaceC1475jZ
    public final boolean a() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    @Override // a.InterfaceC1475jZ
    public final boolean b() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    @Override // a.InterfaceC1475jZ
    public final boolean c() {
        return this.f.c();
    }

    @Override // a.InterfaceC1475jZ
    public final float d(float f) {
        return this.f.d(f);
    }

    @Override // a.InterfaceC1475jZ
    public final Object e(EnumC1305hJ enumC1305hJ, InterfaceC1035du interfaceC1035du, InterfaceC1567ki interfaceC1567ki) {
        Object objE = this.f.e(enumC1305hJ, interfaceC1035du, interfaceC1567ki);
        return objE == EnumC0684Yi.f1459a ? objE : C2258tb0.f2566a;
    }

    public final int f() {
        return this.f1450a.d();
    }
}
