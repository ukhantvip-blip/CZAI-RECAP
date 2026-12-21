package a;

/* JADX INFO: renamed from: a.u50, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2298u50 extends AbstractC2220t50 {
    public static Integer B0(int i, String str) {
        boolean z;
        int i2;
        int i3;
        AbstractC0155Dy.u(str, "<this>");
        AbstractC0129Cy.k(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i4 = 0;
        char cCharAt = str.charAt(0);
        int iX = AbstractC0155Dy.x(cCharAt, 48);
        int i5 = androidx.media3.common.C.RATE_UNSET_INT;
        if (iX < 0) {
            i2 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i5 = Integer.MIN_VALUE;
                z = true;
            }
        } else {
            z = false;
            i2 = 0;
        }
        int i6 = -59652323;
        while (i2 < length) {
            int iDigit = Character.digit((int) str.charAt(i2), i);
            if (iDigit < 0) {
                return null;
            }
            if ((i4 < i6 && (i6 != -59652323 || i4 < (i6 = i5 / i))) || (i3 = i4 * i) < i5 + iDigit) {
                return null;
            }
            i4 = i3 - iDigit;
            i2++;
        }
        return z ? Integer.valueOf(i4) : Integer.valueOf(-i4);
    }

    public static Integer C0(String str) {
        AbstractC0155Dy.u(str, "<this>");
        return B0(10, str);
    }

    public static Long D0(String str) {
        boolean z;
        AbstractC0155Dy.u(str, "<this>");
        AbstractC0129Cy.k(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i = 0;
        char cCharAt = str.charAt(0);
        int iX = AbstractC0155Dy.x(cCharAt, 48);
        long j = androidx.media3.common.C.TIME_UNSET;
        if (iX < 0) {
            z = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z = false;
                i = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j = Long.MIN_VALUE;
                i = 1;
            }
        } else {
            z = false;
        }
        long j2 = -256204778801521550L;
        long j3 = 0;
        long j4 = -256204778801521550L;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if (j3 < j4) {
                if (j4 != j2) {
                    return null;
                }
                j4 = j / ((long) 10);
                if (j3 < j4) {
                    return null;
                }
            }
            long j5 = j3 * ((long) 10);
            long j6 = iDigit;
            if (j5 < j + j6) {
                return null;
            }
            j3 = j5 - j6;
            i++;
            j2 = -256204778801521550L;
        }
        return z ? Long.valueOf(j3) : Long.valueOf(-j3);
    }

    public static String q0(char[] cArr, int i, int i2) {
        Q q = V.Companion;
        int length = cArr.length;
        q.getClass();
        if (i < 0 || i2 > length) {
            StringBuilder sbL = AbstractC1324hb.l("startIndex: ", i, ", endIndex: ", i2, ", size: ");
            sbL.append(length);
            throw new IndexOutOfBoundsException(sbL.toString());
        }
        if (i <= i2) {
            return new String(cArr, i, i2 - i);
        }
        throw new IllegalArgumentException(LM.g(i, i2, "startIndex: ", " > endIndex: "));
    }

    public static boolean r0(String str, String str2, boolean z) {
        AbstractC0155Dy.u(str, "<this>");
        AbstractC0155Dy.u(str2, "suffix");
        return !z ? str.endsWith(str2) : u0(str.length() - str2.length(), 0, str2.length(), str, str2, true);
    }

    public static boolean t0(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equalsIgnoreCase(str2);
    }

    public static final boolean u0(int i, int i2, int i3, String str, String str2, boolean z) {
        AbstractC0155Dy.u(str, "<this>");
        AbstractC0155Dy.u(str2, "other");
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static String v0(int i, String str) {
        AbstractC0155Dy.u(str, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i + '.').toString());
        }
        if (i == 0) {
            return "";
        }
        int i2 = 1;
        if (i == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = str.charAt(0);
            char[] cArr = new char[i];
            for (int i3 = 0; i3 < i; i3++) {
                cArr[i3] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(str.length() * i);
        if (1 <= i) {
            while (true) {
                sb.append((CharSequence) str);
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        String string = sb.toString();
        AbstractC0155Dy.r(string);
        return string;
    }

    public static String w0(String str, char c, char c2) {
        AbstractC0155Dy.u(str, "<this>");
        String strReplace = str.replace(c, c2);
        AbstractC0155Dy.t(strReplace, "replace(...)");
        return strReplace;
    }

    public static String x0(String str, String str2, String str3) {
        AbstractC0155Dy.u(str, "<this>");
        AbstractC0155Dy.u(str2, "oldValue");
        AbstractC0155Dy.u(str3, "newValue");
        int iM0 = AbstractC1753n50.M0(0, str, str2, false);
        if (iM0 < 0) {
            return str;
        }
        int length = str2.length();
        int i = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i2 = 0;
        do {
            sb.append((CharSequence) str, i2, iM0);
            sb.append(str3);
            i2 = iM0 + length;
            if (iM0 >= str.length()) {
                break;
            }
            iM0 = AbstractC1753n50.M0(iM0 + i, str, str2, false);
        } while (iM0 > 0);
        sb.append((CharSequence) str, i2, str.length());
        String string = sb.toString();
        AbstractC0155Dy.t(string, "toString(...)");
        return string;
    }

    public static boolean y0(String str, String str2, int i, boolean z) {
        AbstractC0155Dy.u(str, "<this>");
        AbstractC0155Dy.u(str2, "prefix");
        return !z ? str.startsWith(str2, i) : u0(i, 0, str2.length(), str, str2, z);
    }

    public static boolean z0(String str, String str2, boolean z) {
        AbstractC0155Dy.u(str, "<this>");
        AbstractC0155Dy.u(str2, "prefix");
        return !z ? str.startsWith(str2) : u0(0, 0, str2.length(), str, str2, z);
    }
}
