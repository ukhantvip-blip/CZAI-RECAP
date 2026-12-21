package a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class K20 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H20 f638a;
    public int[] b;
    public Object[] c;
    public ArrayList d;
    public HashMap e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public final C1427iy o;
    public final C1427iy p;
    public final C1427iy q;
    public int r;
    public int s;
    public int t;
    public boolean u;
    public Q1 v;

    public K20(H20 h20) {
        this.f638a = h20;
        int[] iArr = h20.f487a;
        this.b = iArr;
        Object[] objArr = h20.c;
        this.c = objArr;
        this.d = h20.h;
        this.e = h20.j;
        int i = h20.b;
        this.f = i;
        this.g = (iArr.length / 5) - i;
        int i2 = h20.d;
        this.j = i2;
        this.k = objArr.length - i2;
        this.l = i;
        this.o = new C1427iy();
        this.p = new C1427iy();
        this.q = new C1427iy();
        this.s = i;
        this.t = -1;
    }

    public static int h(int i, int i2, int i3, int i4) {
        return i > i2 ? -(((i4 - i3) - i) + 1) : i;
    }

    public static void t(K20 k20) {
        int i = k20.t;
        int iO = k20.o(i);
        int[] iArr = k20.b;
        int i2 = (iO * 5) + 1;
        int i3 = iArr[i2];
        if ((i3 & androidx.media3.common.C.BUFFER_FLAG_FIRST_SAMPLE) != 0) {
            return;
        }
        iArr[i2] = i3 | androidx.media3.common.C.BUFFER_FLAG_FIRST_SAMPLE;
        if (AbstractC2438vw.j(iO, iArr)) {
            return;
        }
        k20.N(k20.y(i, k20.b));
    }

    public final boolean A() {
        if (this.m != 0) {
            AbstractC0155Dy.y("Cannot remove group while inserting".toString());
            throw null;
        }
        int i = this.r;
        int i2 = this.h;
        int iE = E();
        H(this.t);
        Q1 q1 = this.v;
        if (q1 != null) {
            while (true) {
                List list = (List) q1.b;
                if (!(!list.isEmpty()) || ((Number) AbstractC0368Me.I0(list)).intValue() < i) {
                    break;
                }
                q1.C();
            }
        }
        boolean zB = B(i, this.r - i);
        C(i2, this.h - i2, i - 1);
        this.r = i;
        this.h = i2;
        this.n -= iE;
        return zB;
    }

    public final boolean B(int i, int i2) {
        boolean z = false;
        if (i2 > 0) {
            ArrayList arrayList = this.d;
            v(i);
            if (!arrayList.isEmpty()) {
                HashMap map = this.e;
                int i3 = i + i2;
                int iQ = AbstractC2438vw.q(this.d, i3, m() - this.g);
                if (iQ >= this.d.size()) {
                    iQ--;
                }
                int i4 = iQ + 1;
                int i5 = 0;
                while (iQ >= 0) {
                    O3 o3 = (O3) this.d.get(iQ);
                    int iC = c(o3);
                    if (iC < i) {
                        break;
                    }
                    if (iC < i3) {
                        o3.f850a = Integer.MIN_VALUE;
                        if (map != null) {
                        }
                        if (i5 == 0) {
                            i5 = iQ + 1;
                        }
                        i4 = iQ;
                    }
                    iQ--;
                }
                z = i4 < i5;
                if (z) {
                    this.d.subList(i4, i5).clear();
                }
            }
            this.f = i;
            this.g += i2;
            int i6 = this.l;
            if (i6 > i) {
                this.l = Math.max(i, i6 - i2);
            }
            int i7 = this.s;
            if (i7 >= this.f) {
                this.s = i7 - i2;
            }
            int i8 = this.t;
            if (i8 >= 0) {
                if (AbstractC2438vw.j(o(i8), this.b)) {
                    N(i8);
                }
            }
        }
        return z;
    }

    public final void C(int i, int i2, int i3) {
        if (i2 > 0) {
            int i4 = this.k;
            int i5 = i + i2;
            w(i5, i3);
            this.j = i;
            this.k = i4 + i2;
            AbstractC1060e9.E0(this.c, i, i5, null);
            int i6 = this.i;
            if (i6 >= i) {
                this.i = i6 - i2;
            }
        }
    }

    public final Object D(int i, int i2, Object obj) {
        int iG = G(o(i), this.b);
        int iF = f(o(i + 1), this.b);
        int i3 = iG + i2;
        if (i3 >= iG && i3 < iF) {
            int iG2 = g(i3);
            Object[] objArr = this.c;
            Object obj2 = objArr[iG2];
            objArr[iG2] = obj;
            return obj2;
        }
        AbstractC0155Dy.y(("Write to an invalid slot index " + i2 + " for group " + i).toString());
        throw null;
    }

    public final int E() {
        int iO = o(this.r);
        int iL = AbstractC2438vw.l(iO, this.b) + this.r;
        this.r = iL;
        this.h = f(o(iL), this.b);
        if (AbstractC2438vw.p(iO, this.b)) {
            return 1;
        }
        return AbstractC2438vw.r(iO, this.b);
    }

    public final void F() {
        int i = this.s;
        this.r = i;
        this.h = f(o(i), this.b);
    }

    public final int G(int i, int[] iArr) {
        if (i >= m()) {
            return this.c.length - this.k;
        }
        int iT = AbstractC2438vw.t(i, iArr);
        return iT < 0 ? (this.c.length - this.k) + iT + 1 : iT;
    }

    public final AbstractC0566Tu H(int i) {
        O3 o3K;
        HashMap map = this.e;
        if (map == null || (o3K = K(i)) == null) {
            return null;
        }
        return (AbstractC0566Tu) map.get(o3K);
    }

    public final void I() {
        if (this.m != 0) {
            AbstractC0155Dy.y("Key must be supplied when inserting".toString());
            throw null;
        }
        Md0 md0 = C1334hh.f1924a;
        J(0, md0, md0, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(int i, Object obj, Object obj2, boolean z) {
        int iL;
        int i2 = this.t;
        Object[] objArr = this.m > 0;
        this.q.c(this.n);
        Md0 md0 = C1334hh.f1924a;
        if (objArr == true) {
            r(1);
            int i3 = this.r;
            int iO = o(i3);
            int i4 = obj != md0 ? 1 : 0;
            int i5 = (z || obj2 == md0) ? 0 : 1;
            int[] iArr = this.b;
            int i6 = this.t;
            int i7 = this.h;
            int i8 = z ? 1073741824 : 0;
            int i9 = i4 != 0 ? androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE : 0;
            int i10 = i5 != 0 ? 268435456 : 0;
            int i11 = iO * 5;
            iArr[i11] = i;
            iArr[i11 + 1] = i8 | i9 | i10;
            iArr[i11 + 2] = i6;
            iArr[i11 + 3] = 0;
            iArr[i11 + 4] = i7;
            this.i = i7;
            int i12 = (z ? 1 : 0) + i4 + i5;
            if (i12 > 0) {
                s(i12, i3);
                Object[] objArr2 = this.c;
                int i13 = this.h;
                if (z) {
                    objArr2[i13] = obj2;
                    i13++;
                }
                if (i4 != 0) {
                    objArr2[i13] = obj;
                    i13++;
                }
                if (i5 != 0) {
                    objArr2[i13] = obj2;
                    i13++;
                }
                this.h = i13;
            }
            this.n = 0;
            iL = i3 + 1;
            this.t = i3;
            this.r = iL;
            if (i2 >= 0) {
                H(i2);
            }
        } else {
            this.o.c(i2);
            this.p.c((m() - this.g) - this.s);
            int i14 = this.r;
            int iO2 = o(i14);
            if (!AbstractC0155Dy.n(obj2, md0)) {
                if (z) {
                    O(this.r, obj2);
                } else {
                    M(obj2);
                }
            }
            this.h = G(iO2, this.b);
            this.i = f(o(this.r + 1), this.b);
            this.n = AbstractC2438vw.r(iO2, this.b);
            this.t = i14;
            this.r = i14 + 1;
            iL = i14 + AbstractC2438vw.l(iO2, this.b);
        }
        this.s = iL;
    }

    public final O3 K(int i) {
        ArrayList arrayList;
        int iK0;
        if (i < 0 || i >= n() || (iK0 = AbstractC2438vw.k0((arrayList = this.d), i, n())) < 0) {
            return null;
        }
        return (O3) arrayList.get(iK0);
    }

    public final void L(Object obj) {
        if (this.m > 0) {
            s(1, this.t);
        }
        Object[] objArr = this.c;
        int i = this.h;
        this.h = i + 1;
        Object obj2 = objArr[g(i)];
        int i2 = this.h;
        if (i2 <= this.i) {
            this.c[g(i2 - 1)] = obj;
        } else {
            AbstractC0155Dy.y("Writing to an invalid slot".toString());
            throw null;
        }
    }

    public final void M(Object obj) {
        int iO = o(this.r);
        if (!AbstractC2438vw.m(iO, this.b)) {
            AbstractC0155Dy.y("Updating the data of a group that was not created with a data slot".toString());
            throw null;
        }
        Object[] objArr = this.c;
        int[] iArr = this.b;
        objArr[g(AbstractC2438vw.J(iArr[(iO * 5) + 1] >> 29) + f(iO, iArr))] = obj;
    }

    public final void N(int i) {
        if (i >= 0) {
            Q1 q1 = this.v;
            if (q1 == null) {
                q1 = new Q1(28);
                this.v = q1;
            }
            q1.n(i);
        }
    }

    public final void O(int i, Object obj) {
        int iO = o(i);
        int[] iArr = this.b;
        if (iO < iArr.length && AbstractC2438vw.p(iO, iArr)) {
            this.c[g(f(iO, this.b))] = obj;
            return;
        }
        AbstractC0155Dy.y(("Updating the node of a group at " + i + " that was not created with as a node group").toString());
        throw null;
    }

    public final void a(int i) {
        if (!(i >= 0)) {
            AbstractC0155Dy.y("Cannot seek backwards".toString());
            throw null;
        }
        if (this.m > 0) {
            throw new IllegalStateException("Cannot call seek() while inserting".toString());
        }
        if (i == 0) {
            return;
        }
        int i2 = this.r + i;
        if (i2 >= this.t && i2 <= this.s) {
            this.r = i2;
            int iF = f(o(i2), this.b);
            this.h = iF;
            this.i = iF;
            return;
        }
        AbstractC0155Dy.y(("Cannot seek outside the current group (" + this.t + '-' + this.s + ')').toString());
        throw null;
    }

    public final O3 b(int i) {
        ArrayList arrayList = this.d;
        int iK0 = AbstractC2438vw.k0(arrayList, i, n());
        if (iK0 >= 0) {
            return (O3) arrayList.get(iK0);
        }
        if (i > this.f) {
            i = -(n() - i);
        }
        O3 o3 = new O3(i);
        arrayList.add(-(iK0 + 1), o3);
        return o3;
    }

    public final int c(O3 o3) {
        int i = o3.f850a;
        return i < 0 ? i + n() : i;
    }

    public final void d() {
        int i = this.m;
        this.m = i + 1;
        if (i == 0) {
            this.p.c((m() - this.g) - this.s);
        }
    }

    public final void e() {
        this.u = true;
        if (this.o.b == 0) {
            v(n());
            w(this.c.length - this.k, this.f);
            int i = this.j;
            AbstractC1060e9.E0(this.c, i, this.k + i, null);
            z();
        }
        int[] iArr = this.b;
        int i2 = this.f;
        Object[] objArr = this.c;
        int i3 = this.j;
        ArrayList arrayList = this.d;
        HashMap map = this.e;
        H20 h20 = this.f638a;
        h20.getClass();
        if (!h20.f) {
            throw new IllegalArgumentException("Unexpected writer close()".toString());
        }
        h20.f = false;
        h20.f487a = iArr;
        h20.b = i2;
        h20.c = objArr;
        h20.d = i3;
        h20.h = arrayList;
        h20.j = map;
    }

    public final int f(int i, int[] iArr) {
        if (i >= m()) {
            return this.c.length - this.k;
        }
        int iK = AbstractC2438vw.k(i, iArr);
        return iK < 0 ? (this.c.length - this.k) + iK + 1 : iK;
    }

    public final int g(int i) {
        return i < this.j ? i : i + this.k;
    }

    public final void i() {
        boolean z = this.m > 0;
        int i = this.r;
        int i2 = this.s;
        int i3 = this.t;
        int iO = o(i3);
        int i4 = this.n;
        int i5 = i - i3;
        boolean zP = AbstractC2438vw.p(iO, this.b);
        C1427iy c1427iy = this.q;
        if (z) {
            AbstractC2438vw.w(iO, i5, this.b);
            AbstractC2438vw.x(iO, i4, this.b);
            this.n = c1427iy.b() + (zP ? 1 : i4);
            this.t = y(i3, this.b);
            return;
        }
        if (i != i2) {
            AbstractC0155Dy.y("Expected to be at the end of a group".toString());
            throw null;
        }
        int iL = AbstractC2438vw.l(iO, this.b);
        int iR = AbstractC2438vw.r(iO, this.b);
        AbstractC2438vw.w(iO, i5, this.b);
        AbstractC2438vw.x(iO, i4, this.b);
        int iB = this.o.b();
        this.s = (m() - this.g) - this.p.b();
        this.t = iB;
        int iY = y(i3, this.b);
        int iB2 = c1427iy.b();
        this.n = iB2;
        if (iY == iB) {
            this.n = iB2 + (zP ? 0 : i4 - iR);
            return;
        }
        int i6 = i5 - iL;
        int i7 = zP ? 0 : i4 - iR;
        if (i6 != 0 || i7 != 0) {
            while (iY != 0 && iY != iB && (i7 != 0 || i6 != 0)) {
                int iO2 = o(iY);
                if (i6 != 0) {
                    AbstractC2438vw.w(iO2, AbstractC2438vw.l(iO2, this.b) + i6, this.b);
                }
                if (i7 != 0) {
                    int[] iArr = this.b;
                    AbstractC2438vw.x(iO2, AbstractC2438vw.r(iO2, iArr) + i7, iArr);
                }
                if (AbstractC2438vw.p(iO2, this.b)) {
                    i7 = 0;
                }
                iY = y(iY, this.b);
            }
        }
        this.n += i7;
    }

    public final void j() {
        int i = this.m;
        if (i <= 0) {
            throw new IllegalStateException("Unbalanced begin/end insert".toString());
        }
        int i2 = i - 1;
        this.m = i2;
        if (i2 == 0) {
            if (this.q.b == this.o.b) {
                this.s = (m() - this.g) - this.p.b();
            } else {
                AbstractC0155Dy.y("startGroup/endGroup mismatch while inserting".toString());
                throw null;
            }
        }
    }

    public final void k(int i) {
        if (!(this.m <= 0)) {
            AbstractC0155Dy.y("Cannot call ensureStarted() while inserting".toString());
            throw null;
        }
        int i2 = this.t;
        if (i2 != i) {
            if (i < i2 || i >= this.s) {
                AbstractC0155Dy.y(("Started group at " + i + " must be a subgroup of the group at " + i2).toString());
                throw null;
            }
            int i3 = this.r;
            int i4 = this.h;
            int i5 = this.i;
            this.r = i;
            I();
            this.r = i3;
            this.h = i4;
            this.i = i5;
        }
    }

    public final void l(int i, int i2, int i3) {
        if (i >= this.f) {
            i = -((n() - i) + 2);
        }
        while (i3 < i2) {
            this.b[(o(i3) * 5) + 2] = i;
            int iL = AbstractC2438vw.l(o(i3), this.b) + i3;
            l(i3, iL, i3 + 1);
            i3 = iL;
        }
    }

    public final int m() {
        return this.b.length / 5;
    }

    public final int n() {
        return m() - this.g;
    }

    public final int o(int i) {
        return i < this.f ? i : i + this.g;
    }

    public final int p(int i) {
        return AbstractC2438vw.l(o(i), this.b);
    }

    public final boolean q(int i, int i2) {
        int iM;
        int iP;
        if (i2 == this.t) {
            iM = this.s;
        } else {
            C1427iy c1427iy = this.o;
            int i3 = c1427iy.b;
            if (i2 > (i3 > 0 ? c1427iy.f1984a[i3 - 1] : 0)) {
                iP = p(i2);
            } else {
                int i4 = 0;
                while (true) {
                    if (i4 >= i3) {
                        i4 = -1;
                        break;
                    }
                    if (c1427iy.f1984a[i4] == i2) {
                        break;
                    }
                    i4++;
                }
                if (i4 < 0) {
                    iP = p(i2);
                } else {
                    iM = (m() - this.g) - this.p.f1984a[i4];
                }
            }
            iM = iP + i2;
        }
        return i > i2 && i < iM;
    }

    public final void r(int i) {
        if (i > 0) {
            int i2 = this.r;
            v(i2);
            int i3 = this.f;
            int i4 = this.g;
            int[] iArr = this.b;
            int length = iArr.length / 5;
            int i5 = length - i4;
            if (i4 < i) {
                int iMax = Math.max(Math.max(length * 2, i5 + i), 32);
                int[] iArr2 = new int[iMax * 5];
                int i6 = iMax - i5;
                AbstractC1060e9.q0(0, 0, i3 * 5, iArr, iArr2);
                AbstractC1060e9.q0((i3 + i6) * 5, (i4 + i3) * 5, length * 5, iArr, iArr2);
                this.b = iArr2;
                i4 = i6;
            }
            int i7 = this.s;
            if (i7 >= i3) {
                this.s = i7 + i;
            }
            int i8 = i3 + i;
            this.f = i8;
            this.g = i4 - i;
            int iH = h(i5 > 0 ? f(o(i2 + i), this.b) : 0, this.l >= i3 ? this.j : 0, this.k, this.c.length);
            for (int i9 = i3; i9 < i8; i9++) {
                this.b[(i9 * 5) + 4] = iH;
            }
            int i10 = this.l;
            if (i10 >= i3) {
                this.l = i10 + i;
            }
        }
    }

    public final void s(int i, int i2) {
        if (i > 0) {
            w(this.h, i2);
            int i3 = this.j;
            int i4 = this.k;
            if (i4 < i) {
                Object[] objArr = this.c;
                int length = objArr.length;
                int i5 = length - i4;
                int iMax = Math.max(Math.max(length * 2, i5 + i), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i6 = 0; i6 < iMax; i6++) {
                    objArr2[i6] = null;
                }
                int i7 = iMax - i5;
                AbstractC1060e9.r0(0, 0, i3, objArr, objArr2);
                AbstractC1060e9.r0(i3 + i7, i4 + i3, length, objArr, objArr2);
                this.c = objArr2;
                i4 = i7;
            }
            int i8 = this.i;
            if (i8 >= i3) {
                this.i = i8 + i;
            }
            this.j = i3 + i;
            this.k = i4 - i;
        }
    }

    public final String toString() {
        return "SlotWriter(current = " + this.r + " end=" + this.s + " size = " + n() + " gap=" + this.f + '-' + (this.f + this.g) + ')';
    }

    public final void u(H20 h20, int i) {
        AbstractC0155Dy.a0(this.m > 0);
        if (i == 0 && this.r == 0 && this.f638a.b == 0) {
            int iL = AbstractC2438vw.l(i, h20.f487a);
            int i2 = h20.b;
            if (iL == i2) {
                int[] iArr = this.b;
                Object[] objArr = this.c;
                ArrayList arrayList = this.d;
                HashMap map = this.e;
                int[] iArr2 = h20.f487a;
                Object[] objArr2 = h20.c;
                int i3 = h20.d;
                HashMap map2 = h20.j;
                this.b = iArr2;
                this.c = objArr2;
                this.d = h20.h;
                this.f = i2;
                this.g = (iArr2.length / 5) - i2;
                this.j = i3;
                this.k = objArr2.length - i3;
                this.l = i2;
                this.e = map2;
                h20.f487a = iArr;
                h20.b = 0;
                h20.c = objArr;
                h20.d = 0;
                h20.h = arrayList;
                h20.j = map;
                return;
            }
        }
        K20 k20I = h20.i();
        try {
            AbstractC1194fx.P(k20I, i, this, true, true, false);
        } finally {
            k20I.e();
        }
    }

    public final void v(int i) {
        O3 o3;
        int i2;
        O3 o4;
        int i3;
        int i4;
        int i5 = this.g;
        int i6 = this.f;
        if (i6 != i) {
            if (!this.d.isEmpty()) {
                int iM = m() - this.g;
                if (i6 < i) {
                    for (int iQ = AbstractC2438vw.q(this.d, i6, iM); iQ < this.d.size() && (i3 = (o4 = (O3) this.d.get(iQ)).f850a) < 0 && (i4 = i3 + iM) < i; iQ++) {
                        o4.f850a = i4;
                    }
                } else {
                    for (int iQ2 = AbstractC2438vw.q(this.d, i, iM); iQ2 < this.d.size() && (i2 = (o3 = (O3) this.d.get(iQ2)).f850a) >= 0; iQ2++) {
                        o3.f850a = -(iM - i2);
                    }
                }
            }
            if (i5 > 0) {
                int[] iArr = this.b;
                int i7 = i * 5;
                int i8 = i5 * 5;
                int i9 = i6 * 5;
                if (i < i6) {
                    AbstractC1060e9.q0(i8 + i7, i7, i9, iArr, iArr);
                } else {
                    AbstractC1060e9.q0(i9, i9 + i8, i7 + i8, iArr, iArr);
                }
            }
            if (i < i6) {
                i6 = i + i5;
            }
            int iM2 = m();
            AbstractC0155Dy.a0(i6 < iM2);
            while (i6 < iM2) {
                int iS = AbstractC2438vw.s(i6, this.b);
                int iN = iS > -2 ? iS : (n() + iS) - (-2);
                if (iN >= i) {
                    iN = -((n() - iN) - (-2));
                }
                if (iN != iS) {
                    this.b[(i6 * 5) + 2] = iN;
                }
                i6++;
                if (i6 == i) {
                    i6 += i5;
                }
            }
        }
        this.f = i;
    }

    public final void w(int i, int i2) {
        int i3 = this.k;
        int i4 = this.j;
        int i5 = this.l;
        if (i4 != i) {
            Object[] objArr = this.c;
            if (i < i4) {
                AbstractC1060e9.r0(i + i3, i, i4, objArr, objArr);
            } else {
                AbstractC1060e9.r0(i4, i4 + i3, i + i3, objArr, objArr);
            }
        }
        int iMin = Math.min(i2 + 1, n());
        if (i5 != iMin) {
            int length = this.c.length - i3;
            if (iMin < i5) {
                int iO = o(iMin);
                int iO2 = o(i5);
                int i6 = this.f;
                while (iO < iO2) {
                    int iK = AbstractC2438vw.k(iO, this.b);
                    if (iK < 0) {
                        AbstractC0155Dy.y("Unexpected anchor value, expected a positive anchor".toString());
                        throw null;
                    }
                    this.b[(iO * 5) + 4] = -((length - iK) + 1);
                    iO++;
                    if (iO == i6) {
                        iO += this.g;
                    }
                }
            } else {
                int iO3 = o(i5);
                int iO4 = o(iMin);
                while (iO3 < iO4) {
                    int iK2 = AbstractC2438vw.k(iO3, this.b);
                    if (iK2 >= 0) {
                        AbstractC0155Dy.y("Unexpected anchor value, expected a negative anchor".toString());
                        throw null;
                    }
                    this.b[(iO3 * 5) + 4] = iK2 + length + 1;
                    iO3++;
                    if (iO3 == this.f) {
                        iO3 += this.g;
                    }
                }
            }
            this.l = iMin;
        }
        this.j = i;
    }

    public final Object x(int i) {
        int iO = o(i);
        if (AbstractC2438vw.p(iO, this.b)) {
            return this.c[g(f(iO, this.b))];
        }
        return null;
    }

    public final int y(int i, int[] iArr) {
        int iS = AbstractC2438vw.s(o(i), iArr);
        return iS > -2 ? iS : n() + iS + 2;
    }

    public final void z() {
        boolean z;
        Q1 q1 = this.v;
        if (q1 != null) {
            while (!((List) q1.b).isEmpty()) {
                int iC = q1.C();
                int iO = o(iC);
                int iP = iC + 1;
                int iP2 = p(iC) + iC;
                while (true) {
                    if (iP >= iP2) {
                        z = false;
                        break;
                    } else {
                        if ((this.b[(o(iP) * 5) + 1] & 201326592) != 0) {
                            z = true;
                            break;
                        }
                        iP += p(iP);
                    }
                }
                if (AbstractC2438vw.j(iO, this.b) != z) {
                    int[] iArr = this.b;
                    int i = (iO * 5) + 1;
                    if (z) {
                        iArr[i] = iArr[i] | 67108864;
                    } else {
                        iArr[i] = iArr[i] & (-67108865);
                    }
                    int iY = y(iC, iArr);
                    if (iY >= 0) {
                        q1.n(iY);
                    }
                }
            }
        }
    }
}
