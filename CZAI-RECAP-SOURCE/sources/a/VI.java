package a;

/* JADX INFO: loaded from: classes.dex */
public final class VI {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f1275a;
    public Object[] b;
    public int c;
    public int d;
    public int e;

    public VI(int i) {
        this.f1275a = AY.f140a;
        this.b = AbstractC0925cT.d;
        if (i < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.".toString());
        }
        f(AY.d(i));
    }

    public final void a(Object obj) {
        this.b[d(obj)] = obj;
    }

    public final void b() {
        this.d = 0;
        long[] jArr = this.f1275a;
        if (jArr != AY.f140a) {
            AbstractC1060e9.F0(jArr);
            long[] jArr2 = this.f1275a;
            int i = this.c;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        AbstractC1060e9.E0(this.b, 0, this.c, null);
        this.e = AY.a(this.c) - this.d;
    }

    public final boolean c(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.c;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        loop0: while (true) {
            long[] jArr = this.f1275a;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
            long j2 = (((long) i2) * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 != 0) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i4) & i3;
                    if (AbstractC0155Dy.n(this.b[iNumberOfTrailingZeros], obj)) {
                        break loop0;
                    }
                    j3 &= j3 - 1;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final int d(Object obj) {
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i >>> 7;
        int i3 = i & 127;
        int i4 = this.c;
        int i5 = i2 & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.f1275a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = i3;
            int i9 = i3;
            long j3 = j ^ (j2 * 72340172838076673L);
            long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j4 != 0) {
                    int iNumberOfTrailingZeros = (i5 + (Long.numberOfTrailingZeros(j4) >> 3)) & i4;
                    if (AbstractC0155Dy.n(this.b[iNumberOfTrailingZeros], obj)) {
                        return iNumberOfTrailingZeros;
                    }
                    j4 &= j4 - 1;
                }
            }
            if ((((~j) << 6) & j & (-9187201950435737472L)) != 0) {
                int iE = e(i2);
                if (this.e == 0 && ((this.f1275a[iE >> 3] >> ((iE & 7) << 3)) & 255) != 254) {
                    int i10 = this.c;
                    if (i10 <= 8 || Long.compareUnsigned(((long) this.d) * 32, ((long) i10) * 25) > 0) {
                        j(AY.b(this.c));
                    } else {
                        j(AY.b(this.c));
                    }
                    iE = e(i2);
                }
                this.d++;
                int i11 = this.e;
                long[] jArr2 = this.f1275a;
                int i12 = iE >> 3;
                long j5 = jArr2[i12];
                int i13 = (iE & 7) << 3;
                this.e = i11 - (((j5 >> i13) & 255) == 128 ? 1 : 0);
                jArr2[i12] = (j5 & (~(255 << i13))) | (j2 << i13);
                int i14 = this.c;
                int i15 = ((iE - 7) & i14) + (i14 & 7);
                int i16 = i15 >> 3;
                int i17 = (i15 & 7) << 3;
                jArr2[i16] = ((~(255 << i17)) & jArr2[i16]) | (j2 << i17);
                return iE;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
            i3 = i9;
        }
    }

