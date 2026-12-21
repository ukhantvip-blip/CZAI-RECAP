package org.bouncycastle.math.raw;

import a.J7;
import java.math.BigInteger;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Nat224 {
    private static final long M = 4294967295L;

    public static int add(int[] iArr, int i, int[] iArr2, int i2, int[] iArr3, int i3) {
        long j = (((long) iArr[i]) & M) + (((long) iArr2[i2]) & M);
        iArr3[i3] = (int) j;
        long j2 = (((long) iArr[i + 1]) & M) + (((long) iArr2[i2 + 1]) & M) + (j >>> 32);
        iArr3[i3 + 1] = (int) j2;
        long j3 = (((long) iArr[i + 2]) & M) + (((long) iArr2[i2 + 2]) & M) + (j2 >>> 32);
        iArr3[i3 + 2] = (int) j3;
        long j4 = (((long) iArr[i + 3]) & M) + (((long) iArr2[i2 + 3]) & M) + (j3 >>> 32);
        iArr3[i3 + 3] = (int) j4;
        long j5 = (((long) iArr[i + 4]) & M) + (((long) iArr2[i2 + 4]) & M) + (j4 >>> 32);
        iArr3[i3 + 4] = (int) j5;
        long j6 = (((long) iArr[i + 5]) & M) + (((long) iArr2[i2 + 5]) & M) + (j5 >>> 32);
        iArr3[i3 + 5] = (int) j6;
        long j7 = (((long) iArr[i + 6]) & M) + (((long) iArr2[i2 + 6]) & M) + (j6 >>> 32);
        iArr3[i3 + 6] = (int) j7;
        return (int) (j7 >>> 32);
    }

    public static int addBothTo(int[] iArr, int i, int[] iArr2, int i2, int[] iArr3, int i3) {
        long j = (((long) iArr[i]) & M) + (((long) iArr2[i2]) & M) + (((long) iArr3[i3]) & M);
        iArr3[i3] = (int) j;
        int i4 = i3 + 1;
        long j2 = (((long) iArr[i + 1]) & M) + (((long) iArr2[i2 + 1]) & M) + (((long) iArr3[i4]) & M) + (j >>> 32);
        iArr3[i4] = (int) j2;
        int i5 = i3 + 2;
        long j3 = (((long) iArr[i + 2]) & M) + (((long) iArr2[i2 + 2]) & M) + (((long) iArr3[i5]) & M) + (j2 >>> 32);
        iArr3[i5] = (int) j3;
        int i6 = i3 + 3;
        long j4 = (((long) iArr[i + 3]) & M) + (((long) iArr2[i2 + 3]) & M) + (((long) iArr3[i6]) & M) + (j3 >>> 32);
        iArr3[i6] = (int) j4;
        int i7 = i3 + 4;
        long j5 = (((long) iArr[i + 4]) & M) + (((long) iArr2[i2 + 4]) & M) + (((long) iArr3[i7]) & M) + (j4 >>> 32);
        iArr3[i7] = (int) j5;
        int i8 = i3 + 5;
        long j6 = (((long) iArr[i + 5]) & M) + (((long) iArr2[i2 + 5]) & M) + (((long) iArr3[i8]) & M) + (j5 >>> 32);
        iArr3[i8] = (int) j6;
        int i9 = i3 + 6;
        long j7 = (((long) iArr[i + 6]) & M) + (((long) iArr2[i2 + 6]) & M) + (((long) iArr3[i9]) & M) + (j6 >>> 32);
        iArr3[i9] = (int) j7;
        return (int) (j7 >>> 32);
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
        long j6 = (((long) iArr[i + 5]) & M) + (((long) iArr2[i8]) & M) + (j5 >>> 32);
        iArr2[i8] = (int) j6;
        int i9 = i2 + 6;
        long j7 = (((long) iArr[i + 6]) & M) + (M & ((long) iArr2[i9])) + (j6 >>> 32);
        iArr2[i9] = (int) j7;
        return (int) (j7 >>> 32);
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
        long j6 = (((long) iArr[i16]) & M) + (((long) iArr2[i17]) & M) + (j5 >>> 32);
        int i18 = (int) j6;
        iArr[i16] = i18;
        iArr2[i17] = i18;
        int i19 = i + 6;
        int i20 = i2 + 6;
        long j7 = (((long) iArr[i19]) & M) + (M & ((long) iArr2[i20])) + (j6 >>> 32);
        int i21 = (int) j7;
        iArr[i19] = i21;
        iArr2[i20] = i21;
        return (int) (j7 >>> 32);
    }

    public static void copy(int[] iArr, int i, int[] iArr2, int i2) {
        iArr2[i2] = iArr[i];
        iArr2[i2 + 1] = iArr[i + 1];
        iArr2[i2 + 2] = iArr[i + 2];
        iArr2[i2 + 3] = iArr[i + 3];
        iArr2[i2 + 4] = iArr[i + 4];
        iArr2[i2 + 5] = iArr[i + 5];
        iArr2[i2 + 6] = iArr[i + 6];
    }

    public static int[] create() {
        return new int[7];
    }

    public static int[] createExt() {
        return new int[14];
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
        for (int i = 6; i >= 0; i--) {
            if (iArr[i] != iArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 224) {
            throw new IllegalArgumentException();
        }
        int[] iArrCreate = create();
        for (int i = 0; i < 7; i++) {
            iArrCreate[i] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArrCreate;
    }

    public static int getBit(int[] iArr, int i) {
        int i2;
        if (i == 0) {
            i2 = iArr[0];
        } else {
            int i3 = i >> 5;
            if (i3 < 0 || i3 >= 7) {
                return 0;
            }
            i2 = iArr[i3] >>> (i & 31);
        }
        return i2 & 1;
    }

    public static boolean gte(int[] iArr, int i, int[] iArr2, int i2) {
        for (int i3 = 6; i3 >= 0; i3--) {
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
        for (int i = 1; i < 7; i++) {
            if (iArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero(int[] iArr) {
        for (int i = 0; i < 7; i++) {
            if (iArr[i] != 0) {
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
        long j7 = ((long) iArr2[i2 + 6]) & M;
        long j8 = ((long) iArr[i]) & M;
        long j9 = j8 * j;
        iArr3[i3] = (int) j9;
        long j10 = (j8 * j2) + (j9 >>> 32);
        iArr3[i3 + 1] = (int) j10;
        long j11 = (j8 * j3) + (j10 >>> 32);
        iArr3[i3 + 2] = (int) j11;
        long j12 = (j8 * j4) + (j11 >>> 32);
        iArr3[i3 + 3] = (int) j12;
        long j13 = (j8 * j5) + (j12 >>> 32);
        iArr3[i3 + 4] = (int) j13;
        long j14 = (j8 * j6) + (j13 >>> 32);
        iArr3[i3 + 5] = (int) j14;
        long j15 = j14 >>> 32;
        long j16 = j7;
        long j17 = (j8 * j16) + j15;
        iArr3[i3 + 6] = (int) j17;
        iArr3[i3 + 7] = (int) (j17 >>> 32);
        int i4 = 1;
        int i5 = i3;
        while (i4 < 7) {
            int i6 = i5 + 1;
            long j18 = ((long) iArr[i + i4]) & M;
            long j19 = j16;
            int i7 = i4;
            long j20 = (j18 * j) + (((long) iArr3[i6]) & M);
            iArr3[i6] = (int) j20;
            int i8 = i5 + 2;
            long j21 = (j18 * j2) + (((long) iArr3[i8]) & M) + (j20 >>> 32);
            iArr3[i8] = (int) j21;
            int i9 = i5 + 3;
            long j22 = j3;
            long j23 = (j18 * j3) + (((long) iArr3[i9]) & M) + (j21 >>> 32);
            iArr3[i9] = (int) j23;
            int i10 = i5 + 4;
            int i11 = i5;
            long j24 = (j18 * j4) + (((long) iArr3[i10]) & M) + (j23 >>> 32);
            iArr3[i10] = (int) j24;
            int i12 = i11 + 5;
            long j25 = (j18 * j5) + (((long) iArr3[i12]) & M) + (j24 >>> 32);
            iArr3[i12] = (int) j25;
            int i13 = i11 + 6;
            long j26 = (j18 * j6) + (((long) iArr3[i13]) & M) + (j25 >>> 32);
            iArr3[i13] = (int) j26;
            long j27 = j26 >>> 32;
            int i14 = i11 + 7;
            long j28 = (j18 * j19) + (((long) iArr3[i14]) & M) + j27;
            iArr3[i14] = (int) j28;
            iArr3[i11 + 8] = (int) (j28 >>> 32);
            i4 = i7 + 1;
            i5 = i6;
            j16 = j19;
            j3 = j22;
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
        long j13 = (j * j12) + j10 + (((long) iArr2[i3 + 5]) & M) + (j11 >>> 32);
        iArr3[i4 + 5] = (int) j13;
        long j14 = ((long) iArr[i2 + 6]) & M;
        long j15 = (j * j14) + j12 + (M & ((long) iArr2[i3 + 6])) + (j13 >>> 32);
        iArr3[i4 + 6] = (int) j15;
        return (j15 >>> 32) + j14;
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
        return Nat.incAt(7, iArr, i2, 4);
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
        return Nat.incAt(7, iArr, i3, 3);
    }

    public static int mulAddTo(int[] iArr, int i, int[] iArr2, int i2, int[] iArr3, int i3) {
        long j = ((long) iArr2[i2]) & M;
        long j2 = ((long) iArr2[i2 + 1]) & M;
        long j3 = ((long) iArr2[i2 + 2]) & M;
        long j4 = ((long) iArr2[i2 + 3]) & M;
        long j5 = ((long) iArr2[i2 + 4]) & M;
        long j6 = ((long) iArr2[i2 + 5]) & M;
        long j7 = ((long) iArr2[i2 + 6]) & M;
        long j8 = 0;
        int i4 = 0;
        int i5 = i3;
        while (i4 < 7) {
            int i6 = i4;
            long j9 = ((long) iArr[i + i4]) & M;
            long j10 = j;
            long j11 = (j9 * j) + (((long) iArr3[i5]) & M);
            long j12 = j7;
            iArr3[i5] = (int) j11;
            int i7 = i5 + 1;
            long j13 = (j9 * j2) + (((long) iArr3[i7]) & M) + (j11 >>> 32);
            iArr3[i7] = (int) j13;
            int i8 = i5 + 2;
            long j14 = (j9 * j3) + (((long) iArr3[i8]) & M) + (j13 >>> 32);
            iArr3[i8] = (int) j14;
            int i9 = i5 + 3;
            long j15 = (j9 * j4) + (((long) iArr3[i9]) & M) + (j14 >>> 32);
            iArr3[i9] = (int) j15;
            int i10 = i5 + 4;
            long j16 = (j9 * j5) + (((long) iArr3[i10]) & M) + (j15 >>> 32);
            iArr3[i10] = (int) j16;
            int i11 = i5 + 5;
            long j17 = (j9 * j6) + (((long) iArr3[i11]) & M) + (j16 >>> 32);
            iArr3[i11] = (int) j17;
            int i12 = i5 + 6;
            long j18 = (j9 * j12) + (((long) iArr3[i12]) & M) + (j17 >>> 32);
            iArr3[i12] = (int) j18;
            int i13 = i5 + 7;
            long j19 = (j18 >>> 32) + (((long) iArr3[i13]) & M) + j8;
            iArr3[i13] = (int) j19;
            j8 = j19 >>> 32;
            i4 = i6 + 1;
            i5 = i7;
            j7 = j12;
            j = j10;
            j2 = j2;
        }
        return (int) j8;
    }

    public static int mulByWord(int i, int[] iArr) {
        long j = ((long) i) & M;
        long j2 = (((long) iArr[0]) & M) * j;
        iArr[0] = (int) j2;
        long j3 = ((((long) iArr[1]) & M) * j) + (j2 >>> 32);
        iArr[1] = (int) j3;
        long j4 = ((((long) iArr[2]) & M) * j) + (j3 >>> 32);
        iArr[2] = (int) j4;
        long j5 = ((((long) iArr[3]) & M) * j) + (j4 >>> 32);
        iArr[3] = (int) j5;
        long j6 = ((((long) iArr[4]) & M) * j) + (j5 >>> 32);
        iArr[4] = (int) j6;
        long j7 = ((((long) iArr[5]) & M) * j) + (j6 >>> 32);
        iArr[5] = (int) j7;
        long j8 = (j * (M & ((long) iArr[6]))) + (j7 >>> 32);
        iArr[6] = (int) j8;
        return (int) (j8 >>> 32);
    }

    public static int mulByWordAddTo(int i, int[] iArr, int[] iArr2) {
        long j = ((long) i) & M;
        long j2 = ((((long) iArr2[0]) & M) * j) + (((long) iArr[0]) & M);
        iArr2[0] = (int) j2;
        long j3 = ((((long) iArr2[1]) & M) * j) + (((long) iArr[1]) & M) + (j2 >>> 32);
        iArr2[1] = (int) j3;
        long j4 = ((((long) iArr2[2]) & M) * j) + (((long) iArr[2]) & M) + (j3 >>> 32);
        iArr2[2] = (int) j4;
        long j5 = ((((long) iArr2[3]) & M) * j) + (((long) iArr[3]) & M) + (j4 >>> 32);
        iArr2[3] = (int) j5;
        long j6 = ((((long) iArr2[4]) & M) * j) + (((long) iArr[4]) & M) + (j5 >>> 32);
        iArr2[4] = (int) j6;
        long j7 = ((((long) iArr2[5]) & M) * j) + (((long) iArr[5]) & M) + (j6 >>> 32);
        iArr2[5] = (int) j7;
        long j8 = (j * (((long) iArr2[6]) & M)) + (M & ((long) iArr[6])) + (j7 >>> 32);
        iArr2[6] = (int) j8;
        return (int) (j8 >>> 32);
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
        } while (i3 < 7);
        return (int) j2;
    }

    public static int mulWordAddTo(int i, int[] iArr, int i2, int[] iArr2, int i3) {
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
        long j7 = ((((long) iArr[i2 + 5]) & M) * j) + (((long) iArr2[i8]) & M) + (j6 >>> 32);
        iArr2[i8] = (int) j7;
        int i9 = i3 + 6;
        long j8 = (j * (((long) iArr[i2 + 6]) & M)) + (((long) iArr2[i9]) & M) + (j7 >>> 32);
        iArr2[i9] = (int) j8;
        return (int) (j8 >>> 32);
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
        return Nat.incAt(7, iArr, i2, 3);
    }

    public static void square(int[] iArr, int i, int[] iArr2, int i2) {
        long j = ((long) iArr[i]) & M;
        int i3 = 0;
        int i4 = 14;
        int i5 = 6;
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
                long j39 = j36 & M;
                long j40 = (j35 * j) + j31;
                int i23 = (int) j40;
                iArr2[i14] = i20 | (i23 << 1);
                int i24 = i23 >>> 31;
                long jB7 = J7.b(j35, j6, j40 >>> 32, j32);
                long jB8 = J7.b(j35, j10, jB7 >>> 32, j34);
                long j41 = jB7 & M;
                long jB9 = J7.b(j35, j16, jB8 >>> 32, j37);
                long j42 = jB8 & M;
                long jB10 = J7.b(j35, j25, jB9 >>> 32, j39);
                long j43 = jB9 & M;
                long j44 = j38 + (jB10 >>> 32);
                long j45 = jB10 & M;
                long j46 = ((long) iArr[i + 6]) & M;
                int i25 = i2 + 11;
                long j47 = (((long) iArr2[i25]) & M) + (j44 >>> 32);
                long j48 = j44 & M;
                int i26 = i2 + 12;
                long j49 = (((long) iArr2[i26]) & M) + (j47 >>> 32);
                long j50 = M & j47;
                long j51 = (j * j46) + j41;
                int i27 = (int) j51;
                iArr2[i15] = i24 | (i27 << 1);
                int i28 = i27 >>> 31;
                long jB11 = J7.b(j46, j6, j51 >>> 32, j42);
                long jB12 = J7.b(j46, j10, jB11 >>> 32, j43);
                long jB13 = J7.b(j46, j16, jB12 >>> 32, j45);
                long jB14 = J7.b(j46, j25, jB13 >>> 32, j48);
                long jB15 = J7.b(j46, j35, jB14 >>> 32, j50);
                long j52 = j49 + (jB15 >>> 32);
                int i29 = (int) jB11;
                iArr2[i17] = (i29 << 1) | i28;
                int i30 = (int) jB12;
                iArr2[i18] = (i29 >>> 31) | (i30 << 1);
                int i31 = i30 >>> 31;
                int i32 = (int) jB13;
                iArr2[i21] = i31 | (i32 << 1);
                int i33 = i32 >>> 31;
                int i34 = (int) jB14;
                iArr2[i22] = i33 | (i34 << 1);
                int i35 = i34 >>> 31;
                int i36 = (int) jB15;
                iArr2[i25] = i35 | (i36 << 1);
                int i37 = i36 >>> 31;
                int i38 = (int) j52;
                iArr2[i26] = i37 | (i38 << 1);
                int i39 = i38 >>> 31;
                int i40 = i2 + 13;
                iArr2[i40] = i39 | ((iArr2[i40] + ((int) (j52 >>> 32))) << 1);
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
        long j7 = ((((long) iArr[i + 6]) & M) - (((long) iArr2[i2 + 6]) & M)) + (j6 >> 32);
        iArr3[i3 + 6] = (int) j7;
        return (int) (j7 >> 32);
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
        long j7 = (((((long) iArr3[6]) & M) - (((long) iArr[6]) & M)) - (((long) iArr2[6]) & M)) + (j6 >> 32);
        iArr3[6] = (int) j7;
        return (int) (j7 >> 32);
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
        int i8 = i2 + 6;
        long j7 = ((((long) iArr2[i8]) & M) - (((long) iArr[i + 6]) & M)) + (j6 >> 32);
        iArr2[i8] = (int) j7;
        return (int) (j7 >> 32);
    }

    public static BigInteger toBigInteger(int[] iArr) {
        byte[] bArr = new byte[28];
        for (int i = 0; i < 7; i++) {
            int i2 = iArr[i];
            if (i2 != 0) {
                Pack.intToBigEndian(i2, bArr, (6 - i) << 2);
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
        iArr[6] = 0;
    }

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
        long j7 = (((long) iArr[6]) & M) + (((long) iArr2[6]) & M) + (j6 >>> 32);
        iArr3[6] = (int) j7;
        return (int) (j7 >>> 32);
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
        long j7 = (((long) iArr[6]) & M) + (((long) iArr2[6]) & M) + (((long) iArr3[6]) & M) + (j6 >>> 32);
        iArr3[6] = (int) j7;
        return (int) (j7 >>> 32);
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
        long j6 = (((long) iArr[5]) & M) + (((long) iArr2[5]) & M) + (j5 >>> 32);
        iArr2[5] = (int) j6;
        long j7 = (((long) iArr[6]) & M) + (M & ((long) iArr2[6])) + (j6 >>> 32);
        iArr2[6] = (int) j7;
        return (int) (j7 >>> 32);
    }

    public static void copy(int[] iArr, int[] iArr2) {
        iArr2[0] = iArr[0];
        iArr2[1] = iArr[1];
        iArr2[2] = iArr[2];
        iArr2[3] = iArr[3];
        iArr2[4] = iArr[4];
        iArr2[5] = iArr[5];
        iArr2[6] = iArr[6];
    }

    public static boolean gte(int[] iArr, int[] iArr2) {
        for (int i = 6; i >= 0; i--) {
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
        long j7 = ((long) iArr2[6]) & M;
        long j8 = ((long) iArr[0]) & M;
        long j9 = j8 * j;
        iArr3[0] = (int) j9;
        long j10 = (j8 * j2) + (j9 >>> 32);
        iArr3[1] = (int) j10;
        long j11 = (j8 * j3) + (j10 >>> 32);
        iArr3[2] = (int) j11;
        long j12 = (j8 * j4) + (j11 >>> 32);
        iArr3[3] = (int) j12;
        long j13 = (j8 * j5) + (j12 >>> 32);
        iArr3[4] = (int) j13;
        long j14 = (j8 * j6) + (j13 >>> 32);
        iArr3[5] = (int) j14;
        long j15 = (j8 * j7) + (j14 >>> 32);
        iArr3[6] = (int) j15;
        iArr3[7] = (int) (j15 >>> 32);
        int i = 1;
        for (int i2 = 7; i < i2; i2 = 7) {
            long j16 = ((long) iArr[i]) & M;
            long j17 = j;
            long j18 = (j16 * j) + (((long) iArr3[i]) & M);
            iArr3[i] = (int) j18;
            int i3 = i + 1;
            long j19 = (j16 * j2) + (((long) iArr3[i3]) & M) + (j18 >>> 32);
            iArr3[i3] = (int) j19;
            int i4 = i + 2;
            long j20 = j2;
            long j21 = (j16 * j3) + (((long) iArr3[i4]) & M) + (j19 >>> 32);
            iArr3[i4] = (int) j21;
            int i5 = i + 3;
            long j22 = (j16 * j4) + (((long) iArr3[i5]) & M) + (j21 >>> 32);
            iArr3[i5] = (int) j22;
            int i6 = i + 4;
            long j23 = (j16 * j5) + (((long) iArr3[i6]) & M) + (j22 >>> 32);
            iArr3[i6] = (int) j23;
            int i7 = i + 5;
            long j24 = (j16 * j6) + (((long) iArr3[i7]) & M) + (j23 >>> 32);
            iArr3[i7] = (int) j24;
            long j25 = j24 >>> 32;
            int i8 = i + 6;
            long j26 = (j16 * j7) + (((long) iArr3[i8]) & M) + j25;
            iArr3[i8] = (int) j26;
            iArr3[i + 7] = (int) (j26 >>> 32);
            j = j17;
            i = i3;
            j2 = j20;
        }
    }

    public static int mulAddTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = ((long) iArr2[0]) & M;
        long j2 = ((long) iArr2[1]) & M;
        long j3 = ((long) iArr2[2]) & M;
        long j4 = ((long) iArr2[3]) & M;
        long j5 = ((long) iArr2[4]) & M;
        long j6 = ((long) iArr2[5]) & M;
        long j7 = ((long) iArr2[6]) & M;
        long j8 = 0;
        int i = 0;
        while (i < 7) {
            long j9 = j7;
            long j10 = ((long) iArr[i]) & M;
            long j11 = j6;
            long j12 = (((long) iArr3[i]) & M) + (j10 * j);
            iArr3[i] = (int) j12;
            int i2 = i + 1;
            long j13 = j2;
            long j14 = (j10 * j2) + (((long) iArr3[i2]) & M) + (j12 >>> 32);
            iArr3[i2] = (int) j14;
            int i3 = i + 2;
            long j15 = (j10 * j3) + (((long) iArr3[i3]) & M) + (j14 >>> 32);
            iArr3[i3] = (int) j15;
            int i4 = i + 3;
            long j16 = (j10 * j4) + (((long) iArr3[i4]) & M) + (j15 >>> 32);
            iArr3[i4] = (int) j16;
            int i5 = i + 4;
            long j17 = (j10 * j5) + (((long) iArr3[i5]) & M) + (j16 >>> 32);
            iArr3[i5] = (int) j17;
            int i6 = i + 5;
            long j18 = (j10 * j11) + (((long) iArr3[i6]) & M) + (j17 >>> 32);
            iArr3[i6] = (int) j18;
            int i7 = i + 6;
            long j19 = (j10 * j9) + (((long) iArr3[i7]) & M) + (j18 >>> 32);
            iArr3[i7] = (int) j19;
            int i8 = i + 7;
            long j20 = (j19 >>> 32) + (((long) iArr3[i8]) & M) + j8;
            iArr3[i8] = (int) j20;
            j8 = j20 >>> 32;
            i = i2;
            j7 = j9;
            j6 = j11;
            j2 = j13;
            j3 = j3;
        }
        return (int) j8;
    }

    public static void square(int[] iArr, int[] iArr2) {
        long j = ((long) iArr[0]) & M;
        int i = 14;
        int i2 = 0;
        int i3 = 6;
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
                iArr2[4] = (i8 >>> 31) | (i9 << 1);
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
                long j39 = j36 & M;
                long j40 = (j35 * j) + j31;
                int i10 = (int) j40;
                iArr2[5] = (i10 << 1) | (i9 >>> 31);
                int i11 = i10 >>> 31;
                long jB7 = J7.b(j35, j6, j40 >>> 32, j32);
                long jB8 = J7.b(j35, j10, jB7 >>> 32, j34);
                long j41 = jB7 & M;
                long jB9 = J7.b(j35, j16, jB8 >>> 32, j37);
                long j42 = jB8 & M;
                long jB10 = J7.b(j35, j25, jB9 >>> 32, j39);
                long j43 = jB9 & M;
                long j44 = j38 + (jB10 >>> 32);
                long j45 = jB10 & M;
                long j46 = ((long) iArr[6]) & M;
                long j47 = (((long) iArr2[11]) & M) + (j44 >>> 32);
                long j48 = j44 & M;
                long j49 = (((long) iArr2[12]) & M) + (j47 >>> 32);
                long j50 = M & j47;
                long j51 = (j46 * j) + j41;
                int i12 = (int) j51;
                iArr2[6] = (i12 << 1) | i11;
                int i13 = i12 >>> 31;
                long jB11 = J7.b(j46, j6, j51 >>> 32, j42);
                long jB12 = J7.b(j46, j10, jB11 >>> 32, j43);
                long jB13 = J7.b(j46, j16, jB12 >>> 32, j45);
                long jB14 = J7.b(j46, j25, jB13 >>> 32, j48);
                long jB15 = J7.b(j46, j35, jB14 >>> 32, j50);
                long j52 = j49 + (jB15 >>> 32);
                int i14 = (int) jB11;
                iArr2[7] = (i14 << 1) | i13;
                int i15 = (int) jB12;
                iArr2[8] = (i14 >>> 31) | (i15 << 1);
                int i16 = i15 >>> 31;
                int i17 = (int) jB13;
                iArr2[9] = i16 | (i17 << 1);
                int i18 = i17 >>> 31;
                int i19 = (int) jB14;
                iArr2[10] = i18 | (i19 << 1);
                int i20 = (int) jB15;
                iArr2[11] = (i20 << 1) | (i19 >>> 31);
                int i21 = (int) j52;
                iArr2[12] = (i20 >>> 31) | (i21 << 1);
                iArr2[13] = (i21 >>> 31) | ((iArr2[13] + ((int) (j52 >>> 32))) << 1);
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
        long j7 = ((((long) iArr[6]) & M) - (((long) iArr2[6]) & M)) + (j6 >> 32);
        iArr3[6] = (int) j7;
        return (int) (j7 >> 32);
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
        long j6 = ((((long) iArr2[5]) & M) - (((long) iArr[5]) & M)) + (j5 >> 32);
        iArr2[5] = (int) j6;
        long j7 = ((((long) iArr2[6]) & M) - (M & ((long) iArr[6]))) + (j6 >> 32);
        iArr2[6] = (int) j7;
        return (int) (j7 >> 32);
    }

    public static int addTo(int[] iArr, int[] iArr2, int i) {
        long j = (((long) iArr[0]) & M) + (((long) iArr2[0]) & M) + (((long) i) & M);
        iArr2[0] = (int) j;
        long j2 = (((long) iArr[1]) & M) + (((long) iArr2[1]) & M) + (j >>> 32);
        iArr2[1] = (int) j2;
        long j3 = (((long) iArr[2]) & M) + (((long) iArr2[2]) & M) + (j2 >>> 32);
        iArr2[2] = (int) j3;
        long j4 = (((long) iArr[3]) & M) + (((long) iArr2[3]) & M) + (j3 >>> 32);
        iArr2[3] = (int) j4;
        long j5 = (((long) iArr[4]) & M) + (((long) iArr2[4]) & M) + (j4 >>> 32);
        iArr2[4] = (int) j5;
        long j6 = (((long) iArr[5]) & M) + (((long) iArr2[5]) & M) + (j5 >>> 32);
        iArr2[5] = (int) j6;
        long j7 = (((long) iArr[6]) & M) + (M & ((long) iArr2[6])) + (j6 >>> 32);
        iArr2[6] = (int) j7;
        return (int) (j7 >>> 32);
    }
}
