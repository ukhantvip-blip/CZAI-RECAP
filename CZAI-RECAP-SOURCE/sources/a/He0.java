package a;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class He0 extends Ge0 {
    public C0284Ix m;

    public He0(Ne0 ne0, WindowInsets windowInsets) {
        super(ne0, windowInsets);
        this.m = null;
    }

    @Override // a.Le0
    public Ne0 b() {
        return Ne0.b(null, this.c.consumeStableInsets());
    }

    @Override // a.Le0
    public Ne0 c() {
        return Ne0.b(null, this.c.consumeSystemWindowInsets());
    }

    @Override // a.Le0
    public final C0284Ix i() {
        if (this.m == null) {
            WindowInsets windowInsets = this.c;
            this.m = C0284Ix.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.m;
    }

    @Override // a.Le0
    public boolean m() {
        return this.c.isConsumed();
    }

    @Override // a.Le0
    public void r(C0284Ix c0284Ix) {
        this.m = c0284Ix;
    }
}
