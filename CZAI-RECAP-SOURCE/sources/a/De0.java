package a;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class De0 extends Fe0 {
    public final WindowInsets.Builder c;

    public De0() {
        this.c = AbstractC1627lV.e();
    }

    @Override // a.Fe0
    public Ne0 b() {
        a();
        Ne0 ne0B = Ne0.b(null, this.c.build());
        ne0B.f830a.p(this.b);
        return ne0B;
    }

    @Override // a.Fe0
    public void d(C0284Ix c0284Ix) {
        this.c.setMandatorySystemGestureInsets(c0284Ix.d());
    }

    @Override // a.Fe0
    public void e(C0284Ix c0284Ix) {
        this.c.setStableInsets(c0284Ix.d());
    }

    @Override // a.Fe0
    public void f(C0284Ix c0284Ix) {
        this.c.setSystemGestureInsets(c0284Ix.d());
    }

    @Override // a.Fe0
    public void g(C0284Ix c0284Ix) {
        this.c.setSystemWindowInsets(c0284Ix.d());
    }

    @Override // a.Fe0
    public void h(C0284Ix c0284Ix) {
        this.c.setTappableElementInsets(c0284Ix.d());
    }

    public De0(Ne0 ne0) {
        WindowInsets.Builder builderE;
        super(ne0);
        WindowInsets windowInsetsA = ne0.a();
        if (windowInsetsA != null) {
            builderE = AbstractC2380v70.c(windowInsetsA);
        } else {
            builderE = AbstractC1627lV.e();
        }
        this.c = builderE;
    }
}
