package a;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class LX extends OX implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MX f714a;
    public MX b;
    public final /* synthetic */ int c;

    public LX(MX mx, MX mx2, int i) {
        this.c = i;
        this.f714a = mx2;
        this.b = mx;
    }

    @Override // a.OX
    public final void a(MX mx) {
        MX mxC = null;
        if (this.f714a == mx && mx == this.b) {
            this.b = null;
            this.f714a = null;
        }
        MX mx2 = this.f714a;
        if (mx2 == mx) {
            this.f714a = b(mx2);
        }
        MX mx3 = this.b;
        if (mx3 == mx) {
            MX mx4 = this.f714a;
            if (mx3 != mx4 && mx4 != null) {
                mxC = c(mx3);
            }
            this.b = mxC;
        }
    }

    public final MX b(MX mx) {
        switch (this.c) {
            case 0:
                return mx.d;
            default:
                return mx.c;
        }
    }

    public final MX c(MX mx) {
        switch (this.c) {
            case 0:
                return mx.c;
            default:
                return mx.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        MX mx = this.b;
        MX mx2 = this.f714a;
        this.b = (mx == mx2 || mx2 == null) ? null : c(mx);
        return mx;
    }
}
