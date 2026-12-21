package a;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: a.Ke, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0317Ke extends BG {
    public static final Logger D = Logger.getLogger(C0317Ke.class.getName());
    public static final boolean E = Sb0.e;
    public final int A;
    public int B;
    public final OutputStream C;
    public Q1 y;
    public final byte[] z;

    public C0317Ke(OutputStream outputStream, int i) {
        if (i < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int iMax = Math.max(i, 20);
        this.z = new byte[iMax];
        this.A = iMax;
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.C = outputStream;
    }

    public static int T0(int i) {
        return l1(i) + 1;
    }

    public static int U0(int i, C0341Lc c0341Lc) {
        return V0(c0341Lc) + l1(i);
    }

    public static int V0(C0341Lc c0341Lc) {
        int size = c0341Lc.size();
        return n1(size) + size;
    }

    public static int W0(int i) {
        return l1(i) + 8;
    }

    public static int X0(int i, int i2) {
        return d1(i2) + l1(i);
    }

    public static int Y0(int i) {
        return l1(i) + 4;
    }

    public static int Z0(int i) {
        return l1(i) + 8;
    }

    public static int a1(int i) {
        return l1(i) + 4;
    }

    public static int b1(int i, AbstractC1820o0 abstractC1820o0, FY fy) {
        return abstractC1820o0.b(fy) + (l1(i) * 2);
    }

    public static int c1(int i, int i2) {
        return d1(i2) + l1(i);
    }

    public static int d1(int i) {
        if (i >= 0) {
            return n1(i);
        }
        return 10;
    }

    public static int e1(int i, long j) {
        return p1(j) + l1(i);
    }

    public static int f1(int i) {
        return l1(i) + 4;
    }

    public static int g1(int i) {
        return l1(i) + 8;
    }

    public static int h1(int i, int i2) {
        return n1((i2 >> 31) ^ (i2 << 1)) + l1(i);
    }

    public static int i1(int i, long j) {
        return p1((j >> 63) ^ (j << 1)) + l1(i);
    }

    public static int j1(int i, String str) {
        return k1(str) + l1(i);
    }

    public static int k1(String str) {
        int length;
        try {
            length = AbstractC1093ec0.b(str);
        } catch (C0937cc0 unused) {
            length = str.getBytes(AbstractC2051qy.f2419a).length;
        }
        return n1(length) + length;
    }

    public static int l1(int i) {
        return n1(i << 3);
    }

    public static int m1(int i, int i2) {
        return n1(i2) + l1(i);
    }

    public static int n1(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int o1(int i, long j) {
        return p1(j) + l1(i);
    }

    public static int p1(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public final void A1(int i) {
        r1(4);
        O0(i);
    }

    public final void B1(int i, long j) {
        r1(18);
        Q0(i, 1);
        P0(j);
    }

    public final void C1(long j) {
        r1(8);
        P0(j);
    }

    public final void D1(int i, int i2) {
        r1(20);
        Q0(i, 0);
        if (i2 >= 0) {
            R0(i2);
        } else {
            S0(i2);
        }
    }

    public final void E1(int i) {
        if (i >= 0) {
            L1(i);
        } else {
            N1(i);
        }
    }

    public final void F1(int i, AbstractC1820o0 abstractC1820o0, FY fy) {
        J1(i, 2);
        L1(abstractC1820o0.b(fy));
        fy.h(abstractC1820o0, this.y);
    }

    public final void G1(AbstractC1820o0 abstractC1820o0) {
        L1(((AbstractC2748zu) abstractC1820o0).b(null));
        abstractC1820o0.c(this);
    }

    public final void H1(int i, String str) throws IOException {
        J1(i, 2);
        I1(str);
    }

    public final void I1(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iN1 = n1(length);
            int i = iN1 + length;
            int i2 = this.A;
            if (i > i2) {
                byte[] bArr = new byte[length];
                int iB = AbstractC1093ec0.f1776a.b(str, bArr, 0, length);
                L1(iB);
                u1(bArr, 0, iB);
                return;
            }
            if (i > i2 - this.B) {
                q1();
            }
            int iN2 = n1(str.length());
            int i3 = this.B;
            byte[] bArr2 = this.z;
            try {
                try {
                    if (iN2 == iN1) {
                        int i4 = i3 + iN2;
                        this.B = i4;
                        int iB2 = AbstractC1093ec0.f1776a.b(str, bArr2, i4, i2 - i4);
                        this.B = i3;
                        R0((iB2 - i3) - iN2);
                        this.B = iB2;
                    } else {
                        int iB3 = AbstractC1093ec0.b(str);
                        R0(iB3);
                        this.B = AbstractC1093ec0.f1776a.b(str, bArr2, this.B, iB3);
                    }
                } catch (C0937cc0 e) {
                    this.B = i3;
                    throw e;
                }
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw new C0291Je(e2);
            }
        } catch (C0937cc0 e3) {
            s1(str, e3);
        }
    }

    public final void J1(int i, int i2) {
        L1((i << 3) | i2);
    }

    public final void K1(int i, int i2) {
        r1(20);
        Q0(i, 0);
        R0(i2);
    }

    public final void L1(int i) {
        r1(5);
        R0(i);
    }

    public final void M1(int i, long j) {
        r1(20);
        Q0(i, 0);
        S0(j);
    }

    @Override // a.BG
    public final void N0(int i, int i2, byte[] bArr) throws IOException {
        u1(bArr, i, i2);
    }

    public final void N1(long j) {
        r1(10);
        S0(j);
    }

    public final void O0(int i) {
        int i2 = this.B;
        int i3 = i2 + 1;
        this.B = i3;
        byte[] bArr = this.z;
        bArr[i2] = (byte) (i & 255);
        int i4 = i2 + 2;
        this.B = i4;
        bArr[i3] = (byte) ((i >> 8) & 255);
        int i5 = i2 + 3;
        this.B = i5;
        bArr[i4] = (byte) ((i >> 16) & 255);
        this.B = i2 + 4;
        bArr[i5] = (byte) ((i >> 24) & 255);
    }

    public final void P0(long j) {
        int i = this.B;
        int i2 = i + 1;
        this.B = i2;
        byte[] bArr = this.z;
        bArr[i] = (byte) (j & 255);
        int i3 = i + 2;
        this.B = i3;
        bArr[i2] = (byte) ((j >> 8) & 255);
        int i4 = i + 3;
        this.B = i4;
        bArr[i3] = (byte) ((j >> 16) & 255);
        int i5 = i + 4;
        this.B = i5;
        bArr[i4] = (byte) (255 & (j >> 24));
        int i6 = i + 5;
        this.B = i6;
        bArr[i5] = (byte) (((int) (j >> 32)) & 255);
        int i7 = i + 6;
        this.B = i7;
        bArr[i6] = (byte) (((int) (j >> 40)) & 255);
        int i8 = i + 7;
        this.B = i8;
        bArr[i7] = (byte) (((int) (j >> 48)) & 255);
        this.B = i + 8;
        bArr[i8] = (byte) (((int) (j >> 56)) & 255);
    }

    public final void Q0(int i, int i2) {
        R0((i << 3) | i2);
    }

    public final void R0(int i) {
        boolean z = E;
        byte[] bArr = this.z;
        if (z) {
            while ((i & (-128)) != 0) {
                int i2 = this.B;
                this.B = i2 + 1;
                Sb0.n(bArr, i2, (byte) ((i & 127) | 128));
                i >>>= 7;
            }
            int i3 = this.B;
            this.B = i3 + 1;
            Sb0.n(bArr, i3, (byte) i);
            return;
        }
        while ((i & (-128)) != 0) {
            int i4 = this.B;
            this.B = i4 + 1;
            bArr[i4] = (byte) ((i & 127) | 128);
            i >>>= 7;
        }
        int i5 = this.B;
        this.B = i5 + 1;
        bArr[i5] = (byte) i;
    }

    public final void S0(long j) {
        boolean z = E;
        byte[] bArr = this.z;
        if (z) {
            while ((j & (-128)) != 0) {
                int i = this.B;
                this.B = i + 1;
                Sb0.n(bArr, i, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            int i2 = this.B;
            this.B = i2 + 1;
            Sb0.n(bArr, i2, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            int i3 = this.B;
            this.B = i3 + 1;
            bArr[i3] = (byte) ((((int) j) & 127) | 128);
            j >>>= 7;
        }
        int i4 = this.B;
        this.B = i4 + 1;
        bArr[i4] = (byte) j;
    }

    public final void q1() {
        this.C.write(this.z, 0, this.B);
        this.B = 0;
    }

    public final void r1(int i) {
        if (this.A - this.B < i) {
            q1();
        }
    }

    public final void s1(String str, C0937cc0 c0937cc0) throws C0291Je {
        D.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) c0937cc0);
        byte[] bytes = str.getBytes(AbstractC2051qy.f2419a);
        try {
            L1(bytes.length);
            N0(0, bytes.length, bytes);
        } catch (IndexOutOfBoundsException e) {
            throw new C0291Je(e);
        }
    }

    public final void t1(byte b) {
        if (this.B == this.A) {
            q1();
        }
        int i = this.B;
        this.B = i + 1;
        this.z[i] = b;
    }

    public final void u1(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.B;
        int i4 = this.A;
        int i5 = i4 - i3;
        byte[] bArr2 = this.z;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.B += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.B = i4;
        q1();
        if (i7 > i4) {
            this.C.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.B = i7;
        }
    }

    public final void v1(int i, boolean z) {
        r1(11);
        Q0(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i2 = this.B;
        this.B = i2 + 1;
        this.z[i2] = b;
    }

    public final void w1(int i, byte[] bArr) throws IOException {
        L1(i);
        u1(bArr, 0, i);
    }

    public final void x1(int i, C0341Lc c0341Lc) throws IOException {
        J1(i, 2);
        y1(c0341Lc);
    }

    public final void y1(C0341Lc c0341Lc) throws IOException {
        L1(c0341Lc.size());
        N0(c0341Lc.i(), c0341Lc.size(), c0341Lc.b);
    }

    public final void z1(int i, int i2) {
        r1(14);
        Q0(i, 5);
        O0(i2);
    }
}
