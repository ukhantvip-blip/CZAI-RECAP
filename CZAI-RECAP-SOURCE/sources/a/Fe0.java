package a;

/* JADX INFO: loaded from: classes.dex */
public abstract class Fe0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ne0 f417a;
    public C0284Ix[] b;

    public Fe0() {
        this(new Ne0());
    }

    public final void a() {
        C0284Ix[] c0284IxArr = this.b;
        if (c0284IxArr != null) {
            C0284Ix c0284IxF = c0284IxArr[0];
            C0284Ix c0284IxF2 = c0284IxArr[1];
            Ne0 ne0 = this.f417a;
            if (c0284IxF2 == null) {
                c0284IxF2 = ne0.f830a.f(2);
            }
            if (c0284IxF == null) {
                c0284IxF = ne0.f830a.f(1);
            }
            g(C0284Ix.a(c0284IxF, c0284IxF2));
            C0284Ix c0284Ix = this.b[4];
            if (c0284Ix != null) {
                f(c0284Ix);
            }
            C0284Ix c0284Ix2 = this.b[5];
            if (c0284Ix2 != null) {
                d(c0284Ix2);
            }
            C0284Ix c0284Ix3 = this.b[6];
            if (c0284Ix3 != null) {
                h(c0284Ix3);
            }
        }
    }

    public abstract Ne0 b();

    public void c(int i, C0284Ix c0284Ix) {
        char c;
        if (this.b == null) {
            this.b = new C0284Ix[9];
        }
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((i & i2) != 0) {
                C0284Ix[] c0284IxArr = this.b;
                if (i2 != 1) {
                    c = 2;
                    if (i2 == 2) {
                        c = 1;
                    } else if (i2 != 4) {
                        c = '\b';
                        if (i2 == 8) {
                            c = 3;
                        } else if (i2 == 16) {
                            c = 4;
                        } else if (i2 == 32) {
                            c = 5;
                        } else if (i2 == 64) {
                            c = 6;
                        } else if (i2 == 128) {
                            c = 7;
                        } else if (i2 != 256) {
                            throw new IllegalArgumentException(LM.h(i2, "type needs to be >= FIRST and <= LAST, type="));
                        }
                    }
                } else {
                    c = 0;
                }
                c0284IxArr[c] = c0284Ix;
            }
        }
    }

    public void d(C0284Ix c0284Ix) {
    }

    public abstract void e(C0284Ix c0284Ix);

    public void f(C0284Ix c0284Ix) {
    }

    public abstract void g(C0284Ix c0284Ix);

    public void h(C0284Ix c0284Ix) {
    }

    public Fe0(Ne0 ne0) {
        this.f417a = ne0;
    }
}
