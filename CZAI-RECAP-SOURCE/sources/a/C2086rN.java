package a;

import java.util.Arrays;

/* JADX INFO: renamed from: a.rN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2086rN {
    public int b;
    public int d;
    public int f;
    public int g;
    public int h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC2009qN[] f2442a = new AbstractC2009qN[16];
    public int[] c = new int[16];
    public Object[] e = new Object[16];

    public static final int a(C2086rN c2086rN, int i) {
        c2086rN.getClass();
        if (i == 0) {
            return 0;
        }
        return (-1) >>> (32 - i);
    }

    public final void b() {
        this.b = 0;
        this.d = 0;
        AbstractC1060e9.E0(this.e, 0, this.f, null);
        this.f = 0;
    }

    public final void c(J8 j8, K20 k20, C2267th c2267th) {
        C2086rN c2086rN;
        int i;
        if (e()) {
            C0239He c0239He = new C0239He(this);
            do {
                c2086rN = (C2086rN) c0239He.e;
                AbstractC2009qN abstractC2009qN = c2086rN.f2442a[c0239He.b];
                AbstractC0155Dy.r(abstractC2009qN);
                abstractC2009qN.a(c0239He, j8, k20, c2267th);
                int i2 = c0239He.b;
                if (i2 >= c2086rN.b) {
                    break;
                }
                AbstractC2009qN abstractC2009qN2 = c2086rN.f2442a[i2];
                AbstractC0155Dy.r(abstractC2009qN2);
                c0239He.c += abstractC2009qN2.f2390a;
                c0239He.d += abstractC2009qN2.b;
                i = c0239He.b + 1;
                c0239He.b = i;
            } while (i < c2086rN.b);
        }
        b();
    }

    public final boolean d() {
        return this.b == 0;
    }

    public final boolean e() {
        return this.b != 0;
    }

    public final AbstractC2009qN f() {
        AbstractC2009qN abstractC2009qN = this.f2442a[this.b - 1];
        AbstractC0155Dy.r(abstractC2009qN);
        return abstractC2009qN;
    }

    public final void g(AbstractC2009qN abstractC2009qN) {
        int i = abstractC2009qN.f2390a;
        int i2 = abstractC2009qN.b;
        if (i == 0 && i2 == 0) {
            h(abstractC2009qN);
            return;
        }
        throw new IllegalArgumentException(("Cannot push " + abstractC2009qN + " without arguments because it expects " + i + " ints and " + i2 + " objects.").toString());
    }

    public final void h(AbstractC2009qN abstractC2009qN) {
        this.g = 0;
        this.h = 0;
        int i = this.b;
        AbstractC2009qN[] abstractC2009qNArr = this.f2442a;
        if (i == abstractC2009qNArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(abstractC2009qNArr, i + (i > 1024 ? 1024 : i));
            AbstractC0155Dy.t(objArrCopyOf, "copyOf(this, newSize)");
            this.f2442a = (AbstractC2009qN[]) objArrCopyOf;
        }
        int i2 = this.d + abstractC2009qN.f2390a;
        int[] iArr = this.c;
        int length = iArr.length;
        if (i2 > length) {
            int i3 = length + (length > 1024 ? 1024 : length);
            if (i3 >= i2) {
                i2 = i3;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i2);
            AbstractC0155Dy.t(iArrCopyOf, "copyOf(this, newSize)");
            this.c = iArrCopyOf;
        }
        int i4 = this.f;
        int i5 = abstractC2009qN.b;
        int i6 = i4 + i5;
        Object[] objArr = this.e;
        int length2 = objArr.length;
        if (i6 > length2) {
            int i7 = length2 + (length2 <= 1024 ? length2 : 1024);
            if (i7 >= i6) {
                i6 = i7;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i6);
            AbstractC0155Dy.t(objArrCopyOf2, "copyOf(this, newSize)");
            this.e = objArrCopyOf2;
        }
        AbstractC2009qN[] abstractC2009qNArr2 = this.f2442a;
        int i8 = this.b;
        this.b = i8 + 1;
        abstractC2009qNArr2[i8] = abstractC2009qN;
        this.d += abstractC2009qN.f2390a;
        this.f += i5;
    }
}
