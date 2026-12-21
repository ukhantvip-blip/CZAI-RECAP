package a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: a.e9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1060e9 extends Cf0 {
    public static byte[] A0(byte[] bArr, int i, int i2) {
        AbstractC0155Dy.u(bArr, "<this>");
        Cf0.z(i2, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
        AbstractC0155Dy.t(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    public static int[] B0(int[] iArr, int i, int i2) {
        AbstractC0155Dy.u(iArr, "<this>");
        Cf0.z(i2, iArr.length);
        int[] iArrCopyOfRange = Arrays.copyOfRange(iArr, i, i2);
        AbstractC0155Dy.t(iArrCopyOfRange, "copyOfRange(...)");
        return iArrCopyOfRange;
    }

    public static Object[] C0(Object[] objArr, int i, int i2) {
        AbstractC0155Dy.u(objArr, "<this>");
        Cf0.z(i2, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i, i2);
        AbstractC0155Dy.t(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    public static short[] D0(short[] sArr, int i, int i2) {
        AbstractC0155Dy.u(sArr, "<this>");
        Cf0.z(i2, sArr.length);
        short[] sArrCopyOfRange = Arrays.copyOfRange(sArr, i, i2);
        AbstractC0155Dy.t(sArrCopyOfRange, "copyOfRange(...)");
        return sArrCopyOfRange;
    }

    public static void E0(Object[] objArr, int i, int i2, Object obj) {
        AbstractC0155Dy.u(objArr, "<this>");
        Arrays.fill(objArr, i, i2, obj);
    }

    public static void F0(long[] jArr) {
        int length = jArr.length;
        AbstractC0155Dy.u(jArr, "<this>");
        Arrays.fill(jArr, 0, length, -9187201950435737472L);
    }

    public static Object H0(Object[] objArr) {
        AbstractC0155Dy.u(objArr, "<this>");
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    public static C1039dy I0(int[] iArr) {
        return new C1039dy(0, iArr.length - 1, 1);
    }

    public static Object J0(Object[] objArr, int i) {
        AbstractC0155Dy.u(objArr, "<this>");
        if (i < 0 || i >= objArr.length) {
            return null;
        }
        return objArr[i];
    }

    public static int K0(Object[] objArr, Object obj) {
        AbstractC0155Dy.u(objArr, "<this>");
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static String L0(byte[] bArr, String str, String str2, String str3, InterfaceC0721Zt interfaceC0721Zt, int i) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            str3 = "";
        }
        if ((i & 32) != 0) {
            interfaceC0721Zt = null;
        }
        AbstractC0155Dy.u(bArr, "<this>");
        AbstractC0155Dy.u(str2, "prefix");
        AbstractC0155Dy.u(str3, "postfix");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        int i2 = 0;
        for (byte b : bArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            if (interfaceC0721Zt != null) {
                sb.append((CharSequence) interfaceC0721Zt.invoke(Byte.valueOf(b)));
            } else {
                sb.append((CharSequence) String.valueOf((int) b));
            }
        }
        sb.append((CharSequence) str3);
        String string = sb.toString();
        AbstractC0155Dy.t(string, "toString(...)");
        return string;
    }

    public static String M0(Object[] objArr, String str, String str2, String str3, InterfaceC0721Zt interfaceC0721Zt, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            str3 = "";
        }
        if ((i & 32) != 0) {
            interfaceC0721Zt = null;
        }
        AbstractC0155Dy.u(objArr, "<this>");
        AbstractC0155Dy.u(str, "separator");
        AbstractC0155Dy.u(str2, "prefix");
        AbstractC0155Dy.u(str3, "postfix");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        int i2 = 0;
        for (Object obj : objArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            AbstractC2438vw.z(sb, obj, interfaceC0721Zt);
        }
        sb.append((CharSequence) str3);
        String string = sb.toString();
        AbstractC0155Dy.t(string, "toString(...)");
        return string;
    }

    public static long N0(long[] jArr) {
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        long j = jArr[0];
        int i = 1;
        int length = jArr.length - 1;
        if (1 <= length) {
            while (true) {
                long j2 = jArr[i];
                if (j > j2) {
                    j = j2;
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return j;
    }

    public static byte[] O0(byte[] bArr, byte[] bArr2) {
        AbstractC0155Dy.u(bArr2, "elements");
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, bArrCopyOf, length, length2);
        AbstractC0155Dy.r(bArrCopyOf);
        return bArrCopyOf;
    }

    public static int[] P0(int[] iArr, int[] iArr2) {
        AbstractC0155Dy.u(iArr, "<this>");
        AbstractC0155Dy.u(iArr2, "elements");
        int length = iArr.length;
        int length2 = iArr2.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + length2);
        System.arraycopy(iArr2, 0, iArrCopyOf, length, length2);
        AbstractC0155Dy.r(iArrCopyOf);
        return iArrCopyOf;
    }

    public static char Q0(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static List R0(Object[] objArr, Comparator comparator) {
        if (objArr.length != 0) {
            objArr = Arrays.copyOf(objArr, objArr.length);
            AbstractC0155Dy.t(objArr, "copyOf(...)");
            if (objArr.length > 1) {
                Arrays.sort(objArr, comparator);
            }
        }
        return o0(objArr);
    }

    public static long S0(long[] jArr) {
        AbstractC0155Dy.u(jArr, "<this>");
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        return j;
    }

    public static List T0(Object[] objArr, int i) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC2146s70.h(i, "Requested element count ", " is less than zero.").toString());
        }
        if (i == 0) {
            return C1186fp.f1835a;
        }
        if (i >= objArr.length) {
            return V0(objArr);
        }
        if (i == 1) {
            return Ua0.P(objArr[0]);
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (Object obj : objArr) {
            arrayList.add(obj);
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    public static List U0(float[] fArr) {
        AbstractC0155Dy.u(fArr, "<this>");
        int length = fArr.length;
        if (length == 0) {
            return C1186fp.f1835a;
        }
        if (length == 1) {
            return Ua0.P(Float.valueOf(fArr[0]));
        }
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f : fArr) {
            arrayList.add(Float.valueOf(f));
        }
        return arrayList;
    }

    public static List V0(Object[] objArr) {
        AbstractC0155Dy.u(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? new ArrayList(new T8(objArr, false)) : Ua0.P(objArr[0]);
        }
        return C1186fp.f1835a;
    }

    public static ArrayList W0(int[] iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static List o0(Object[] objArr) {
        AbstractC0155Dy.u(objArr, "<this>");
        List listAsList = Arrays.asList(objArr);
        AbstractC0155Dy.t(listAsList, "asList(...)");
        return listAsList;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0010 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:? A[RETURN, SYNTHETIC] */
    public static boolean p0(char[] cArr, char c) {
        int length = cArr.length;
        int i = 0;
        while (i < length) {
            if (c == cArr[i]) {
                if (i >= 0) {
                    return true;
                }
                return false;
            }
            i++;
        }
        i = -1;
        if (i >= 0) {
            return true;
        }
        return false;
    }

    public static void q0(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        AbstractC0155Dy.u(iArr, "<this>");
        AbstractC0155Dy.u(iArr2, "destination");
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
    }

    public static void r0(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        AbstractC0155Dy.u(objArr, "<this>");
        AbstractC0155Dy.u(objArr2, "destination");
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }

    public static void s0(int i, byte[] bArr, int i2, byte[] bArr2, int i3) {
        AbstractC0155Dy.u(bArr, "<this>");
        AbstractC0155Dy.u(bArr2, "destination");
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
    }

    public static void t0(char[] cArr, char[] cArr2, int i, int i2, int i3) {
        AbstractC0155Dy.u(cArr, "<this>");
        AbstractC0155Dy.u(cArr2, "destination");
        System.arraycopy(cArr, i2, cArr2, i, i3 - i2);
    }

    public static void u0(short[] sArr, int i, int i2, short[] sArr2, int i3) {
        AbstractC0155Dy.u(sArr, "<this>");
        AbstractC0155Dy.u(sArr2, "destination");
        System.arraycopy(sArr, i2, sArr2, i, i3 - i2);
    }

    public static /* synthetic */ void v0(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = iArr.length;
        }
        q0(i, 0, i2, iArr, iArr2);
    }

    public static /* synthetic */ void w0(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = objArr.length;
        }
        r0(0, i, i2, objArr, objArr2);
    }

    public static /* synthetic */ void x0(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length;
        }
        s0(i, bArr, i2, bArr2, i3);
    }

    public static void y0(float[] fArr, int i, float[] fArr2, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = fArr.length;
        }
        AbstractC0155Dy.u(fArr, "<this>");
        System.arraycopy(fArr, 0, fArr2, i, i2);
    }

    public static /* synthetic */ void z0(short[] sArr, short[] sArr2, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        u0(sArr, i, 0, sArr2, sArr.length);
    }
}
