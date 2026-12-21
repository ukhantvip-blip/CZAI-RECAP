package a;

/* JADX INFO: renamed from: a.Eo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0171Eo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2244tP f364a;
    public int b;
    public int c;
    public int d;
    public int e;

    public C0171Eo(Y7 y7, long j) {
        String str = y7.f1428a;
        C2244tP c2244tP = new C2244tP();
        c2244tP.d = str;
        c2244tP.b = -1;
        c2244tP.c = -1;
        this.f364a = c2244tP;
        this.b = N80.e(j);
        this.c = N80.d(j);
        this.d = -1;
        this.e = -1;
        int iE = N80.e(j);
        int iD = N80.d(j);
        String str2 = y7.f1428a;
        if (iE < 0 || iE > str2.length()) {
            StringBuilder sbM = AbstractC0329Kq.m(iE, "start (", ") offset is outside of text region ");
            sbM.append(str2.length());
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        if (iD < 0 || iD > str2.length()) {
            StringBuilder sbM2 = AbstractC0329Kq.m(iD, "end (", ") offset is outside of text region ");
            sbM2.append(str2.length());
            throw new IndexOutOfBoundsException(sbM2.toString());
        }
        if (iE > iD) {
            throw new IllegalArgumentException(LM.g(iE, iD, "Do not set reversed range: ", " > "));
        }
    }

    public final void a(int i, int i2) {
        long j = AbstractC0569Tx.j(i, i2);
        this.f364a.g(i, i2, "");
        long jG = AbstractC0925cT.G(AbstractC0569Tx.j(this.b, this.c), j);
        h(N80.e(jG));
        g(N80.d(jG));
        int i3 = this.d;
        if (i3 != -1) {
            long jG2 = AbstractC0925cT.G(AbstractC0569Tx.j(i3, this.e), j);
            if (N80.b(jG2)) {
                this.d = -1;
                this.e = -1;
            } else {
                this.d = N80.e(jG2);
                this.e = N80.d(jG2);
            }
        }
    }

    public final char b(int i) {
        C2244tP c2244tP = this.f364a;
        C0239He c0239He = (C0239He) c2244tP.e;
        if (c0239He != null && i >= c2244tP.b) {
            int iD = c0239He.b - c0239He.d();
            int i2 = c2244tP.b;
            if (i >= iD + i2) {
                return ((String) c2244tP.d).charAt(i - ((iD - c2244tP.c) + i2));
            }
            int i3 = i - i2;
            int i4 = c0239He.c;
            return i3 < i4 ? ((char[]) c0239He.e)[i3] : ((char[]) c0239He.e)[(i3 - i4) + c0239He.d];
        }
        return ((String) c2244tP.d).charAt(i);
    }

    public final N80 c() {
        int i = this.d;
        if (i != -1) {
            return new N80(AbstractC0569Tx.j(i, this.e));
        }
        return null;
    }

    public final void d(int i, int i2, String str) {
        C2244tP c2244tP = this.f364a;
        if (i < 0 || i > c2244tP.b()) {
            StringBuilder sbM = AbstractC0329Kq.m(i, "start (", ") offset is outside of text region ");
            sbM.append(c2244tP.b());
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        if (i2 < 0 || i2 > c2244tP.b()) {
            StringBuilder sbM2 = AbstractC0329Kq.m(i2, "end (", ") offset is outside of text region ");
            sbM2.append(c2244tP.b());
            throw new IndexOutOfBoundsException(sbM2.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(LM.g(i, i2, "Do not set reversed range: ", " > "));
        }
        c2244tP.g(i, i2, str);
        h(str.length() + i);
        g(str.length() + i);
        this.d = -1;
        this.e = -1;
    }

    public final void e(int i, int i2) {
        C2244tP c2244tP = this.f364a;
        if (i < 0 || i > c2244tP.b()) {
            StringBuilder sbM = AbstractC0329Kq.m(i, "start (", ") offset is outside of text region ");
            sbM.append(c2244tP.b());
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        if (i2 < 0 || i2 > c2244tP.b()) {
            StringBuilder sbM2 = AbstractC0329Kq.m(i2, "end (", ") offset is outside of text region ");
            sbM2.append(c2244tP.b());
            throw new IndexOutOfBoundsException(sbM2.toString());
        }
        if (i >= i2) {
            throw new IllegalArgumentException(LM.g(i, i2, "Do not set reversed or empty range: ", " > "));
        }
        this.d = i;
        this.e = i2;
    }

    public final void f(int i, int i2) {
        C2244tP c2244tP = this.f364a;
        if (i < 0 || i > c2244tP.b()) {
            StringBuilder sbM = AbstractC0329Kq.m(i, "start (", ") offset is outside of text region ");
            sbM.append(c2244tP.b());
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        if (i2 < 0 || i2 > c2244tP.b()) {
            StringBuilder sbM2 = AbstractC0329Kq.m(i2, "end (", ") offset is outside of text region ");
            sbM2.append(c2244tP.b());
            throw new IndexOutOfBoundsException(sbM2.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(LM.g(i, i2, "Do not set reversed range: ", " > "));
        }
        h(i);
        g(i2);
    }

    public final void g(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(LM.h(i, "Cannot set selectionEnd to a negative value: ").toString());
        }
        this.c = i;
    }

    public final void h(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(LM.h(i, "Cannot set selectionStart to a negative value: ").toString());
        }
        this.b = i;
    }

    public final String toString() {
        return this.f364a.toString();
    }
}
