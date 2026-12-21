package a;

import android.view.View;

/* JADX INFO: renamed from: a.oE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1844oE {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC0353Lo f2278a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;

    public C1844oE() {
        d();
    }

    public final void a() {
        this.c = this.d ? this.f2278a.g() : this.f2278a.k();
    }

    public final void b(int i, View view) {
        if (this.d) {
            this.c = this.f2278a.m() + this.f2278a.b(view);
        } else {
            this.c = this.f2278a.e(view);
        }
        this.b = i;
    }

    public final void c(int i, View view) {
        int iM = this.f2278a.m();
        if (iM >= 0) {
            b(i, view);
            return;
        }
        this.b = i;
        if (!this.d) {
            int iE = this.f2278a.e(view);
            int iK = iE - this.f2278a.k();
            this.c = iE;
            if (iK > 0) {
                int iG = (this.f2278a.g() - Math.min(0, (this.f2278a.g() - iM) - this.f2278a.b(view))) - (this.f2278a.c(view) + iE);
                if (iG < 0) {
                    this.c -= Math.min(iK, -iG);
                    return;
                }
                return;
            }
            return;
        }
        int iG2 = (this.f2278a.g() - iM) - this.f2278a.b(view);
        this.c = this.f2278a.g() - iG2;
        if (iG2 > 0) {
            int iC = this.c - this.f2278a.c(view);
            int iK2 = this.f2278a.k();
            int iMin = iC - (Math.min(this.f2278a.e(view) - iK2, 0) + iK2);
            if (iMin < 0) {
                this.c = Math.min(iG2, -iMin) + this.c;
            }
        }
    }

    public final void d() {
        this.b = -1;
        this.c = Integer.MIN_VALUE;
        this.d = false;
        this.e = false;
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}';
    }
}
