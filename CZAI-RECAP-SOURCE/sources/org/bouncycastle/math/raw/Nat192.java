package org.bouncycastle.math.raw;

import a.J7;
import java.math.BigInteger;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Nat192 {
    private static final long M = 4294967295L;

    public static int add(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & M) + (((long) iArr2[0]) & M);
        iArr3[0] = (int) j;
        long j2 = (((long) iArr[1]) & M) + (((long) iArr2[1]) & M) + (j >>> 32);
        iArr3[1] = (int) j2;
        long j3 = (((long) iArr[2]) & M) + (((long) iArr2[2]) & M) + (j2 >>> 32);
        iArr3[2] = (int) j3;
        long j4 = (((long) iArr[3]) & M) + (((long) iArr2[3]) & M) + (j3 >>> 32);
        iArr3[3] = (int) j4;
        long j5 = (((long) iArr[4]) & M) + (((long) iArr2[4]) & M) + (j4 >>> 32);
        iArr3[4] = (int) j5;
        long j6 = (((long) iArr[5]) & M) + (((long) iArr2[5]) & M) + (j5 >>> 32);
        iArr3[5] = (int) j6;
        return (int) (j6 >>> 32);
    }

    public static int addBothTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & M) + (((long) iArr2[0]) & M) + (((long) iArr3[0]) & M);
        iArr3[0] = (int) j;
        long j2 = (((long) iArr[1]) & M) + (((long) iArr2[1]) & M) + (((long) iArr3[1]) & M) + (j >>> 32);
        iArr3[1] = (int) j2;
        long j3 = (((long) iArr[2]) & M) + (((long) iArr2[2]) & M) + (((long) iArr3[2]) & M) + (j2 >>> 32);
        iArr3[2] = (int) j3;
        long j4 = (((long) iArr[3]) & M) + (((long) iArr2[3]) & M) + (((long) iArr3[3]) & M) + (j3 >>> 32);
        iArr3[3] = (int) j4;
        long j5 = (((long) iArr[4]) & M) + (((long) iArr2[4]) & M) + (((long) iArr3[4]) & M) + (j4 >>> 32);
        iArr3[4] = (int) j5;
        long j6 = (((long) iArr[5]) & M) + (((long) iArr2[5]) & M) + (((long) iArr3[5]) & M) + (j5 >>> 32);
        iArr3[5] = (int) j6;
        return (int) (j6 >>> 32);
    }

    public static int addTo(int[] iArr, int i, int[] iArr2, int i2, int i3) {
        long j = (((long) iArr[i]) & M) + (((long) iArr2[i2]) & M) + (((long) i3) & M);
        iArr2[i2] = (int) j;
        int i4 = i2 + 1;
        long j2 = (((long) iArr[i + 1]) & M) + (((long) iArr2[i4]) & M) + (j >>> 32);
        iArr2[i4] = (int) j2;
        int i5 = i2 + 2;
        long j3 = (((long) iArr[i + 2]) & M) + (((long) iArr2[i5]) & M) + (j2 >>> 32);
        iArr2[i5] = (int) j3;
        int i6 = i2 + 3;
        long j4 = (((long) iArr[i + 3]) & M) + (((long) iArr2[i6]) & M) + (j3 >>> 32);
        iArr2[i6] = (int) j4;
        int i7 = i2 + 4;
        long j5 = (((long) iArr[i + 4]) & M) + (((long) iArr2[i7]) & M) + (j4 >>> 32);
        iArr2[i7] = (int) j5;
        int i8 = i2 + 5;
        long j6 = (((long) iArr[i + 5]) & M) + (M & ((long) iArr2[i8])) + (j5 >>> 32);
        iArr2[i8] = (int) j6;
        return (int) (j6 >>> 32);
    }

    public static int addToEachOther(int[] iArr, int i, int[] iArr2, int i2) {
        long j = (((long) iArr[i]) & M) + (((long) iArr2[i2]) & M);
        int i3 = (int) j;
        iArr[i] = i3;
        iArr2[i2] = i3;
        int i4 = i + 1;
        int i5 = i2 + 1;
        long j2 = (((long) iArr[i4]) & M) + (((long) iArr2[i5]) & M) + (j >>> 32);
        int i6 = (int) j2;
        iArr[i4] = i6;
        iArr2[i5] = i6;
        int i7 = i + 2;
        int i8 = i2 + 2;
        long j3 = (((long) iArr[i7]) & M) + (((long) iArr2[i8]) & M) + (j2 >>> 32);
        int i9 = (int) j3;
        iArr[i7] = i9;
        iArr2[i8] = i9;
        int i10 = i + 3;
        int i11 = i2 + 3;
        long j4 = (((long) iArr[i10]) & M) + (((long) iArr2[i11]) & M) + (j3 >>> 32);
        int i12 = (int) j4;
        iArr[i10] = i12;
        iArr2[i11] = i12;
        int i13 = i + 4;
        int i14 = i2 + 4;
        long j5 = (((long) iArr[i13]) & M) + (((long) iArr2[i14]) & M) + (j4 >>> 32);
        int i15 = (int) j5;
        iArr[i13] = i15;
        iArr2[i14] = i15;
        int i16 = i + 5;
        int i17 = i2 + 5;
        long j6 = (((long) iArr[i16]) & M) + (M & ((long) iArr2[i17])) + (j5 >>> 32);
        int i18 = (int) j6;
        iArr[i16] = i18;
        iArr2[i17] = i18;
        return (int) (j6 >>> 32);
    }

    public static void copy(int[] iArr, int i, int[] iArr2, int i2) {
        iArr2[i2] = iArr[i];
        iArr2[i2 + 1] = iArr[i + 1];
        iArr2[i2 + 2] = iArr[i + 2];
        iArr2[i2 + 3] = iArr[i + 3];
        iArr2[i2 + 4] = iArr[i + 4];
        iArr2[i2 + 5] = iArr[i + 5];
    }

    public static void copy64(long[] jArr, int i, long[] jArr2, int i2) {
        jArr2[i2] = jArr[i];
        jArr2[i2 + 1] = jArr[i + 1];
        jArr2[i2 + 2] = jArr[i + 2];
    }

    public static int[] create() {
        return new int[6];
    }

    public static long[] create64() {
        return new long[3];
    }

    public static int[] createExt() {
        return new int[12];
    }

    public static long[] createExt64() {
        return new long[6];
    }

    public static boolean diff(int[] iArr, int i, int[] iArr2, int i2, int[] iArr3, int i3) {
        boolean zGte = gte(iArr, i, iArr2, i2);
        if (zGte) {
            sub(iArr, i, iArr2, i2, iArr3, i3);
        } else {
            sub(iArr2, i2, iArr, i, iArr3, i3);
        }
        return zGte;
    }

    public static boolean eq(int[] iArr, int[] iArr2) {
        for (int i = 5; i >= 0; i--) {
            if (iArr[i] != iArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static boolean eq64(long[] jArr, long[] jArr2) {
        for (int i = 2; i >= 0; i--) {
            if (jArr[i] != jArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 192) {
            throw new IllegalArgumentException();
        }
        int[] iArrCreate = create();
        for (int i = 0; i < 6; i++) {
            iArrCreate[i] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArrCreate;
    }

    public static long[] fromBigInteger64(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 192) {
            throw new IllegalArgumentException();
        }
        long[] jArrCreate64 = create64();
        for (int i = 0; i < 3; i++) {
            jArrCreate64[i] = bigInteger.longValue();
            bigInteger = bigInteger.shiftRight(64);
        }
        return jArrCreate64;
    }

    public static int getBit(int[] iArr, int i) {
        int i2;
        if (i == 0) {
            i2 = iArr[0];
        } else {
            int i3 = i >> 5;
            if (i3 < 0 || i3 >= 6) {
                return 0;
            }
            i2 = iArr[i3] >>> (i & 31);
        }
        return i2 & 1;
    }

    public static boolean gte(int[] iArr, int i, int[] iArr2, int i2) {
        for (int i3 = 5; i3 >= 0; i3--) {
            int i4 = iArr[i + i3] ^ Integer.MIN_VALUE;
            int i5 = Integer.MIN_VALUE ^ iArr2[i2 + i3];
            if (i4 < i5) {
                return false;
            }
            if (i4 > i5) {
                return true;
            }
        }
        return true;
    }

    public static boolean isOne(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i = 1; i < 6; i++) {
            if (iArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isOne64(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i = 1; i < 3; i++) {
            if (jArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero(int[] iArr) {
        for (int i = 0; i < 6; i++) {
            if (iArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero64(long[] jArr) {
        for (int i = 0; i < 3; i++) {
            if (jArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void mul(int[] iArr, int i, int[] iArr2, int i2, int[] iArr3, int i3) {
        long j = ((long) iArr2[i2]) & M;
        long j2 = ((long) iArr2[i2 + 1]) & M;
        long j3 = ((long) iArr2[i2 + 2]) & M;
        long j4 = ((long) iArr2[i2 + 3]) & M;
        long j5 = ((long) iArr2[i2 + 4]) & M;
        long j6 = ((long) iArr2[i2 + 5]) & M;
        long j7 = ((long) iArr[i]) & M;
        long j8 = j7 * j;
        iArr3[i3] = (int) j8;
        long j9 = (j7 * j2) + (j8 >>> 32);
        iArr3[i3 + 1] = (int) j9;
        long j10 = (j7 * j3) + (j9 >>> 32);
        iArr3[i3 + 2] = (int) j10;
        long j11 = (j7 * j4) + (j10 >>> 32);
        iArr3[i3 + 3] = (int) j11;
        long j12 = (j7 * j5) + (j11 >>> 32);
        iArr3[i3 + 4] = (int) j12;
        long j13 = (j7 * j6) + (j12 >>> 32);
        iArr3[i3 + 5] = (int) j13;
        iArr3[i3 + 6] = (int) (j13 >>> 32);
        int i4 = 1;
        int i5 = i3;
        while (i4 < 6) {
            int i6 = i5 + 1;
            long j14 = ((long) iArr[i + i4]) & M;
            long j15 = j6;
            long j16 = (j14 * j) + (((long) iArr3[i6]) & M);
            iArr3[i6] = (int) j16;
            int i7 = i5 + 2;
            int i8 = i4;
            long j17 = (j14 * j2) + (((long) iArr3[i7]) & M) + (j16 >>> 32);
            iArr3[i7] = (int) j17;
            int i9 = i5 + 3;
            long j18 = j3;
            long j19 = (j14 * j3) + (((long) iArr3[i9]) & M) + (j17 >>> 32);
            iArr3[i9] = (int) j19;
            long j20 = j19 >>> 32;
            int i10 = i5 + 4;
            int i11 = i5;
            long j21 = (j14 * j4) + (((long) iArr3[i10]) & M) + j20;
            iArr3[i10] = (int) j21;
            int i12 = i11 + 5;
            long j22 = (j14 * j5) + (((long) iArr3[i12]) & M) + (j21 >>> 32);
            iArr3[i12] = (int) j22;
            int i13 = i11 + 6;
            long j23 = (j14 * j15) + (((long) iArr3[i13]) & M) + (j22 >>> 32);
            iArr3[i13] = (int) j23;
            iArr3[i11 + 7] = (int) (j23 >>> 32);
            i4 = i8 + 1;
            i5 = i6;
            j6 = j15;
            j3 = j18;
        }
    }

    public static long mul33Add(int i, int[] iArr, int i2, int[] iArr2, int i3, int[] iArr3, int i4) {
        long j = ((long) i) & M;
        long j2 = ((long) iArr[i2]) & M;
        long j3 = (j * j2) + (((long) iArr2[i3]) & M);
        iArr3[i4] = (int) j3;
        long j4 = ((long) iArr[i2 + 1]) & M;
        long j5 = (j * j4) + j2 + (((long) iArr2[i3 + 1]) & M) + (j3 >>> 32);
        iArr3[i4 + 1] = (int) j5;
        long j6 = ((long) iArr[i2 + 2]) & M;
        long j7 = (j * j6) + j4 + (((long) iArr2[i3 + 2]) & M) + (j5 >>> 32);
        iArr3[i4 + 2] = (int) j7;
        long j8 = ((long) iArr[i2 + 3]) & M;
        long j9 = (j * j8) + j6 + (((long) iArr2[i3 + 3]) & M) + (j7 >>> 32);
        iArr3[i4 + 3] = (int) j9;
        long j10 = ((long) iArr[i2 + 4]) & M;
        long j11 = (j * j10) + j8 + (((long) iArr2[i3 + 4]) & M) + (j9 >>> 32);
        iArr3[i4 + 4] = (int) j11;
        long j12 = ((long) iArr[i2 + 5]) & M;
        long j13 = (j * j12) + j10 + (M & ((long) iArr2[i3 + 5])) + (j11 >>> 32);
        iArr3[i4 + 5] = (int) j13;
        return (j13 >>> 32) + j12;
    }

    public static int mul33DWordAdd(int i, long j, int[] iArr, int i2) {
        long j2 = ((long) i) & M;
        long j3 = j & M;
        long j4 = (j2 * j3) + (((long) iArr[i2]) & M);
        iArr[i2] = (int) j4;
        long j5 = j >>> 32;
        long j6 = (j2 * j5) + j3;
        int i3 = i2 + 1;
        long j7 = j6 + (((long) iArr[i3]) & M) + (j4 >>> 32);
        iArr[i3] = (int) j7;
        int i4 = i2 + 2;
        long j8 = j5 + (((long) iArr[i4]) & M) + (j7 >>> 32);
        iArr[i4] = (int) j8;
        int i5 = i2 + 3;
        long j9 = (j8 >>> 32) + (((long) iArr[i5]) & M);
        iArr[i5] = (int) j9;
        if ((j9 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(6, iArr, i2, 4);
    }

    public static int mul33WordAdd(int i, int i2, int[] iArr, int i3) {
        long j = ((long) i) & M;
        long j2 = ((long) i2) & M;
        long j3 = (j * j2) + (((long) iArr[i3]) & M);
        iArr[i3] = (int) j3;
        int i4 = i3 + 1;
        long j4 = j2 + (((long) iArr[i4]) & M) + (j3 >>> 32);
        iArr[i4] = (int) j4;
        int i5 = i3 + 2;
        long j5 = (j4 >>> 32) + (((long) iArr[i5]) & M);
        iArr[i5] = (int) j5;
        if ((j5 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(6, iArr, i3, 3);
    }

    public static int mulAddTo(int[] iArr, int i, int[] iArr2, int i2, int[] iArr3, int i3) {
        long j = ((long) iArr2[i2]) & M;
        long j2 = ((long) iArr2[i2 + 1]) & M;
        long j3 = ((long) iArr2[i2 + 2]) & M;
        long j4 = ((long) iArr2[i2 + 3]) & M;
        long j5 = ((long) iArr2[i2 + 4]) & M;
        long j6 = ((long) iArr2[i2 + 5]) & M;
        long j7 = 0;
        int i4 = 0;
        int i5 = i3;
        while (i4 < 6) {
            long j8 = ((long) iArr[i + i4]) & M;
            long j9 = j;
            long j10 = (j8 * j) + (((long) iArr3[i5]) & M);
            iArr3[i5] = (int) j10;
            int i6 = i5 + 1;
            long j11 = (j8 * j2) + (((long) iArr3[i6]) & M) + (j10 >>> 32);
            iArr3[i6] = (int) j11;
            int i7 = i5 + 2;
            long j12 = (j8 * j3) + (((long) iArr3[i7]) & M) + (j11 >>> 32);
            iArr3[i7] = (int) j12;
            int i8 = i5 + 3;
            long j13 = (j8 * j4) + (((long) iArr3[i8]) & M) + (j12 >>> 32);
            iArr3[i8] = (int) j13;
            int i9 = i5 + 4;
            long j14 = (j8 * j5) + (((long) iArr3[i9]) & M) + (j13 >>> 32);
            iArr3[i9] = (int) j14;
            int i10 = i5 + 5;
            long j15 = (j8 * j6) + (((long) iArr3[i10]) & M) + (j14 >>> 32);
            iArr3[i10] = (int) j15;
            int i11 = i5 + 6;
            long j16 = (j15 >>> 32) + (((long) iArr3[i11]) & M) + j7;
            iArr3[i11] = (int) j16;
            j7 = j16 >>> 32;
            i4++;
            j = j9;
            i5 = i6;
            j2 = j2;
        }
        return (int) j7;
    }

    public static int mulWord(int i, int[] iArr, int[] iArr2, int i2) {
        long j = ((long) i) & M;
        long j2 = 0;
        int i3 = 0;
        do {
            long j3 = ((((long) iArr[i3]) & M) * j) + j2;
            iArr2[i2 + i3] = (int) j3;
            j2 = j3 >>> 32;
            i3++;
        } while (i3 < 6);
        return (int) j2;
    }

    public static int mulWordAddExt(int i, int[] iArr, int i2, int[] iArr2, int i3) {
        long j = ((long) i) & M;
        long j2 = ((((long) iArr[i2]) & M) * j) + (((long) iArr2[i3]) & M);
        iArr2[i3] = (int) j2;
        int i4 = i3 + 1;
        long j3 = ((((long) iArr[i2 + 1]) & M) * j) + (((long) iArr2[i4]) & M) + (j2 >>> 32);
        iArr2[i4] = (int) j3;
        int i5 = i3 + 2;
        long j4 = ((((long) iArr[i2 + 2]) & M) * j) + (((long) iArr2[i5]) & M) + (j3 >>> 32);
        iArr2[i5] = (int) j4;
        int i6 = i3 + 3;
        long j5 = ((((long) iArr[i2 + 3]) & M) * j) + (((long) iArr2[i6]) & M) + (j4 >>> 32);
        iArr2[i6] = (int) j5;
        int i7 = i3 + 4;
        long j6 = ((((long) iArr[i2 + 4]) & M) * j) + (((long) iArr2[i7]) & M) + (j5 >>> 32);
        iArr2[i7] = (int) j6;
        int i8 = i3 + 5;
        long j7 = (j * (((long) iArr[i2 + 5]) & M)) + (((long) iArr2[i8]) & M) + (j6 >>> 32);
        iArr2[i8] = (int) j7;
        return (int) (j7 >>> 32);
    }

    public static int mulWordDwordAdd(int i, long j, int[] iArr, int i2) {
        long j2 = ((long) i) & M;
        long j3 = ((j & M) * j2) + (((long) iArr[i2]) & M);
        iArr[i2] = (int) j3;
        long j4 = j2 * (j >>> 32);
        int i3 = i2 + 1;
        long j5 = j4 + (((long) iArr[i3]) & M) + (j3 >>> 32);
        iArr[i3] = (int) j5;
        long j6 = j5 >>> 32;
        int i4 = i2 + 2;
        long j7 = j6 + (((long) iArr[i4]) & M);
        iArr[i4] = (int) j7;
        if ((j7 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(6, iArr, i2, 3);
    }

    public static void square(int[] iArr, int i, int[] iArr2, int i2) {
        long j = ((long) iArr[i]) & M;
        int i3 = 0;
        int i4 = 12;
        int i5 = 5;
        while (true) {
            int i6 = i5 - 1;
            long j2 = ((long) iArr[i + i5]) & M;
            long j3 = j2 * j2;
            iArr2[(i4 - 1) + i2] = (i3 << 31) | ((int) (j3 >>> 33));
            i4 -= 2;
            iArr2[i2 + i4] = (int) (j3 >>> 1);
            i3 = (int) j3;
            if (i6 <= 0) {
                long j4 = j * j;
                long j5 = (j4 >>> 33) | (((long) (i3 << 31)) & M);
                iArr2[i2] = (int) j4;
                int i7 = ((int) (j4 >>> 32)) & 1;
                long j6 = ((long) iArr[i + 1]) & M;
                int i8 = i2 + 2;
                long j7 = ((long) iArr2[i8]) & M;
                long j8 = j5 + (j6 * j);
                int i9 = (int) j8;
                iArr2[i2 + 1] = (i9 << 1) | i7;
                int i10 = i9 >>> 31;
                long j9 = j7 + (j8 >>> 32);
                long j10 = ((long) iArr[i + 2]) & M;
                int i11 = i2 + 3;
                long j11 = ((long) iArr2[i11]) & M;
                int i12 = i2 + 4;
                long j12 = ((long) iArr2[i12]) & M;
                long j13 = j9 + (j10 * j);
                int i13 = (int) j13;
                iArr2[i8] = (i13 << 1) | i10;
                long jB = J7.b(j10, j6, j13 >>> 32, j11);
                long j14 = j12 + (jB >>> 32);
                long j15 = jB & M;
                long j16 = ((long) iArr[i + 3]) & M;
                int i14 = i2 + 5;
                long j17 = (((long) iArr2[i14]) & M) + (j14 >>> 32);
                long j18 = j14 & M;
                int i15 = i2 + 6;
                long j19 = (((long) iArr2[i15]) & M) + (j17 >>> 32);
                long j20 = j17 & M;
                long j21 = (j16 * j) + j15;
                int i16 = (int) j21;
                iArr2[i11] = (i16 << 1) | (i13 >>> 31);
                long jB2 = J7.b(j16, j6, j21 >>> 32, j18);
                long jB3 = J7.b(j16, j10, jB2 >>> 32, j20);
                long j22 = jB2 & M;
                long j23 = j19 + (jB3 >>> 32);
                long j24 = jB3 & M;
                long j25 = ((long) iArr[i + 4]) & M;
                int i17 = i2 + 7;
                long j26 = (((long) iArr2[i17]) & M) + (j23 >>> 32);
                long j27 = j23 & M;
                int i18 = i2 + 8;
                long j28 = (((long) iArr2[i18]) & M) + (j26 >>> 32);
                long j29 = j26 & M;
                long j30 = (j25 * j) + j22;
                int i19 = (int) j30;
                iArr2[i12] = (i16 >>> 31) | (i19 << 1);
                int i20 = i19 >>> 31;
                long jB4 = J7.b(j25, j6, j30 >>> 32, j24);
                long jB5 = J7.b(j25, j10, jB4 >>> 32, j27);
                long j31 = jB4 & M;
                long jB6 = J7.b(j25, j16, jB5 >>> 32, j29);
                long j32 = jB5 & M;
                long j33 = j28 + (jB6 >>> 32);
                long j34 = jB6 & M;
                long j35 = ((long) iArr[i + 5]) & M;
                int i21 = i2 + 9;
                long j36 = (((long) iArr2[i21]) & M) + (j33 >>> 32);
                long j37 = j33 & M;
                int i22 = i2 + 10;
                long j38 = (((long) iArr2[i22]) & M) + (j36 >>> 32);
                long j39 = M & j36;
                long j40 = (j * j35) + j31;
                int i23 = (int) j40;
                iArr2[i14] = i20 | (i23 << 1);
                int i24 = i23 >>> 31;
                long jB7 = J7.b(j35, j6, j40 >>> 32, j32);
                long jB8 = J7.b(j35, j10, jB7 >>> 32, j34);
                long jB9 = J7.b(j35, j16, jB8 >>> 32, j37);
                long jB10 = J7.b(j35, j25, jB9 >>> 32, j39);
                long j41 = j38 + (jB10 >>> 32);
                int i25 = (int) jB7;
                iArr2[i15] = (i25 << 1) | i24;
                int i26 = (int) jB8;
                iArr2[i17] = (i25 >>> 31) | (i26 << 1);
                int i27 = i26 >>> 31;
                int i28 = (int) jB9;
                iArr2[i18] = i27 | (i28 << 1);
                int i29 = i28 >>> 31;
                int i30 = (int) jB10;
                iArr2[i21] = i29 | (i30 << 1);
                int i31 = i30 >>> 31;
                int i32 = (int) j41;
                iArr2[i22] = i31 | (i32 << 1);
                int i33 = i32 >>> 31;
                int i34 = i2 + 11;
                iArr2[i34] = i33 | ((iArr2[i34] + ((int) (j41 >>> 32))) << 1);
                return;
            }
            i5 = i6;
        }
    }

    public static int sub(int[] iArr, int i, int[] iArr2, int i2, int[] iArr3, int i3) {
        long j = (((long) iArr[i]) & M) - (((long) iArr2[i2]) & M);
        iArr3[i3] = (int) j;
        long j2 = ((((long) iArr[i + 1]) & M) - (((long) iArr2[i2 + 1]) & M)) + (j >> 32);
        iArr3[i3 + 1] = (int) j2;
        long j3 = ((((long) iArr[i + 2]) & M) - (((long) iArr2[i2 + 2]) & M)) + (j2 >> 32);
        iArr3[i3 + 2] = (int) j3;
        long j4 = ((((long) iArr[i + 3]) & M) - (((long) iArr2[i2 + 3]) & M)) + (j3 >> 32);
        iArr3[i3 + 3] = (int) j4;
        long j5 = ((((long) iArr[i + 4]) & M) - (((long) iArr2[i2 + 4]) & M)) + (j4 >> 32);
        iArr3[i3 + 4] = (int) j5;
        long j6 = ((((long) iArr[i + 5]) & M) - (((long) iArr2[i2 + 5]) & M)) + (j5 >> 32);
        iArr3[i3 + 5] = (int) j6;
        return (int) (j6 >> 32);
    }

    public static int subBothFrom(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = ((((long) iArr3[0]) & M) - (((long) iArr[0]) & M)) - (((long) iArr2[0]) & M);
        iArr3[0] = (int) j;
        long j2 = (((((long) iArr3[1]) & M) - (((long) iArr[1]) & M)) - (((long) iArr2[1]) & M)) + (j >> 32);
        iArr3[1] = (int) j2;
        long j3 = (((((long) iArr3[2]) & M) - (((long) iArr[2]) & M)) - (((long) iArr2[2]) & M)) + (j2 >> 32);
        iArr3[2] = (int) j3;
        long j4 = (((((long) iArr3[3]) & M) - (((long) iArr[3]) & M)) - (((long) iArr2[3]) & M)) + (j3 >> 32);
        iArr3[3] = (int) j4;
        long j5 = (((((long) iArr3[4]) & M) - (((long) iArr[4]) & M)) - (((long) iArr2[4]) & M)) + (j4 >> 32);
        iArr3[4] = (int) j5;
        long j6 = (((((long) iArr3[5]) & M) - (((long) iArr[5]) & M)) - (((long) iArr2[5]) & M)) + (j5 >> 32);
        iArr3[5] = (int) j6;
        return (int) (j6 >> 32);
    }

    public static int subFrom(int[] iArr, int i, int[] iArr2, int i2) {
        long j = (((long) iArr2[i2]) & M) - (((long) iArr[i]) & M);
        iArr2[i2] = (int) j;
        int i3 = i2 + 1;
        long j2 = ((((long) iArr2[i3]) & M) - (((long) iArr[i + 1]) & M)) + (j >> 32);
        iArr2[i3] = (int) j2;
        int i4 = i2 + 2;
        long j3 = ((((long) iArr2[i4]) & M) - (((long) iArr[i + 2]) & M)) + (j2 >> 32);
        iArr2[i4] = (int) j3;
        int i5 = i2 + 3;
        long j4 = ((((long) iArr2[i5]) & M) - (((long) iArr[i + 3]) & M)) + (j3 >> 32);
        iArr2[i5] = (int) j4;
        int i6 = i2 + 4;
        long j5 = ((((long) iArr2[i6]) & M) - (((long) iArr[i + 4]) & M)) + (j4 >> 32);
        iArr2[i6] = (int) j5;
        int i7 = i2 + 5;
        long j6 = ((((long) iArr2[i7]) & M) - (((long) iArr[i + 5]) & M)) + (j5 >> 32);
        iArr2[i7] = (int) j6;
        return (int) (j6 >> 32);
    }

    public static BigInteger toBigInteger(int[] iArr) {
        byte[] bArr = new byte[24];
        for (int i = 0; i < 6; i++) {
            int i2 = iArr[i];
            if (i2 != 0) {
                Pack.intToBigEndian(i2, bArr, (5 - i) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static BigInteger toBigInteger64(long[] jArr) {
        byte[] bArr = new byte[24];
        for (int i = 0; i < 3; i++) {
            long j = jArr[i];
            if (j != 0) {
                Pack.longToBigEndian(j, bArr, (2 - i) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static void zero(int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        iArr[4] = 0;
        iArr[5] = 0;
    }

    public static int addTo(int[] iArr, int[] iArr2) {
        long j = (((long) iArr[0]) & M) + (((long) iArr2[0]) & M);
        iArr2[0] = (int) j;
        long j2 = (((long) iArr[1]) & M) + (((long) iArr2[1]) & M) + (j >>> 32);
        iArr2[1] = (int) j2;
        long j3 = (((long) iArr[2]) & M) + (((long) iArr2[2]) & M) + (j2 >>> 32);
        iArr2[2] = (int) j3;
        long j4 = (((long) iArr[3]) & M) + (((long) iArr2[3]) & M) + (j3 >>> 32);
        iArr2[3] = (int) j4;
        long j5 = (((long) iArr[4]) & M) + (((long) iArr2[4]) & M) + (j4 >>> 32);
        iArr2[4] = (int) j5;
        long j6 = (((long) iArr[5]) & M) + (M & ((long) iArr2[5])) + (j5 >>> 32);
        iArr2[5] = (int) j6;
        return (int) (j6 >>> 32);
    }

    public static void copy(int[] iArr, int[] iArr2) {
        iArr2[0] = iArr[0];
        iArr2[1] = iArr[1];
        iArr2[2] = iArr[2];
        iArr2[3] = iArr[3];
        iArr2[4] = iArr[4];
        iArr2[5] = iArr[5];
    }

    public static void copy64(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0];
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
    }

    public static boolean gte(int[] iArr, int[] iArr2) {
        for (int i = 5; i >= 0; i--) {
            int i2 = iArr[i] ^ Integer.MIN_VALUE;
            int i3 = Integer.MIN_VALUE ^ iArr2[i];
            if (i2 < i3) {
                return false;
            }
            if (i2 > i3) {
                return true;
            }
        }
        return true;
    }

    public static void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = ((long) iArr2[0]) & M;
        long j2 = ((long) iArr2[1]) & M;
        long j3 = ((long) iArr2[2]) & M;
        long j4 = ((long) iArr2[3]) & M;
        long j5 = ((long) iArr2[4]) & M;
        long j6 = ((long) iArr2[5]) & M;
        long j7 = ((long) iArr[0]) & M;
        long j8 = j7 * j;
        iArr3[0] = (int) j8;
        long j9 = (j7 * j2) + (j8 >>> 32);
        iArr3[1] = (int) j9;
        long j10 = (j7 * j3) + (j9 >>> 32);
        iArr3[2] = (int) j10;
        long j11 = (j7 * j4) + (j10 >>> 32);
        iArr3[3] = (int) j11;
        long j12 = (j7 * j5) + (j11 >>> 32);
        iArr3[4] = (int) j12;
        long j13 = (j7 * j6) + (j12 >>> 32);
        iArr3[5] = (int) j13;
        iArr3[6] = (int) (j13 >>> 32);
        int i = 1;
        for (int i2 = 6; i < i2; i2 = 6) {
            long j14 = ((long) iArr[i]) & M;
            long j15 = j;
            long j16 = (j14 * j) + (((long) iArr3[i]) & M);
            iArr3[i] = (int) j16;
            int i3 = i + 1;
            long j17 = (j14 * j2) + (((long) iArr3[i3]) & M) + (j16 >>> 32);
            iArr3[i3] = (int) j17;
            int i4 = i + 2;
            long j18 = j2;
            long j19 = (j14 * j3) + (((long) iArr3[i4]) & M) + (j17 >>> 32);
            iArr3[i4] = (int) j19;
            int i5 = i + 3;
            long j20 = (j14 * j4) + (((long) iArr3[i5]) & M) + (j19 >>> 32);
            iArr3[i5] = (int) j20;
            int i6 = i + 4;
            long j21 = (j14 * j5) + (((long) iArr3[i6]) & M) + (j20 >>> 32);
            iArr3[i6] = (int) j21;
            long j22 = j21 >>> 32;
            int i7 = i + 5;
            long j23 = (j14 * j6) + (((long) iArr3[i7]) & M) + j22;
            iArr3[i7] = (int) j23;
            iArr3[i + 6] = (int) (j23 >>> 32);
            j = j15;
            i = i3;
            j2 = j18;
        }
    }

    public static int mulAddTo(int[] iArr, int[] iArr2, int[] iArr3) {
        int i = 0;
        long j = ((long) iArr2[0]) & M;
        long j2 = ((long) iArr2[1]) & M;
        long j3 = ((long) iArr2[2]) & M;
        long j4 = ((long) iArr2[3]) & M;
        long j5 = ((long) iArr2[4]) & M;
        long j6 = ((long) iArr2[5]) & M;
        long j7 = 0;
        while (i < 6) {
            long j8 = j6;
            long j9 = ((long) iArr[i]) & M;
            long j10 = j;
            long j11 = (((long) iArr3[i]) & M) + (j9 * j);
            iArr3[i] = (int) j11;
            int i2 = i + 1;
            long j12 = j2;
            long j13 = (j9 * j2) + (((long) iArr3[i2]) & M) + (j11 >>> 32);
            iArr3[i2] = (int) j13;
            int i3 = i + 2;
            long j14 = (j9 * j3) + (((long) iArr3[i3]) & M) + (j13 >>> 32);
            iArr3[i3] = (int) j14;
            int i4 = i + 3;
            long j15 = (j9 * j4) + (((long) iArr3[i4]) & M) + (j14 >>> 32);
            iArr3[i4] = (int) j15;
            int i5 = i + 4;
            long j16 = (j9 * j5) + (((long) iArr3[i5]) & M) + (j15 >>> 32);
            iArr3[i5] = (int) j16;
            int i6 = i + 5;
            long j17 = (j9 * j8) + (((long) iArr3[i6]) & M) + (j16 >>> 32);
            iArr3[i6] = (int) j17;
            int i7 = i + 6;
            long j18 = (j17 >>> 32) + (((long) iArr3[i7]) & M) + j7;
            iArr3[i7] = (int) j18;
            j7 = j18 >>> 32;
            i = i2;
            j6 = j8;
            j = j10;
            j2 = j12;
        }
        return (int) j7;
    }

    public static void square(int[] iArr, int[] iArr2) {
        long j = ((long) iArr[0]) & M;
        int i = 12;
        int i2 = 0;
        int i3 = 5;
        while (true) {
            int i4 = i3 - 1;
            long j2 = ((long) iArr[i3]) & M;
            long j3 = j2 * j2;
            iArr2[i - 1] = (i2 << 31) | ((int) (j3 >>> 33));
            i -= 2;
            iArr2[i] = (int) (j3 >>> 1);
            i2 = (int) j3;
            if (i4 <= 0) {
                long j4 = j * j;
                long j5 = (j4 >>> 33) | (((long) (i2 << 31)) & M);
                iArr2[0] = (int) j4;
                long j6 = ((long) iArr[1]) & M;
                long j7 = ((long) iArr2[2]) & M;
                long j8 = j5 + (j6 * j);
                int i5 = (int) j8;
                iArr2[1] = (i5 << 1) | (((int) (j4 >>> 32)) & 1);
                int i6 = i5 >>> 31;
                long j9 = j7 + (j8 >>> 32);
                long j10 = ((long) iArr[2]) & M;
                long j11 = ((long) iArr2[3]) & M;
                long j12 = ((long) iArr2[4]) & M;
                long j13 = j9 + (j10 * j);
                int i7 = (int) j13;
                iArr2[2] = (i7 << 1) | i6;
                long jB = J7.b(j10, j6, j13 >>> 32, j11);
                long j14 = j12 + (jB >>> 32);
                long j15 = jB & M;
                long j16 = ((long) iArr[3]) & M;
                long j17 = (((long) iArr2[5]) & M) + (j14 >>> 32);
                long j18 = j14 & M;
                long j19 = (((long) iArr2[6]) & M) + (j17 >>> 32);
                long j20 = j17 & M;
                long j21 = (j16 * j) + j15;
                int i8 = (int) j21;
                iArr2[3] = (i8 << 1) | (i7 >>> 31);
                long jB2 = J7.b(j16, j6, j21 >>> 32, j18);
                long jB3 = J7.b(j16, j10, jB2 >>> 32, j20);
                long j22 = jB2 & M;
                long j23 = j19 + (jB3 >>> 32);
                long j24 = jB3 & M;
                long j25 = ((long) iArr[4]) & M;
                long j26 = (((long) iArr2[7]) & M) + (j23 >>> 32);
                long j27 = j23 & M;
                long j28 = (((long) iArr2[8]) & M) + (j26 >>> 32);
                long j29 = j26 & M;
                long j30 = (j25 * j) + j22;
                int i9 = (int) j30;
                iArr2[4] = (i9 << 1) | (i8 >>> 31);
                int i10 = i9 >>> 31;
                long jB4 = J7.b(j25, j6, j30 >>> 32, j24);
                long jB5 = J7.b(j25, j10, jB4 >>> 32, j27);
                long j31 = jB4 & M;
                long jB6 = J7.b(j25, j16, jB5 >>> 32, j29);
                long j32 = jB5 & M;
                long j33 = j28 + (jB6 >>> 32);
                long j34 = jB6 & M;
                long j35 = ((long) iArr[5]) & M;
                long j36 = (((long) iArr2[9]) & M) + (j33 >>> 32);
                long j37 = j33 & M;
                long j38 = (((long) iArr2[10]) & M) + (j36 >>> 32);
                long j39 = M & j36;
                long j40 = (j35 * j) + j31;
                int i11 = (int) j40;
                iArr2[5] = (i11 << 1) | i10;
                long jB7 = J7.b(j35, j6, j40 >>> 32, j32);
                long jB8 = J7.b(j35, j10, jB7 >>> 32, j34);
                long jB9 = J7.b(j35, j16, jB8 >>> 32, j37);
                long jB10 = J7.b(j35, j25, jB9 >>> 32, j39);
                long j41 = j38 + (jB10 >>> 32);
                int i12 = (int) jB7;
                iArr2[6] = (i12 << 1) | (i11 >>> 31);
                int i13 = (int) jB8;
                iArr2[7] = (i12 >>> 31) | (i13 << 1);
                int i14 = (int) jB9;
                iArr2[8] = (i14 << 1) | (i13 >>> 31);
                int i15 = (int) jB10;
                iArr2[9] = (i14 >>> 31) | (i15 << 1);
                int i16 = i15 >>> 31;
                int i17 = (int) j41;
                iArr2[10] = i16 | (i17 << 1);
                iArr2[11] = (i17 >>> 31) | ((iArr2[11] + ((int) (j41 >>> 32))) << 1);
                return;
            }
            i3 = i4;
        }
    }

    public static int sub(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & M) - (((long) iArr2[0]) & M);
        iArr3[0] = (int) j;
        long j2 = ((((long) iArr[1]) & M) - (((long) iArr2[1]) & M)) + (j >> 32);
        iArr3[1] = (int) j2;
        long j3 = ((((long) iArr[2]) & M) - (((long) iArr2[2]) & M)) + (j2 >> 32);
        iArr3[2] = (int) j3;
        long j4 = ((((long) iArr[3]) & M) - (((long) iArr2[3]) & M)) + (j3 >> 32);
        iArr3[3] = (int) j4;
        long j5 = ((((long) iArr[4]) & M) - (((long) iArr2[4]) & M)) + (j4 >> 32);
        iArr3[4] = (int) j5;
        long j6 = ((((long) iArr[5]) & M) - (((long) iArr2[5]) & M)) + (j5 >> 32);
        iArr3[5] = (int) j6;
        return (int) (j6 >> 32);
    }

    public static int subFrom(int[] iArr, int[] iArr2) {
        long j = (((long) iArr2[0]) & M) - (((long) iArr[0]) & M);
        iArr2[0] = (int) j;
        long j2 = ((((long) iArr2[1]) & M) - (((long) iArr[1]) & M)) + (j >> 32);
        iArr2[1] = (int) j2;
        long j3 = ((((long) iArr2[2]) & M) - (((long) iArr[2]) & M)) + (j2 >> 32);
        iArr2[2] = (int) j3;
        long j4 = ((((long) iArr2[3]) & M) - (((long) iArr[3]) & M)) + (j3 >> 32);
        iArr2[3] = (int) j4;
        long j5 = ((((long) iArr2[4]) & M) - (((long) iArr[4]) & M)) + (j4 >> 32);
        iArr2[4] = (int) j5;
        long j6 = ((((long) iArr2[5]) & M) - (M & ((long) iArr[5]))) + (j5 >> 32);
        iArr2[5] = (int) j6;
        return (int) (j6 >> 32);
    }
}
