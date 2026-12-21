package a;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public final class Ke0 extends Je0 {
    public static final Ne0 q = Ne0.b(null, WindowInsets.CONSUMED);

    public Ke0(Ne0 ne0, WindowInsets windowInsets) {
        super(ne0, windowInsets);
    }

    @Override // a.Ge0, a.Le0
    public final void d(View view) {
    }

    @Override // a.Ge0, a.Le0
    public C0284Ix f(int i) {
        return C0284Ix.c(this.c.getInsets(Me0.a(i)));
    }

    @Override // a.Ge0, a.Le0
    public C0284Ix g(int i) {
        return C0284Ix.c(this.c.getInsetsIgnoringVisibility(Me0.a(i)));
    }

    @Override // a.Ge0, a.Le0
    public boolean o(int i) {
        return this.c.isVisible(Me0.a(i));
    }
}