    public final int e(int i) {
        int i2 = this.c;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.f1275a;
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

    /* JADX WARN: Code duplicated, block: B:26:0x005a A[LOOP:0: B:14:0x0021->B:26:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VI)) {
            return false;
        }
        VI vi = (VI) obj;
        if (vi.d != this.d) {
            return false;
        }
        Object[] objArr = this.b;
        long[] jArr = this.f1275a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    int i3 = 0;
                    while (true) {
                        if (i3 < i2) {
                            if ((255 & j) < 128 && !vi.c(objArr[(i << 3) + i3])) {
                                return false;
                            }
                            j >>= 8;
                            i3++;
                        } else if (i2 == 8) {
                            break;
                        }
                    }
                    if (i != length) {
                        i++;
                    }
                } else if (i != length) {
                    i++;
                }
            }
        }
        return true;
    }

    public final void f(int i) {
        long[] jArr;
        int iMax = i > 0 ? Math.max(7, AY.c(i)) : 0;
        this.c = iMax;
        if (iMax == 0) {
            jArr = AY.f140a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC1060e9.F0(jArr);
        }
        this.f1275a = jArr;
        int i2 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i2] = (jArr[i2] & (~j)) | j;
        this.e = AY.a(this.c) - this.d;
        this.b = new Object[iMax];
    }

    public final boolean g() {
        return this.d == 0;
    }

    public final boolean h(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.c;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        loop0: while (true) {
            long[] jArr = this.f1275a;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
            long j2 = (((long) i2) * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 != 0) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i4) & i3;
                    if (AbstractC0155Dy.n(this.b[iNumberOfTrailingZeros], obj)) {
                        break loop0;
                    }
                    j3 &= j3 - 1;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
        boolean z = iNumberOfTrailingZeros >= 0;
        if (z) {
            i(iNumberOfTrailingZeros);
        }
        return z;
    }

    public final int hashCode() {
        Object[] objArr = this.b;
        long[] jArr = this.f1275a;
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
                            Object obj = objArr[(i2 << 3) + i4];
                            iHashCode += obj != null ? obj.hashCode() : 0;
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

    public final void i(int i) {
        this.d--;
        long[] jArr = this.f1275a;
        int i2 = i >> 3;
        int i3 = (i & 7) << 3;
        jArr[i2] = (jArr[i2] & (~(255 << i3))) | (254 << i3);
        int i4 = this.c;
        int i5 = ((i - 7) & i4) + (i4 & 7);
        int i6 = i5 >> 3;
        int i7 = (i5 & 7) << 3;
        jArr[i6] = (jArr[i6] & (~(255 << i7))) | (254 << i7);
        this.b[i] = null;
    }

    public final void j(int i) {
        long[] jArr = this.f1275a;
        Object[] objArr = this.b;
        int i2 = this.c;
        f(i);
        Object[] objArr2 = this.b;
        for (int i3 = 0; i3 < i2; i3++) {
            if (((jArr[i3 >> 3] >> ((i3 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i3];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i4 = iHashCode ^ (iHashCode << 16);
                int iE = e(i4 >>> 7);
                long j = i4 & 127;
                long[] jArr2 = this.f1275a;
                int i5 = iE >> 3;
                int i6 = (iE & 7) << 3;
                jArr2[i5] = (jArr2[i5] & (~(255 << i6))) | (j << i6);
                int i7 = this.c;
                int i8 = ((iE - 7) & i7) + (i7 & 7);
                int i9 = i8 >> 3;
                int i10 = (i8 & 7) << 3;
                jArr2[i9] = ((~(255 << i10)) & jArr2[i9]) | (j << i10);
                objArr2[iE] = obj;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0069 A[DONT_INVERT, PHI: r8
      0x0069: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:6:0x002c, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x006b A[LOOP:0: B:5:0x001e->B:20:0x006b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x006e A[SYNTHETIC] */
    public final String toString() {
        BY by = new BY(this, 0);
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        Object[] objArr = this.b;
        long[] jArr = this.f1275a;
        int length = jArr.length - 2;
        if (length < 0) {
            sb.append((CharSequence) "]");
            break;
        }
        int i = 0;
        int i2 = 0;
        loop0: while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                if (i == length) {
                    sb.append((CharSequence) "]");
                    break;
                }
                i++;
            } else {
                int i3 = 8 - ((~(i - length)) >>> 31);
                int i4 = 0;
                while (true) {
                    if (i4 >= i3) {
                        if (i3 == 8) {
                            if (i == length) {
                                i++;
                            }
                        }
                        sb.append((CharSequence) "]");
                        break;
                    }
                    if ((255 & j) < 128) {
                        Object obj = objArr[(i << 3) + i4];
                        if (i2 == -1) {
                            sb.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i2 != 0) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append((CharSequence) by.invoke(obj));
                        i2++;
                    }
                    j >>= 8;
                    i4++;
                }
            }
        }
        String string = sb.toString();
        AbstractC0155Dy.t(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public /* synthetic */ VI() {
        this(6);
    }
}
