package a;

import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: renamed from: a.Mc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0366Mc implements Iterable, Serializable {
    public static final C0315Kc b = new C0315Kc(AbstractC1973py.b);
    public static final InterfaceC0263Ic c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f773a;

    static {
        c = AbstractC1750n4.a() ? new Md0(14) : new Md0(12);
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

    public static C0315Kc g(int i, int i2, byte[] bArr) {
        f(i, i + i2, bArr.length);
        return new C0315Kc(c.b(i, i2, bArr));
    }

    public abstract byte e(int i);

    public abstract void h(int i, byte[] bArr);

    public final int hashCode() {
        int i = this.f773a;
        if (i == 0) {
            int size = size();
            C0315Kc c0315Kc = (C0315Kc) this;
            int iL = c0315Kc.l();
            int i2 = size;
            for (int i3 = iL; i3 < iL + size; i3++) {
                i2 = (i2 * 31) + c0315Kc.d[i3];
            }
            i = i2 == 0 ? 1 : i2;
            this.f773a = i;
        }
        return i;
    }

    public abstract byte i(int i);

    public final byte[] j() {
        int size = size();
        if (size == 0) {
            return AbstractC1973py.b;
        }
        byte[] bArr = new byte[size];
        h(size, bArr);
        return bArr;
    }

    public abstract int size();

    public final String toString() {
        C0315Kc c0211Gc;
        String string;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            string = AbstractC2205sx.K(this);
        } else {
            StringBuilder sb = new StringBuilder();
            C0315Kc c0315Kc = (C0315Kc) this;
            int iF = f(0, 47, c0315Kc.size());
            if (iF == 0) {
                c0211Gc = b;
            } else {
                c0211Gc = new C0211Gc(c0315Kc.d, c0315Kc.l(), iF);
            }
            sb.append(AbstractC2205sx.K(c0211Gc));
            sb.append("...");
            string = sb.toString();
        }
        return AbstractC2146s70.m(AbstractC1324hb.m("<ByteString@", size, hexString, " size=", " contents=\""), string, "\">");
    }
}
