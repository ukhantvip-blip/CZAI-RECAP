package a;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class Je0 extends Ie0 {
    public C0284Ix n;
    public C0284Ix o;
    public C0284Ix p;

    public Je0(Ne0 ne0, WindowInsets windowInsets) {
        super(ne0, windowInsets);
        this.n = null;
        this.o = null;
        this.p = null;
    }

    @Override // a.Le0
    public C0284Ix h() {
        if (this.o == null) {
            this.o = C0284Ix.c(this.c.getMandatorySystemGestureInsets());
        }
        return this.o;
    }

    @Override // a.Le0
    public C0284Ix j() {
        if (this.n == null) {
            this.n = C0284Ix.c(this.c.getSystemGestureInsets());
        }
        return this.n;
    }

    @Override // a.Le0
    public C0284Ix l() {
        if (this.p == null) {
            this.p = C0284Ix.c(this.c.getTappableElementInsets());
        }
        return this.p;
    }

    @Override // a.He0, a.Le0
    public void r(C0284Ix c0284Ix) {
    }
}
