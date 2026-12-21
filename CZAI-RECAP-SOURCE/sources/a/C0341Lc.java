package a;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: a.Lc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0341Lc implements Iterable, Serializable {
    public static final C0341Lc c = new C0341Lc(AbstractC2051qy.b);
    public static final InterfaceC0289Jc d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f720a = 0;
    public final byte[] b;

    static {
        d = AbstractC1828o4.a() ? new Md0(15) : new Md0(13);
    }

    public C0341Lc(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int f(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException(AbstractC2146s70.h(i, "Beginning index: ", " < 0"));
        }
        if (i2 < i) {
            throw new IndexOutOfBoundsException(LM.g(i, i2, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(LM.g(i2, i3, "End index: ", " >= "));
    }

    public static C0341Lc g(int i, int i2, byte[] bArr) {
        f(i, i + i2, bArr.length);
        return new C0341Lc(d.b(i, i2, bArr));
    }

    public byte e(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0341Lc) || size() != ((C0341Lc) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C0341Lc)) {
            return obj.equals(this);
        }
        C0341Lc c0341Lc = (C0341Lc) obj;
        int i = this.f720a;
        int i2 = c0341Lc.f720a;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > c0341Lc.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c0341Lc.size()) {
            StringBuilder sbM = AbstractC0329Kq.m(size, "Ran off end of other: 0, ", ", ");
            sbM.append(c0341Lc.size());
            throw new IllegalArgumentException(sbM.toString());
        }
        int i3 = i() + size;
        int i4 = i();
        int i5 = c0341Lc.i();
        while (i4 < i3) {
            if (this.b[i4] != c0341Lc.b[i5]) {
                return false;
            }
            i4++;
            i5++;
        }
        return true;
    }

    public void h(int i, byte[] bArr) {
        System.arraycopy(this.b, 0, bArr, 0, i);
    }

    public final int hashCode() {
        int i = this.f720a;
        if (i == 0) {
            int size = size();
            int i2 = i();
            int i3 = size;
            for (int i4 = i2; i4 < i2 + size; i4++) {
                i3 = (i3 * 31) + this.b[i4];
            }
            i = i3 == 0 ? 1 : i3;
            this.f720a = i;
        }
        return i;
    }

    public int i() {
        return 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0185Fc(this);
    }

    public byte j(int i) {
        return this.b[i];
    }

    public int size() {
        return this.b.length;
    }

    public final String toString() {
        C0341Lc c0237Hc;
        String string;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            string = AbstractC2439vx.q(this);
        } else {
            StringBuilder sb = new StringBuilder();
            int iF = f(0, 47, size());
            if (iF == 0) {
                c0237Hc = c;
            } else {
                c0237Hc = new C0237Hc(this.b, i(), iF);
            }
            sb.append(AbstractC2439vx.q(c0237Hc));
            sb.append("...");
            string = sb.toString();
        }
        return AbstractC2146s70.m(AbstractC1324hb.m("<ByteString@", size, hexString, " size=", " contents=\""), string, "\">");
    }
}
