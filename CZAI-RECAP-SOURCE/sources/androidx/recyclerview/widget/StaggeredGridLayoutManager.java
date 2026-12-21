package androidx.recyclerview.widget;

import a.AbstractC0353Lo;
import a.AbstractC1173fd0;
import a.AbstractC2438vw;
import a.C0239He;
import a.C1516k4;
import a.C1673m40;
import a.C1751n40;
import a.C1907p40;
import a.C1985q40;
import a.C2249tU;
import a.C2327uU;
import a.CB;
import a.CU;
import a.P4;
import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.media3.common.util.Log;
import com.recapai.app.ui.theme.CrownDrawing;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends e {
    public final C1516k4 A;
    public final int B;
    public boolean C;
    public boolean D;
    public C1907p40 E;
    public final Rect F;
    public final C1673m40 G;
    public final boolean H;
    public int[] I;
    public final P4 J;
    public final int o;
    public final C1985q40[] p;
    public final AbstractC0353Lo q;
    public final AbstractC0353Lo r;
    public final int s;
    public int t;
    public final CB u;
    public boolean v;
    public final BitSet x;
    public boolean w = false;
    public int y = -1;
    public int z = Integer.MIN_VALUE;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.o = -1;
        this.v = false;
        C1516k4 c1516k4 = new C1516k4(20, false);
        this.A = c1516k4;
        this.B = 2;
        this.F = new Rect();
        this.G = new C1673m40(this);
        this.H = true;
        this.J = new P4(this, 3);
        C2249tU c2249tUD = e.D(context, attributeSet, i, i2);
        int i3 = c2249tUD.f2559a;
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        b(null);
        if (i3 != this.s) {
            this.s = i3;
            AbstractC0353Lo abstractC0353Lo = this.q;
            this.q = this.r;
            this.r = abstractC0353Lo;
            h0();
        }
        int i4 = c2249tUD.b;
        b(null);
        if (i4 != this.o) {
            c1516k4.n();
            h0();
            this.o = i4;
            this.x = new BitSet(this.o);
            this.p = new C1985q40[this.o];
            for (int i5 = 0; i5 < this.o; i5++) {
                this.p[i5] = new C1985q40(this, i5);
            }
            h0();
        }
        boolean z = c2249tUD.c;
        b(null);
        C1907p40 c1907p40 = this.E;
        if (c1907p40 != null && c1907p40.h != z) {
            c1907p40.h = z;
        }
        this.v = z;
        h0();
        CB cb = new CB();
        cb.f237a = true;
        cb.f = 0;
        cb.g = 0;
        this.u = cb;
        this.q = AbstractC0353Lo.a(this, this.s);
        this.r = AbstractC0353Lo.a(this, 1 - this.s);
    }

    public static int V0(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    public final void A0(f fVar, CU cu, boolean z) {
        int iG;
        int iE0 = E0(Integer.MIN_VALUE);
        if (iE0 != Integer.MIN_VALUE && (iG = this.q.g() - iE0) > 0) {
            int i = iG - (-R0(-iG, cu, fVar));
            if (!z || i <= 0) {
                return;
            }
            this.q.p(i);
        }
    }

    public final void B0(f fVar, CU cu, boolean z) {
        int iK;
        int iF0 = F0(Log.LOG_LEVEL_OFF);
        if (iF0 != Integer.MAX_VALUE && (iK = iF0 - this.q.k()) > 0) {
            int iR0 = iK - R0(iK, cu, fVar);
            if (!z || iR0 <= 0) {
                return;
            }
            this.q.p(-iR0);
        }
    }

    public final int C0() {
        if (u() == 0) {
            return 0;
        }
        return e.C(t(0));
    }

    public final int D0() {
        int iU = u();
        if (iU == 0) {
            return 0;
        }
        return e.C(t(iU - 1));
    }

    public final int E0(int i) {
        int iF = this.p[0].f(i);
        for (int i2 = 1; i2 < this.o; i2++) {
            int iF2 = this.p[i2].f(i);
            if (iF2 > iF) {
                iF = iF2;
            }
        }
        return iF;
    }

    public final int F0(int i) {
        int iH = this.p[0].h(i);
        for (int i2 = 1; i2 < this.o; i2++) {
            int iH2 = this.p[i2].h(i);
            if (iH2 < iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean G() {
        return this.B != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    /* JADX WARN: Code duplicated, block: B:21:0x0037  */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x003d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    public final void G0(int i, int i2, int i3) {
        int i4;
        int i5;
        C1516k4 c1516k4;
        int iD0;
        int iD1 = this.w ? D0() : C0();
        if (i3 == 8) {
            if (i < i2) {
                i4 = i2 + 1;
            } else {
                i4 = i + 1;
                i5 = i2;
            }
            c1516k4 = this.A;
            c1516k4.x(i5);
            if (i3 != 1) {
                c1516k4.C(i, i2);
            } else if (i3 != 2) {
                c1516k4.D(i, i2);
            } else if (i3 == 8) {
                c1516k4.D(i, 1);
                c1516k4.C(i2, 1);
            }
            if (i4 <= iD1) {
                return;
            }
            if (this.w) {
                iD0 = C0();
            } else {
                iD0 = D0();
            }
            if (i5 <= iD0) {
                h0();
            }
        }
        i4 = i + i2;
        i5 = i;
        c1516k4 = this.A;
        c1516k4.x(i5);
        if (i3 != 1) {
            c1516k4.C(i, i2);
        } else if (i3 != 2) {
            c1516k4.D(i, i2);
        } else if (i3 == 8) {
            c1516k4.D(i, 1);
            c1516k4.C(i2, 1);
        }
        if (i4 <= iD1) {
            return;
        }
        if (this.w) {
            iD0 = C0();
        } else {
            iD0 = D0();
        }
        if (i5 <= iD0) {
            h0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x002c A[SYNTHETIC] */
    public final View H0() {
        boolean z;
        boolean z2;
        int iU = u();
        int i = iU - 1;
        BitSet bitSet = new BitSet(this.o);
        bitSet.set(0, this.o, true);
        byte b = (this.s == 1 && I0()) ? (byte) 1 : (byte) -1;
        if (this.w) {
            iU = -1;
        } else {
            i = 0;
        }
        int i2 = i < iU ? 1 : -1;
        while (i != iU) {
            View viewT = t(i);
            C1751n40 c1751n40 = (C1751n40) viewT.getLayoutParams();
            if (bitSet.get(c1751n40.e.e)) {
                C1985q40 c1985q40 = c1751n40.e;
                if (this.w) {
                    int i3 = c1985q40.c;
                    if (i3 == Integer.MIN_VALUE) {
                        c1985q40.a();
                        i3 = c1985q40.c;
                    }
                    if (i3 < this.q.g()) {
                        ArrayList arrayList = c1985q40.f2372a;
                        ((C1751n40) ((View) arrayList.get(arrayList.size() - 1)).getLayoutParams()).getClass();
                        return viewT;
                    }
                    bitSet.clear(c1751n40.e.e);
                } else {
                    int i4 = c1985q40.b;
                    if (i4 == Integer.MIN_VALUE) {
                        View view = (View) c1985q40.f2372a.get(0);
                        C1751n40 c1751n41 = (C1751n40) view.getLayoutParams();
                        c1985q40.b = c1985q40.f.q.e(view);
                        c1751n41.getClass();
                        i4 = c1985q40.b;
                    }
                    if (i4 > this.q.k()) {
                        ((C1751n40) ((View) c1985q40.f2372a.get(0)).getLayoutParams()).getClass();
                        return viewT;
                    }
                    bitSet.clear(c1751n40.e.e);
                }
            }
            i += i2;
            if (i != iU) {
                View viewT2 = t(i);
                if (this.w) {
                    int iB = this.q.b(viewT);
                    int iB2 = this.q.b(viewT2);
                    if (iB < iB2) {
                        return viewT;
                    }
                    if (iB == iB2) {
                        if (c1751n40.e.e - ((C1751n40) viewT2.getLayoutParams()).e.e < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z != z2) {
                            return viewT;
                        }
                    } else {
                        continue;
                    }
                } else {
                    int iE = this.q.e(viewT);
                    int iE2 = this.q.e(viewT2);
                    if (iE > iE2) {
                        return viewT;
                    }
                    if (iE == iE2) {
                        if (c1751n40.e.e - ((C1751n40) viewT2.getLayoutParams()).e.e < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z != z2) {
                            return viewT;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    public final boolean I0() {
        RecyclerView recyclerView = this.b;
        Field field = AbstractC1173fd0.f1824a;
        return recyclerView.getLayoutDirection() == 1;
    }

    @Override // androidx.recyclerview.widget.e
    public final void J(int i) {
        super.J(i);
        for (int i2 = 0; i2 < this.o; i2++) {
            C1985q40 c1985q40 = this.p[i2];
            int i3 = c1985q40.b;
            if (i3 != Integer.MIN_VALUE) {
                c1985q40.b = i3 + i;
            }
            int i4 = c1985q40.c;
            if (i4 != Integer.MIN_VALUE) {
                c1985q40.c = i4 + i;
            }
        }
    }

    public final void J0(View view, int i, int i2) {
        RecyclerView recyclerView = this.b;
        Rect rect = this.F;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.H(view));
        }
        C1751n40 c1751n40 = (C1751n40) view.getLayoutParams();
        int iV0 = V0(i, ((ViewGroup.MarginLayoutParams) c1751n40).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) c1751n40).rightMargin + rect.right);
        int iV1 = V0(i2, ((ViewGroup.MarginLayoutParams) c1751n40).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) c1751n40).bottomMargin + rect.bottom);
        if (p0(view, iV0, iV1, c1751n40)) {
            view.measure(iV0, iV1);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void K(int i) {
        super.K(i);
        for (int i2 = 0; i2 < this.o; i2++) {
            C1985q40 c1985q40 = this.p[i2];
            int i3 = c1985q40.b;
            if (i3 != Integer.MIN_VALUE) {
                c1985q40.b = i3 + i;
            }
            int i4 = c1985q40.c;
            if (i4 != Integer.MIN_VALUE) {
                c1985q40.c = i4 + i;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:109:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:131:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:133:0x0209  */
    /* JADX WARN: Code duplicated, block: B:255:0x0417  */
    /* JADX WARN: Code duplicated, block: B:266:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x01fc A[SYNTHETIC] */
    public final void K0(f fVar, CU cu, boolean z) {
        boolean z2;
        C1907p40 c1907p40;
        int iU;
        int i;
        int iC;
        int iC2;
        int iU2;
        int i2;
        boolean z3;
        C1907p40 c1907p41 = this.E;
        C1673m40 c1673m40 = this.G;
        if (!(c1907p41 == null && this.y == -1) && cu.b() == 0) {
            c0(fVar);
            c1673m40.a();
            return;
        }
        boolean z4 = (c1673m40.e && this.y == -1 && this.E == null) ? false : true;
        C1516k4 c1516k4 = this.A;
        StaggeredGridLayoutManager staggeredGridLayoutManager = c1673m40.g;
        if (z4) {
            c1673m40.a();
            C1907p40 c1907p42 = this.E;
            if (c1907p42 != null) {
                int i3 = c1907p42.c;
                if (i3 > 0) {
                    if (i3 == this.o) {
                        for (int i4 = 0; i4 < this.o; i4++) {
                            this.p[i4].b();
                            C1907p40 c1907p43 = this.E;
                            int iG = c1907p43.d[i4];
                            if (iG != Integer.MIN_VALUE) {
                                iG += c1907p43.j ? this.q.g() : this.q.k();
                            }
                            C1985q40 c1985q40 = this.p[i4];
                            c1985q40.b = iG;
                            c1985q40.c = iG;
                        }
                    } else {
                        c1907p42.d = null;
                        c1907p42.c = 0;
                        c1907p42.e = 0;
                        c1907p42.f = null;
                        c1907p42.g = null;
                        c1907p42.f2319a = c1907p42.b;
                    }
                }
                C1907p40 c1907p44 = this.E;
                this.D = c1907p44.k;
                boolean z5 = c1907p44.h;
                b(null);
                C1907p40 c1907p45 = this.E;
                if (c1907p45 != null && c1907p45.h != z5) {
                    c1907p45.h = z5;
                }
                this.v = z5;
                h0();
                Q0();
                C1907p40 c1907p46 = this.E;
                int i5 = c1907p46.f2319a;
                if (i5 != -1) {
                    this.y = i5;
                    c1673m40.c = c1907p46.j;
                } else {
                    c1673m40.c = this.w;
                }
                if (c1907p46.e > 1) {
                    c1516k4.b = c1907p46.f;
                    c1516k4.c = c1907p46.g;
                }
            } else {
                Q0();
                c1673m40.c = this.w;
            }
            if (cu.f || (i2 = this.y) == -1) {
                if (this.C) {
                    int iB = cu.b();
                    iU2 = u() - 1;
                    while (true) {
                        if (iU2 < 0) {
                            iC2 = 0;
                            break;
                        }
                        iC2 = e.C(t(iU2));
                        if (iC2 < 0 && iC2 < iB) {
                            break;
                        } else {
                            iU2--;
                        }
                    }
                } else {
                    int iB2 = cu.b();
                    iU = u();
                    i = 0;
                    while (true) {
                        if (i >= iU) {
                            iC2 = 0;
                            break;
                        }
                        iC = e.C(t(i));
                        if (iC < 0 && iC < iB2) {
                            iC2 = iC;
                            break;
                        }
                        i++;
                    }
                }
                c1673m40.f2155a = iC2;
                c1673m40.b = Integer.MIN_VALUE;
            } else if (i2 < 0 || i2 >= cu.b()) {
                this.y = -1;
                this.z = Integer.MIN_VALUE;
                if (this.C) {
                    int iB3 = cu.b();
                    iU2 = u() - 1;
                    while (true) {
                        if (iU2 < 0) {
                            iC2 = 0;
                            break;
                        } else {
                            iC2 = e.C(t(iU2));
                            if (iC2 < 0) {
                            }
                            iU2--;
                        }
                    }
                } else {
                    int iB4 = cu.b();
                    iU = u();
                    i = 0;
                    while (true) {
                        if (i >= iU) {
                            iC2 = 0;
                            break;
                        } else {
                            iC = e.C(t(i));
                            if (iC < 0) {
                            }
                            i++;
                        }
                    }
                }
                c1673m40.f2155a = iC2;
                c1673m40.b = Integer.MIN_VALUE;
            } else {
                C1907p40 c1907p47 = this.E;
                if (c1907p47 == null || c1907p47.f2319a == -1 || c1907p47.c < 1) {
                    View viewP = p(this.y);
                    if (viewP != null) {
                        c1673m40.f2155a = this.w ? D0() : C0();
                        if (this.z != Integer.MIN_VALUE) {
                            if (c1673m40.c) {
                                c1673m40.b = (this.q.g() - this.z) - this.q.b(viewP);
                            } else {
                                c1673m40.b = (this.q.k() + this.z) - this.q.e(viewP);
                            }
                        } else if (this.q.c(viewP) > this.q.l()) {
                            c1673m40.b = c1673m40.c ? this.q.g() : this.q.k();
                        } else {
                            int iE = this.q.e(viewP) - this.q.k();
                            if (iE < 0) {
                                c1673m40.b = -iE;
                            } else {
                                int iG2 = this.q.g() - this.q.b(viewP);
                                if (iG2 < 0) {
                                    c1673m40.b = iG2;
                                } else {
                                    c1673m40.b = Integer.MIN_VALUE;
                                }
                            }
                        }
                    } else {
                        int i6 = this.y;
                        c1673m40.f2155a = i6;
                        int i7 = this.z;
                        if (i7 == Integer.MIN_VALUE) {
                            if (u() != 0) {
                                if ((i6 < C0()) != this.w) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                            } else if (this.w) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            c1673m40.c = z3;
                            c1673m40.b = z3 ? staggeredGridLayoutManager.q.g() : staggeredGridLayoutManager.q.k();
                        } else if (c1673m40.c) {
                            c1673m40.b = staggeredGridLayoutManager.q.g() - i7;
                        } else {
                            c1673m40.b = staggeredGridLayoutManager.q.k() + i7;
                        }
                        c1673m40.d = true;
                    }
                } else {
                    c1673m40.b = Integer.MIN_VALUE;
                    c1673m40.f2155a = this.y;
                }
            }
            c1673m40.e = true;
        }
        if (this.E == null && this.y == -1 && (c1673m40.c != this.C || I0() != this.D)) {
            c1516k4.n();
            c1673m40.d = true;
        }
        if (u() > 0 && ((c1907p40 = this.E) == null || c1907p40.c < 1)) {
            if (c1673m40.d) {
                for (int i8 = 0; i8 < this.o; i8++) {
                    this.p[i8].b();
                    int i9 = c1673m40.b;
                    if (i9 != Integer.MIN_VALUE) {
                        C1985q40 c1985q41 = this.p[i8];
                        c1985q41.b = i9;
                        c1985q41.c = i9;
                    }
                }
            } else if (z4 || c1673m40.f == null) {
                for (int i10 = 0; i10 < this.o; i10++) {
                    C1985q40 c1985q42 = this.p[i10];
                    boolean z6 = this.w;
                    int i11 = c1673m40.b;
                    int iF = z6 ? c1985q42.f(Integer.MIN_VALUE) : c1985q42.h(Integer.MIN_VALUE);
                    c1985q42.b();
                    if (iF != Integer.MIN_VALUE) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager2 = c1985q42.f;
                        if ((!z6 || iF >= staggeredGridLayoutManager2.q.g()) && (z6 || iF <= staggeredGridLayoutManager2.q.k())) {
                            if (i11 != Integer.MIN_VALUE) {
                                iF += i11;
                            }
                            c1985q42.c = iF;
                            c1985q42.b = iF;
                        }
                    }
                }
                C1985q40[] c1985q40Arr = this.p;
                int length = c1985q40Arr.length;
                int[] iArr = c1673m40.f;
                if (iArr == null || iArr.length < length) {
                    c1673m40.f = new int[staggeredGridLayoutManager.p.length];
                }
                for (int i12 = 0; i12 < length; i12++) {
                    c1673m40.f[i12] = c1985q40Arr[i12].h(Integer.MIN_VALUE);
                }
            } else {
                for (int i13 = 0; i13 < this.o; i13++) {
                    C1985q40 c1985q43 = this.p[i13];
                    c1985q43.b();
                    int i14 = c1673m40.f[i13];
                    c1985q43.b = i14;
                    c1985q43.c = i14;
                }
            }
        }
        o(fVar);
        CB cb = this.u;
        cb.f237a = false;
        int iL = this.r.l();
        this.t = iL / this.o;
        View.MeasureSpec.makeMeasureSpec(iL, this.r.i());
        T0(c1673m40.f2155a);
        if (c1673m40.c) {
            S0(-1);
            x0(fVar, cb, cu);
            S0(1);
            cb.c = c1673m40.f2155a + cb.d;
            x0(fVar, cb, cu);
        } else {
            S0(1);
            x0(fVar, cb, cu);
            S0(-1);
            cb.c = c1673m40.f2155a + cb.d;
            x0(fVar, cb, cu);
        }
        if (this.r.i() != 1073741824) {
            int iU3 = u();
            float fMax = CrownDrawing.CENTER_Y_DP;
            for (int i15 = 0; i15 < iU3; i15++) {
                View viewT = t(i15);
                float fC = this.r.c(viewT);
                if (fC >= fMax) {
                    ((C1751n40) viewT.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, fC);
                }
            }
            int i16 = this.t;
            int iRound = Math.round(fMax * this.o);
            if (this.r.i() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, this.r.l());
            }
            this.t = iRound / this.o;
            View.MeasureSpec.makeMeasureSpec(iRound, this.r.i());
            if (this.t != i16) {
                for (int i17 = 0; i17 < iU3; i17++) {
                    View viewT2 = t(i17);
                    C1751n40 c1751n40 = (C1751n40) viewT2.getLayoutParams();
                    c1751n40.getClass();
                    if (I0() && this.s == 1) {
                        int i18 = -((this.o - 1) - c1751n40.e.e);
                        viewT2.offsetLeftAndRight((this.t * i18) - (i18 * i16));
                    } else {
                        int i19 = c1751n40.e.e;
                        int i20 = this.t * i19;
                        int i21 = i19 * i16;
                        if (this.s == 1) {
                            viewT2.offsetLeftAndRight(i20 - i21);
                        } else {
                            viewT2.offsetTopAndBottom(i20 - i21);
                        }
                    }
                }
            }
        }
        if (u() > 0) {
            if (this.w) {
                A0(fVar, cu, true);
                B0(fVar, cu, false);
            } else {
                B0(fVar, cu, true);
                A0(fVar, cu, false);
            }
        }
        if (z && !cu.f && this.B != 0 && u() > 0 && H0() != null) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.J);
            }
            z2 = t0();
        }
        if (cu.f) {
            c1673m40.a();
        }
        this.C = c1673m40.c;
        this.D = I0();
        if (z2) {
            c1673m40.a();
            K0(fVar, cu, false);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void L() {
        this.A.n();
        for (int i = 0; i < this.o; i++) {
            this.p[i].b();
        }
    }

    public final boolean L0(int i) {
        if (this.s == 0) {
            return (i == -1) != this.w;
        }
        return ((i == -1) == this.w) == I0();
    }

    @Override // androidx.recyclerview.widget.e
    public final void M(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.J);
        }
        for (int i = 0; i < this.o; i++) {
            this.p[i].b();
        }
        recyclerView.requestLayout();
    }

    public final void M0(int i) {
        int iC0;
        int i2;
        if (i > 0) {
            iC0 = D0();
            i2 = 1;
        } else {
            iC0 = C0();
            i2 = -1;
        }
        CB cb = this.u;
        cb.f237a = true;
        T0(iC0);
        S0(i2);
        cb.c = iC0 + cb.d;
        cb.b = Math.abs(i);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0057  */
    /* JADX WARN: Code duplicated, block: B:46:0x005f  */
    @Override // androidx.recyclerview.widget.e
    public final View N(View view, int i, f fVar, CU cu) {
        View viewY;
        int i2;
        if (u() == 0) {
            return null;
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || (viewY = recyclerView.y(view)) == null || this.f3046a.A(viewY)) {
            viewY = null;
        }
        if (viewY == null) {
            return null;
        }
        Q0();
        if (i != 1) {
            if (i != 2) {
                if (i != 17) {
                    if (i != 33) {
                        if (i == 66 ? this.s == 0 : !(i != 130 || this.s != 1)) {
                            i2 = 1;
                        }
                    } else if (this.s == 1) {
                        i2 = -1;
                    }
                    i2 = Integer.MIN_VALUE;
                } else if (this.s == 0) {
                    i2 = -1;
                } else {
                    i2 = Integer.MIN_VALUE;
                }
            } else if (this.s != 1 && I0()) {
                i2 = -1;
            } else {
                i2 = 1;
            }
        } else if (this.s != 1 && I0()) {
            i2 = 1;
        } else {
            i2 = -1;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        C1751n40 c1751n40 = (C1751n40) viewY.getLayoutParams();
        c1751n40.getClass();
        C1985q40 c1985q40 = c1751n40.e;
        int iD0 = i2 == 1 ? D0() : C0();
        T0(iD0);
        S0(i2);
        CB cb = this.u;
        cb.c = cb.d + iD0;
        cb.b = (int) (this.q.l() * 0.33333334f);
        cb.h = true;
        cb.f237a = false;
        x0(fVar, cb, cu);
        this.C = this.w;
        View viewG = c1985q40.g(iD0, i2);
        if (viewG != null && viewG != viewY) {
            return viewG;
        }
        if (L0(i2)) {
            for (int i3 = this.o - 1; i3 >= 0; i3--) {
                View viewG2 = this.p[i3].g(iD0, i2);
                if (viewG2 != null && viewG2 != viewY) {
                    return viewG2;
                }
            }
        } else {
            for (int i4 = 0; i4 < this.o; i4++) {
                View viewG3 = this.p[i4].g(iD0, i2);
                if (viewG3 != null && viewG3 != viewY) {
                    return viewG3;
                }
            }
        }
        boolean z = (this.v ^ true) == (i2 == -1);
        View viewP = p(z ? c1985q40.c() : c1985q40.d());
        if (viewP != null && viewP != viewY) {
            return viewP;
        }
        if (L0(i2)) {
            for (int i5 = this.o - 1; i5 >= 0; i5--) {
                if (i5 != c1985q40.e) {
                    View viewP2 = p(z ? this.p[i5].c() : this.p[i5].d());
                    if (viewP2 != null && viewP2 != viewY) {
                        return viewP2;
                    }
                }
            }
        } else {
            for (int i6 = 0; i6 < this.o; i6++) {
                View viewP3 = p(z ? this.p[i6].c() : this.p[i6].d());
                if (viewP3 != null && viewP3 != viewY) {
                    return viewP3;
                }
            }
        }
        return null;
    }

    public final void N0(f fVar, CB cb) {
        int iMin;
        if (!cb.f237a || cb.i) {
            return;
        }
        if (cb.b == 0) {
            if (cb.e == -1) {
                O0(fVar, cb.g);
                return;
            } else {
                P0(fVar, cb.f);
                return;
            }
        }
        int i = 1;
        if (cb.e == -1) {
            int i2 = cb.f;
            int iH = this.p[0].h(i2);
            while (i < this.o) {
                int iH2 = this.p[i].h(i2);
                if (iH2 > iH) {
                    iH = iH2;
                }
                i++;
            }
            int i3 = i2 - iH;
            O0(fVar, i3 < 0 ? cb.g : cb.g - Math.min(i3, cb.b));
            return;
        }
        int i4 = cb.g;
        int iF = this.p[0].f(i4);
        while (i < this.o) {
            int iF2 = this.p[i].f(i4);
            if (iF2 < iF) {
                iF = iF2;
            }
            i++;
        }
        int i5 = iF - cb.g;
        if (i5 < 0) {
            iMin = cb.f;
        } else {
            iMin = Math.min(i5, cb.b) + cb.f;
        }
        P0(fVar, iMin);
    }

    @Override // androidx.recyclerview.widget.e
    public final void O(AccessibilityEvent accessibilityEvent) {
        super.O(accessibilityEvent);
        if (u() > 0) {
            View viewZ0 = z0(false);
            View viewY0 = y0(false);
            if (viewZ0 == null || viewY0 == null) {
                return;
            }
            int iC = e.C(viewZ0);
            int iC2 = e.C(viewY0);
            if (iC < iC2) {
                accessibilityEvent.setFromIndex(iC);
                accessibilityEvent.setToIndex(iC2);
            } else {
                accessibilityEvent.setFromIndex(iC2);
                accessibilityEvent.setToIndex(iC);
            }
        }
    }

    public final void O0(f fVar, int i) {
        for (int iU = u() - 1; iU >= 0; iU--) {
            View viewT = t(iU);
            if (this.q.e(viewT) < i || this.q.o(viewT) < i) {
                return;
            }
            C1751n40 c1751n40 = (C1751n40) viewT.getLayoutParams();
            c1751n40.getClass();
            if (c1751n40.e.f2372a.size() == 1) {
                return;
            }
            C1985q40 c1985q40 = c1751n40.e;
            ArrayList arrayList = c1985q40.f2372a;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            C1751n40 c1751n41 = (C1751n40) view.getLayoutParams();
            c1751n41.e = null;
            if (c1751n41.f2614a.isRemoved() || c1751n41.f2614a.isUpdated()) {
                c1985q40.d -= c1985q40.f.q.c(view);
            }
            if (size == 1) {
                c1985q40.b = Integer.MIN_VALUE;
            }
            c1985q40.c = Integer.MIN_VALUE;
            e0(viewT, fVar);
        }
    }

    public final void P0(f fVar, int i) {
        while (u() > 0) {
            View viewT = t(0);
            if (this.q.b(viewT) > i || this.q.n(viewT) > i) {
                return;
            }
            C1751n40 c1751n40 = (C1751n40) viewT.getLayoutParams();
            c1751n40.getClass();
            if (c1751n40.e.f2372a.size() == 1) {
                return;
            }
            C1985q40 c1985q40 = c1751n40.e;
            ArrayList arrayList = c1985q40.f2372a;
            View view = (View) arrayList.remove(0);
            C1751n40 c1751n41 = (C1751n40) view.getLayoutParams();
            c1751n41.e = null;
            if (arrayList.size() == 0) {
                c1985q40.c = Integer.MIN_VALUE;
            }
            if (c1751n41.f2614a.isRemoved() || c1751n41.f2614a.isUpdated()) {
                c1985q40.d -= c1985q40.f.q.c(view);
            }
            c1985q40.b = Integer.MIN_VALUE;
            e0(viewT, fVar);
        }
    }

    public final void Q0() {
        if (this.s == 1 || !I0()) {
            this.w = this.v;
        } else {
            this.w = !this.v;
        }
    }

    public final int R0(int i, CU cu, f fVar) {
        if (u() == 0 || i == 0) {
            return 0;
        }
        M0(i);
        CB cb = this.u;
        int iX0 = x0(fVar, cb, cu);
        if (cb.b >= iX0) {
            i = i < 0 ? -iX0 : iX0;
        }
        this.q.p(-i);
        this.C = this.w;
        cb.b = 0;
        N0(fVar, cb);
        return i;
    }

    @Override // androidx.recyclerview.widget.e
    public final void S(int i, int i2) {
        G0(i, i2, 1);
    }

    public final void S0(int i) {
        CB cb = this.u;
        cb.e = i;
        cb.d = this.w != (i == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.e
    public final void T() {
        this.A.n();
        h0();
    }

    public final void T0(int i) {
        CB cb = this.u;
        boolean z = false;
        cb.b = 0;
        cb.c = i;
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || !recyclerView.h) {
            cb.g = this.q.f();
            cb.f = 0;
        } else {
            cb.f = this.q.k();
            cb.g = this.q.g();
        }
        cb.h = false;
        cb.f237a = true;
        if (this.q.i() == 0 && this.q.f() == 0) {
            z = true;
        }
        cb.i = z;
    }

    @Override // androidx.recyclerview.widget.e
    public final void U(int i, int i2) {
        G0(i, i2, 8);
    }

    public final void U0(C1985q40 c1985q40, int i, int i2) {
        int i3 = c1985q40.d;
        int i4 = c1985q40.e;
        if (i != -1) {
            int i5 = c1985q40.c;
            if (i5 == Integer.MIN_VALUE) {
                c1985q40.a();
                i5 = c1985q40.c;
            }
            if (i5 - i3 >= i2) {
                this.x.set(i4, false);
                return;
            }
            return;
        }
        int i6 = c1985q40.b;
        if (i6 == Integer.MIN_VALUE) {
            View view = (View) c1985q40.f2372a.get(0);
            C1751n40 c1751n40 = (C1751n40) view.getLayoutParams();
            c1985q40.b = c1985q40.f.q.e(view);
            c1751n40.getClass();
            i6 = c1985q40.b;
        }
        if (i6 + i3 <= i2) {
            this.x.set(i4, false);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void V(int i, int i2) {
        G0(i, i2, 2);
    }

    @Override // androidx.recyclerview.widget.e
    public final void W(int i, int i2) {
        G0(i, i2, 4);
    }

    @Override // androidx.recyclerview.widget.e
    public final void X(f fVar, CU cu) {
        K0(fVar, cu, true);
    }

    @Override // androidx.recyclerview.widget.e
    public final void Y(CU cu) {
        this.y = -1;
        this.z = Integer.MIN_VALUE;
        this.E = null;
        this.G.a();
    }

    @Override // androidx.recyclerview.widget.e
    public final void Z(Parcelable parcelable) {
        if (parcelable instanceof C1907p40) {
            C1907p40 c1907p40 = (C1907p40) parcelable;
            this.E = c1907p40;
            if (this.y != -1) {
                c1907p40.f2319a = -1;
                c1907p40.b = -1;
                c1907p40.d = null;
                c1907p40.c = 0;
                c1907p40.e = 0;
                c1907p40.f = null;
                c1907p40.g = null;
            }
            h0();
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final Parcelable a0() {
        int iH;
        int iK;
        int[] iArr;
        C1907p40 c1907p40 = this.E;
        if (c1907p40 != null) {
            C1907p40 c1907p41 = new C1907p40();
            c1907p41.c = c1907p40.c;
            c1907p41.f2319a = c1907p40.f2319a;
            c1907p41.b = c1907p40.b;
            c1907p41.d = c1907p40.d;
            c1907p41.e = c1907p40.e;
            c1907p41.f = c1907p40.f;
            c1907p41.h = c1907p40.h;
            c1907p41.j = c1907p40.j;
            c1907p41.k = c1907p40.k;
            c1907p41.g = c1907p40.g;
            return c1907p41;
        }
        C1907p40 c1907p42 = new C1907p40();
        c1907p42.h = this.v;
        c1907p42.j = this.C;
        c1907p42.k = this.D;
        C1516k4 c1516k4 = this.A;
        if (c1516k4 == null || (iArr = (int[]) c1516k4.b) == null) {
            c1907p42.e = 0;
        } else {
            c1907p42.f = iArr;
            c1907p42.e = iArr.length;
            c1907p42.g = (List) c1516k4.c;
        }
        if (u() > 0) {
            c1907p42.f2319a = this.C ? D0() : C0();
            View viewY0 = this.w ? y0(true) : z0(true);
            c1907p42.b = viewY0 != null ? e.C(viewY0) : -1;
            int i = this.o;
            c1907p42.c = i;
            c1907p42.d = new int[i];
            for (int i2 = 0; i2 < this.o; i2++) {
                if (this.C) {
                    iH = this.p[i2].f(Integer.MIN_VALUE);
                    if (iH != Integer.MIN_VALUE) {
                        iK = this.q.g();
                        iH -= iK;
                    }
                } else {
                    iH = this.p[i2].h(Integer.MIN_VALUE);
                    if (iH != Integer.MIN_VALUE) {
                        iK = this.q.k();
                        iH -= iK;
                    }
                }
                c1907p42.d[i2] = iH;
            }
        } else {
            c1907p42.f2319a = -1;
            c1907p42.b = -1;
            c1907p42.c = 0;
        }
        return c1907p42;
    }

    @Override // androidx.recyclerview.widget.e
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.E != null || (recyclerView = this.b) == null) {
            return;
        }
        recyclerView.f(str);
    }

    @Override // androidx.recyclerview.widget.e
    public final void b0(int i) {
        if (i == 0) {
            t0();
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean c() {
        return this.s == 0;
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean d() {
        return this.s == 1;
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean e(C2327uU c2327uU) {
        return c2327uU instanceof C1751n40;
    }

    @Override // androidx.recyclerview.widget.e
    public final void g(int i, int i2, CU cu, C0239He c0239He) {
        CB cb;
        int iF;
        int iH;
        if (this.s != 0) {
            i = i2;
        }
        if (u() == 0 || i == 0) {
            return;
        }
        M0(i);
        int[] iArr = this.I;
        if (iArr == null || iArr.length < this.o) {
            this.I = new int[this.o];
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = this.o;
            cb = this.u;
            if (i3 >= i5) {
                break;
            }
            if (cb.d == -1) {
                iF = cb.f;
                iH = this.p[i3].h(iF);
            } else {
                iF = this.p[i3].f(cb.g);
                iH = cb.g;
            }
            int i6 = iF - iH;
            if (i6 >= 0) {
                this.I[i4] = i6;
                i4++;
            }
            i3++;
        }
        Arrays.sort(this.I, 0, i4);
        for (int i7 = 0; i7 < i4; i7++) {
            int i8 = cb.c;
            if (i8 < 0 || i8 >= cu.b()) {
                return;
            }
            c0239He.a(cb.c, this.I[i7]);
            cb.c += cb.d;
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final int i(CU cu) {
        return u0(cu);
    }

    @Override // androidx.recyclerview.widget.e
    public final int i0(int i, CU cu, f fVar) {
        return R0(i, cu, fVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final int j(CU cu) {
        return v0(cu);
    }

    @Override // androidx.recyclerview.widget.e
    public final int j0(int i, CU cu, f fVar) {
        return R0(i, cu, fVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final int k(CU cu) {
        return w0(cu);
    }

    @Override // androidx.recyclerview.widget.e
    public final int l(CU cu) {
        return u0(cu);
    }

    @Override // androidx.recyclerview.widget.e
    public final int m(CU cu) {
        return v0(cu);
    }

    @Override // androidx.recyclerview.widget.e
    public final void m0(Rect rect, int i, int i2) {
        int iF;
        int iF2;
        int i3 = this.o;
        int iA = A() + z();
        int iY = y() + B();
        if (this.s == 1) {
            int iHeight = rect.height() + iY;
            RecyclerView recyclerView = this.b;
            Field field = AbstractC1173fd0.f1824a;
            iF2 = e.f(i2, iHeight, recyclerView.getMinimumHeight());
            iF = e.f(i, (this.t * i3) + iA, this.b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iA;
            RecyclerView recyclerView2 = this.b;
            Field field2 = AbstractC1173fd0.f1824a;
            iF = e.f(i, iWidth, recyclerView2.getMinimumWidth());
            iF2 = e.f(i2, (this.t * i3) + iY, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(iF, iF2);
    }

    @Override // androidx.recyclerview.widget.e
    public final int n(CU cu) {
        return w0(cu);
    }

    @Override // androidx.recyclerview.widget.e
    public final C2327uU q() {
        return this.s == 0 ? new C1751n40(-2, -1) : new C1751n40(-1, -2);
    }

    @Override // androidx.recyclerview.widget.e
    public final C2327uU r(Context context, AttributeSet attributeSet) {
        return new C1751n40(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.e
    public final C2327uU s(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C1751n40((ViewGroup.MarginLayoutParams) layoutParams) : new C1751n40(layoutParams);
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean s0() {
        return this.E == null;
    }

    public final boolean t0() {
        int iC0;
        if (u() != 0 && this.B != 0 && this.f) {
            if (this.w) {
                iC0 = D0();
                C0();
            } else {
                iC0 = C0();
                D0();
            }
            C1516k4 c1516k4 = this.A;
            if (iC0 == 0 && H0() != null) {
                c1516k4.n();
                this.e = true;
                h0();
                return true;
            }
        }
        return false;
    }

    public final int u0(CU cu) {
        if (u() == 0) {
            return 0;
        }
        AbstractC0353Lo abstractC0353Lo = this.q;
        boolean z = this.H;
        return AbstractC2438vw.G(cu, abstractC0353Lo, z0(!z), y0(!z), this, this.H);
    }

    public final int v0(CU cu) {
        if (u() == 0) {
            return 0;
        }
        AbstractC0353Lo abstractC0353Lo = this.q;
        boolean z = this.H;
        return AbstractC2438vw.H(cu, abstractC0353Lo, z0(!z), y0(!z), this, this.H, this.w);
    }

    public final int w0(CU cu) {
        if (u() == 0) {
            return 0;
        }
        AbstractC0353Lo abstractC0353Lo = this.q;
        boolean z = this.H;
        return AbstractC2438vw.I(cu, abstractC0353Lo, z0(!z), y0(!z), this, this.H);
    }

    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    public final int x0(f fVar, CB cb, CU cu) {
        C1985q40 c1985q40;
        ?? r6;
        int i;
        int iH;
        int iC;
        int iK;
        int iC2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        int i7 = 1;
        this.x.set(0, this.o, true);
        CB cb2 = this.u;
        int i8 = cb2.i ? cb.e == 1 ? Log.LOG_LEVEL_OFF : Integer.MIN_VALUE : cb.e == 1 ? cb.g + cb.b : cb.f - cb.b;
        int i9 = cb.e;
        for (int i10 = 0; i10 < this.o; i10++) {
            if (!this.p[i10].f2372a.isEmpty()) {
                U0(this.p[i10], i9, i8);
            }
        }
        int iG = this.w ? this.q.g() : this.q.k();
        boolean z = false;
        while (true) {
            int i11 = cb.c;
            if (((i11 < 0 || i11 >= cu.b()) ? i6 : i7) == 0 || (!cb2.i && this.x.isEmpty())) {
                break;
            }
            View view = fVar.k(cb.c, Long.MAX_VALUE).itemView;
            cb.c += cb.d;
            C1751n40 c1751n40 = (C1751n40) view.getLayoutParams();
            int layoutPosition = c1751n40.f2614a.getLayoutPosition();
            C1516k4 c1516k4 = this.A;
            int[] iArr = (int[]) c1516k4.b;
            int i12 = (iArr == null || layoutPosition >= iArr.length) ? -1 : iArr[layoutPosition];
            if (i12 == -1) {
                if (L0(cb.e)) {
                    i5 = this.o - i7;
                    i4 = -1;
                    i3 = -1;
                } else {
                    i3 = i7;
                    i4 = this.o;
                    i5 = i6;
                }
                C1985q40 c1985q41 = null;
                if (cb.e == i7) {
                    int iK2 = this.q.k();
                    int i13 = Log.LOG_LEVEL_OFF;
                    while (i5 != i4) {
                        C1985q40 c1985q42 = this.p[i5];
                        int iF = c1985q42.f(iK2);
                        if (iF < i13) {
                            i13 = iF;
                            c1985q41 = c1985q42;
                        }
                        i5 += i3;
                    }
                } else {
                    int iG2 = this.q.g();
                    int i14 = Integer.MIN_VALUE;
                    while (i5 != i4) {
                        C1985q40 c1985q43 = this.p[i5];
                        int iH2 = c1985q43.h(iG2);
                        if (iH2 > i14) {
                            c1985q41 = c1985q43;
                            i14 = iH2;
                        }
                        i5 += i3;
                    }
                }
                c1985q40 = c1985q41;
                c1516k4.r(layoutPosition);
                ((int[]) c1516k4.b)[layoutPosition] = c1985q40.e;
            } else {
                c1985q40 = this.p[i12];
            }
            c1751n40.e = c1985q40;
            if (cb.e == 1) {
                r6 = 0;
                a(view, -1, false);
            } else {
                r6 = 0;
                a(view, 0, false);
            }
            if (this.s == 1) {
                i = 1;
                J0(view, e.v(this.t, this.k, r6, ((ViewGroup.MarginLayoutParams) c1751n40).width, r6), e.v(this.n, this.l, y() + B(), ((ViewGroup.MarginLayoutParams) c1751n40).height, true));
            } else {
                i = 1;
                J0(view, e.v(this.m, this.k, A() + z(), ((ViewGroup.MarginLayoutParams) c1751n40).width, true), e.v(this.t, this.l, 0, ((ViewGroup.MarginLayoutParams) c1751n40).height, false));
            }
            if (cb.e == i) {
                iC = c1985q40.f(iG);
                iH = this.q.c(view) + iC;
            } else {
                iH = c1985q40.h(iG);
                iC = iH - this.q.c(view);
            }
            if (cb.e == 1) {
                C1985q40 c1985q44 = c1751n40.e;
                c1985q44.getClass();
                C1751n40 c1751n41 = (C1751n40) view.getLayoutParams();
                c1751n41.e = c1985q44;
                ArrayList arrayList = c1985q44.f2372a;
                arrayList.add(view);
                c1985q44.c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    c1985q44.b = Integer.MIN_VALUE;
                }
                if (c1751n41.f2614a.isRemoved() || c1751n41.f2614a.isUpdated()) {
                    c1985q44.d = c1985q44.f.q.c(view) + c1985q44.d;
                }
            } else {
                C1985q40 c1985q45 = c1751n40.e;
                c1985q45.getClass();
                C1751n40 c1751n42 = (C1751n40) view.getLayoutParams();
                c1751n42.e = c1985q45;
                ArrayList arrayList2 = c1985q45.f2372a;
                arrayList2.add(0, view);
                c1985q45.b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    c1985q45.c = Integer.MIN_VALUE;
                }
                if (c1751n42.f2614a.isRemoved() || c1751n42.f2614a.isUpdated()) {
                    c1985q45.d = c1985q45.f.q.c(view) + c1985q45.d;
                }
            }
            if (I0() && this.s == 1) {
                iC2 = this.r.g() - (((this.o - 1) - c1985q40.e) * this.t);
                iK = iC2 - this.r.c(view);
            } else {
                iK = this.r.k() + (c1985q40.e * this.t);
                iC2 = this.r.c(view) + iK;
            }
            if (this.s == 1) {
                e.I(view, iK, iC, iC2, iH);
            } else {
                e.I(view, iC, iK, iH, iC2);
            }
            U0(c1985q40, cb2.e, i8);
            N0(fVar, cb2);
            if (cb2.h && view.hasFocusable()) {
                i2 = 0;
                this.x.set(c1985q40.e, false);
            } else {
                i2 = 0;
            }
            i6 = i2;
            i7 = 1;
            z = true;
        }
        int i15 = i6;
        if (!z) {
            N0(fVar, cb2);
        }
        int iK3 = cb2.e == -1 ? this.q.k() - F0(this.q.k()) : E0(this.q.g()) - this.q.g();
        return iK3 > 0 ? Math.min(cb.b, iK3) : i15;
    }

    public final View y0(boolean z) {
        int iK = this.q.k();
        int iG = this.q.g();
        View view = null;
        for (int iU = u() - 1; iU >= 0; iU--) {
            View viewT = t(iU);
            int iE = this.q.e(viewT);
            int iB = this.q.b(viewT);
            if (iB > iK && iE < iG) {
                if (iB <= iG || !z) {
                    return viewT;
                }
                if (view == null) {
                    view = viewT;
                }
            }
        }
        return view;
    }

    public final View z0(boolean z) {
        int iK = this.q.k();
        int iG = this.q.g();
        int iU = u();
        View view = null;
        for (int i = 0; i < iU; i++) {
            View viewT = t(i);
            int iE = this.q.e(viewT);
            if (this.q.b(viewT) > iK && iE < iG) {
                if (iE >= iK || !z) {
                    return viewT;
                }
                if (view == null) {
                    view = viewT;
                }
            }
        }
        return view;
    }
}
