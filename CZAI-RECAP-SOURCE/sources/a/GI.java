package a;

/* JADX INFO: loaded from: classes.dex */
public final class GI {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f454a = AY.f140a;
    public int[] b = AbstractC1273gy.f1882a;
    public Object[] c = AbstractC0925cT.d;
    public int d;
    public int e;
    public int f;

    public GI(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.".toString());
        }
        c(AY.d(i));
    }

    public final int a(int i) {
        int i2 = this.d;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.f454a;
            int i5 = i3 >> 3;
            int i6 = (i3 & 7) << 3;
            long j = ((jArr[i5 + 1] << (64 - i6)) & ((-i6) >> 63)) | (jArr[i5] >>> i6);
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i3 + (Long.numberOfTrailingZeros(j2) >> 3)) & i2;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    public final Object b(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.f454a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 != 0) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                    if (this.b[iNumberOfTrailingZeros] == i) {
                        break loop0;
                    }
                    j3 &= j3 - 1;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.c[iNumberOfTrailingZeros];
        }
        return null;
    }

    public final void c(int i) {
        long[] jArr;
        int iMax = i > 0 ? Math.max(7, AY.c(i)) : 0;
        this.d = iMax;
        if (iMax == 0) {
            jArr = AY.f140a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC1060e9.F0(jArr);
        }
        this.f454a = jArr;
        int i2 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i2] = (jArr[i2] & (~j)) | j;
        this.f = AY.a(this.d) - this.e;
        this.b = new int[iMax];
        this.c = new Object[iMax];
    }

    public final void d(int i) {
        long[] jArr = this.f454a;
        int[] iArr = this.b;
        Object[] objArr = this.c;
        int i2 = this.d;
        c(i);
        int[] iArr2 = this.b;
        Object[] objArr2 = this.c;
        int i3 = 0;
        while (i3 < i2) {
            if (((jArr[i3 >> 3] >> ((i3 & 7) << 3)) & 255) < 128) {
                int i4 = iArr[i3];
                int iHashCode = Integer.hashCode(i4) * (-862048943);
                int i5 = iHashCode ^ (iHashCode << 16);
                int iA = a(i5 >>> 7);
                long j = i5 & 127;
                long[] jArr2 = this.f454a;
                int i6 = iA >> 3;
                int i7 = (iA & 7) << 3;
                jArr2[i6] = (jArr2[i6] & (~(255 << i7))) | (j << i7);
                int i8 = this.d;
                int i9 = ((iA - 7) & i8) + (i8 & 7);
                int i10 = i9 >> 3;
                int i11 = (i9 & 7) << 3;
                jArr2[i10] = ((~(255 << i11)) & jArr2[i10]) | (j << i11);
                iArr2[iA] = i4;
                objArr2[iA] = objArr[i3];
            }
            i3++;
            jArr = jArr;
            iArr = iArr;
        }
    }

    public final boolean equals(Object obj) {
        int[] iArr;
        int i;
        Object[] objArr;
        long[] jArr;
        int i2;
        int i3;
        int[] iArr2;
        Object[] objArr2;
        long[] jArr2;
        int i4;
        int i5;
        long j;
        int i6;
        int iNumberOfTrailingZeros;
        if (obj == this) {
            return true;
        }
        int i7 = 0;
        if (!(obj instanceof GI)) {
            return false;
        }
        GI gi = (GI) obj;
        if (gi.e != this.e) {
            return false;
        }
        int[] iArr3 = this.b;
        Object[] objArr3 = this.c;
        long[] jArr3 = this.f454a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return true;
        }
        int i8 = 0;
        while (true) {
            long j2 = jArr3[i8];
            int i9 = 7;
            long j3 = -9187201950435737472L;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8;
                int i11 = 8 - ((~(i8 - length)) >>> 31);
                while (true) {
                    if (i7 >= i11) {
                        iArr = iArr3;
                        objArr = objArr3;
                        jArr = jArr3;
                        i2 = length;
                        int i12 = i8;
                        i = 0;
                        if (i11 != i10) {
                            return true;
                        }
                        i3 = i12;
                        break;
                    }
                    if ((j2 & 255) < 128) {
                        int i13 = (i8 << 3) + i7;
                        int i14 = iArr3[i13];
                        Object obj2 = objArr3[i13];
                        if (obj2 != null) {
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i4 = length;
                            i5 = i8;
                            j = -9187201950435737472L;
                            if (!obj2.equals(gi.b(i14))) {
                                return false;
                            }
                        } else {
                            if (gi.b(i14) != null) {
                                return false;
                            }
                            gi.getClass();
                            int iHashCode = Integer.hashCode(i14) * (-862048943);
                            int i15 = iHashCode ^ (iHashCode << 16);
                            int i16 = i15 & 127;
                            int i17 = gi.d;
                            int i18 = (i15 >>> i9) & i17;
                            int i19 = 0;
                            while (true) {
                                long[] jArr4 = gi.f454a;
                                int i20 = i18 >> 3;
                                int i21 = (i18 & 7) << 3;
                                long j4 = jArr4[i20] >>> i21;
                                long j5 = jArr4[i20 + 1] << (64 - i21);
                                objArr2 = objArr3;
                                jArr2 = jArr3;
                                long j6 = j4 | (j5 & ((-i21) >> 63));
                                i4 = length;
                                i5 = i8;
                                long j7 = (((long) i16) * 72340172838076673L) ^ j6;
                                long j8 = (j7 - 72340172838076673L) & (~j7) & (-9187201950435737472L);
                                while (true) {
                                    if (j8 != 0) {
                                        iNumberOfTrailingZeros = (i18 + (Long.numberOfTrailingZeros(j8) >> 3)) & i17;
                                        iArr2 = iArr3;
                                        if (gi.b[iNumberOfTrailingZeros] == i14) {
                                            j = -9187201950435737472L;
                                            break;
                                        }
                                        j8 &= j8 - 1;
                                        iArr3 = iArr2;
                                    }
                                }
                                iArr2 = iArr3;
                                j = -9187201950435737472L;
                                if ((j6 & ((~j6) << 6) & (-9187201950435737472L)) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i19 += 8;
                                i18 = (i18 + i19) & i17;
                                length = i4;
                                objArr3 = objArr2;
                                jArr3 = jArr2;
                                i8 = i5;
                                iArr3 = iArr2;
                            }
                            if (!(iNumberOfTrailingZeros >= 0)) {
                                return false;
                            }
                        }
                        i6 = 8;
                    } else {
                        iArr2 = iArr3;
                        objArr2 = objArr3;
                        jArr2 = jArr3;
                        i4 = length;
                        i5 = i8;
                        j = j3;
                        i6 = i10;
                    }
                    j2 >>= i6;
                    i7++;
                    i10 = i6;
                    j3 = j;
                    objArr3 = objArr2;
                    jArr3 = jArr2;
                    i8 = i5;
                    iArr3 = iArr2;
                    i9 = 7;
                    length = i4;
                }
            } else {
                iArr = iArr3;
                i = i7;
                objArr = objArr3;
                jArr = jArr3;
                i2 = length;
                i3 = i8;
            }
            if (i3 == i2) {
                return true;
            }
            i8 = i3 + 1;
            length = i2;
            i7 = i;
            objArr3 = objArr;
            jArr3 = jArr;
            iArr3 = iArr;
        }
    }

    public final int hashCode() {
        int[] iArr = this.b;
        Object[] objArr = this.c;
        long[] jArr = this.f454a;
        int length = jArr.length - 2;
        int i = 0;
        if (length >= 0) {
            int i2 = 0;
            int iHashCode = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            int i6 = iArr[i5];
                            Object obj = objArr[i5];
                            iHashCode += (obj != null ? obj.hashCode() : 0) ^ Integer.hashCode(i6);
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        return iHashCode;
                    }
                }
                if (i2 != length) {
                    i2++;
                } else {
                    i = iHashCode;
                }
            }
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a A[DONT_INVERT, PHI: r8
      0x006a: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:22:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x006c A[LOOP:0: B:9:0x001e->B:24:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[EDGE_INSN: B:28:0x006f->B:25:0x006f BREAK  A[LOOP:0: B:9:0x001e->B:24:0x006c], SYNTHETIC] */
    public final String toString() {
        if (this.e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.b;
        Object[] objArr = this.c;
        long[] jArr = this.f454a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            int i6 = iArr[i5];
                            Object obj = objArr[i5];
                            sb.append(i6);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i2++;
                            if (i2 < this.e) {
                                sb.append(", ");
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        sb.append('}');
        String string = sb.toString();
        AbstractC0155Dy.t(string, "s.append('}').toString()");
        return string;
    }
}
