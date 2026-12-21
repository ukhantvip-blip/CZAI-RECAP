package a;

import java.util.Map;

/* JADX INFO: renamed from: a.bG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0834bG {
    /* JADX WARN: Code duplicated, block: B:44:0x0132  */
    /* JADX WARN: Code duplicated, block: B:49:0x0140  */
    /* JADX WARN: Code duplicated, block: B:50:0x0150  */
    /* JADX WARN: Code duplicated, block: B:51:0x0161  */
    /* JADX WARN: Code duplicated, block: B:52:0x0168  */
    /* JADX WARN: Code duplicated, block: B:54:0x0171  */
    /* JADX WARN: Code duplicated, block: B:55:0x017d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0189  */
    /* JADX WARN: Code duplicated, block: B:58:0x018d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0195  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:66:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:68:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:73:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:74:0x0201  */
    /* JADX WARN: Code duplicated, block: B:79:0x013a A[SYNTHETIC] */
    public static int a(Object obj, int i, Object obj2) {
        int iP1;
        int iA;
        int iN1;
        int i2;
        int iL1;
        hf0 hf0Var;
        int iA2;
        int iN2;
        ZF zf = (ZF) obj;
        XF xf = (XF) obj2;
        int iC = 0;
        if (!zf.isEmpty()) {
            for (Map.Entry entry : zf.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                xf.getClass();
                int iL2 = C0317Ke.l1(i);
                U2 u2 = xf.f1382a;
                hf0 hf0Var2 = (hf0) u2.f1201a;
                int i3 = C0588Uq.c;
                int iL3 = C0317Ke.l1(1);
                ef0 ef0Var = hf0.d;
                if (hf0Var2 == ef0Var) {
                    iL3 *= 2;
                }
                int iP2 = 8;
                switch (hf0Var2.ordinal()) {
                    case 0:
                        ((Double) key).getClass();
                        iP1 = 8;
                        i2 = iP1 + iL3;
                        iL1 = C0317Ke.l1(2);
                        hf0Var = (hf0) u2.c;
                        if (hf0Var == ef0Var) {
                            iL1 *= 2;
                        }
                        switch (hf0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i4 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i4, i4, iL2, iC);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iP2 = 4;
                                int i5 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i5, i5, iL2, iC);
                                break;
                            case 2:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i6 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i6, i6, iL2, iC);
                                break;
                            case 3:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i7 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i7, i7, iL2, iC);
                                break;
                            case 4:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i8 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i8, i8, iL2, iC);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i9 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i9, i9, iL2, iC);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i10 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i10, i10, iL2, iC);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iP2 = 1;
                                int i11 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11, i11, iL2, iC);
                                break;
                            case 8:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iP2 = C0317Ke.k1((String) value);
                                }
                                int i12 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i12, i12, iL2, iC);
                                break;
                            case 9:
                                iP2 = ((AbstractC2748zu) ((AbstractC1820o0) value)).b(null);
                                int i13 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i13, i13, iL2, iC);
                                break;
                            case 10:
                                iA2 = ((AbstractC1820o0) value).a();
                                iN2 = C0317Ke.n1(iA2);
                                iP2 = iN2 + iA2;
                                int i14 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i14, i14, iL2, iC);
                                break;
                            case 11:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iN2 = C0317Ke.n1(iA2);
                                    iP2 = iN2 + iA2;
                                }
                                int i15 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i15, i15, iL2, iC);
                                break;
                            case 12:
                                iP2 = C0317Ke.n1(((Integer) value).intValue());
                                int i16 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i16, i16, iL2, iC);
                                break;
                            case 13:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i17 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i17, i17, iL2, iC);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i18 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i18, i18, iL2, iC);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                int i19 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i19, i19, iL2, iC);
                                break;
                            case 16:
                                int iIntValue = ((Integer) value).intValue();
                                iP2 = C0317Ke.n1((iIntValue >> 31) ^ (iIntValue << 1));
                                int i110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i110, i110, iL2, iC);
                                break;
                            case 17:
                                long jLongValue = ((Long) value).longValue();
                                iP2 = C0317Ke.p1((jLongValue >> 63) ^ (jLongValue << 1));
                                int i111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111, i111, iL2, iC);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 1:
                        ((Float) key).getClass();
                        iP1 = 4;
                        i2 = iP1 + iL3;
                        iL1 = C0317Ke.l1(2);
                        hf0Var = (hf0) u2.c;
                        if (hf0Var == ef0Var) {
                            iL1 *= 2;
                        }
                        switch (hf0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i112, i112, iL2, iC);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iP2 = 4;
                                int i113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i113, i113, iL2, iC);
                                break;
                            case 2:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i114, i114, iL2, iC);
                                break;
                            case 3:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i115, i115, iL2, iC);
                                break;
                            case 4:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i116, i116, iL2, iC);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i117, i117, iL2, iC);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i118, i118, iL2, iC);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iP2 = 1;
                                int i119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i119, i119, iL2, iC);
                                break;
                            case 8:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iP2 = C0317Ke.k1((String) value);
                                }
                                int i1110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1110, i1110, iL2, iC);
                                break;
                            case 9:
                                iP2 = ((AbstractC2748zu) ((AbstractC1820o0) value)).b(null);
                                int i1111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111, i1111, iL2, iC);
                                break;
                            case 10:
                                iA2 = ((AbstractC1820o0) value).a();
                                iN2 = C0317Ke.n1(iA2);
                                iP2 = iN2 + iA2;
                                int i1112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1112, i1112, iL2, iC);
                                break;
                            case 11:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iN2 = C0317Ke.n1(iA2);
                                    iP2 = iN2 + iA2;
                                }
                                int i1113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1113, i1113, iL2, iC);
                                break;
                            case 12:
                                iP2 = C0317Ke.n1(((Integer) value).intValue());
                                int i1114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1114, i1114, iL2, iC);
                                break;
                            case 13:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i1115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1115, i1115, iL2, iC);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i1116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1116, i1116, iL2, iC);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                int i1117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1117, i1117, iL2, iC);
                                break;
                            case 16:
                                int iIntValue2 = ((Integer) value).intValue();
                                iP2 = C0317Ke.n1((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                                int i1118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1118, i1118, iL2, iC);
                                break;
                            case 17:
                                long jLongValue2 = ((Long) value).longValue();
                                iP2 = C0317Ke.p1((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                                int i1119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1119, i1119, iL2, iC);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 2:
                        iP1 = C0317Ke.p1(((Long) key).longValue());
                        i2 = iP1 + iL3;
                        iL1 = C0317Ke.l1(2);
                        hf0Var = (hf0) u2.c;
                        if (hf0Var == ef0Var) {
                            iL1 *= 2;
                        }
                        switch (hf0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i11110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11110, i11110, iL2, iC);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iP2 = 4;
                                int i11111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111, i11111, iL2, iC);
                                break;
                            case 2:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i11112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11112, i11112, iL2, iC);
                                break;
                            case 3:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i11113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11113, i11113, iL2, iC);
                                break;
                            case 4:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i11114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11114, i11114, iL2, iC);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i11115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11115, i11115, iL2, iC);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i11116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11116, i11116, iL2, iC);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iP2 = 1;
                                int i11117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11117, i11117, iL2, iC);
                                break;
                            case 8:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iP2 = C0317Ke.k1((String) value);
                                }
                                int i11118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11118, i11118, iL2, iC);
                                break;
                            case 9:
                                iP2 = ((AbstractC2748zu) ((AbstractC1820o0) value)).b(null);
                                int i11119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11119, i11119, iL2, iC);
                                break;
                            case 10:
                                iA2 = ((AbstractC1820o0) value).a();
                                iN2 = C0317Ke.n1(iA2);
                                iP2 = iN2 + iA2;
                                int i111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111110, i111110, iL2, iC);
                                break;
                            case 11:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iN2 = C0317Ke.n1(iA2);
                                    iP2 = iN2 + iA2;
                                }
                                int i111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111, i111111, iL2, iC);
                                break;
                            case 12:
                                iP2 = C0317Ke.n1(((Integer) value).intValue());
                                int i111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111112, i111112, iL2, iC);
                                break;
                            case 13:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111113, i111113, iL2, iC);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111114, i111114, iL2, iC);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                int i111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111115, i111115, iL2, iC);
                                break;
                            case 16:
                                int iIntValue3 = ((Integer) value).intValue();
                                iP2 = C0317Ke.n1((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                                int i111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111116, i111116, iL2, iC);
                                break;
                            case 17:
                                long jLongValue3 = ((Long) value).longValue();
                                iP2 = C0317Ke.p1((jLongValue3 >> 63) ^ (jLongValue3 << 1));
                                int i111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111117, i111117, iL2, iC);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 3:
                        iP1 = C0317Ke.p1(((Long) key).longValue());
                        i2 = iP1 + iL3;
                        iL1 = C0317Ke.l1(2);
                        hf0Var = (hf0) u2.c;
                        if (hf0Var == ef0Var) {
                            iL1 *= 2;
                        }
                        switch (hf0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111118, i111118, iL2, iC);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iP2 = 4;
                                int i111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111119, i111119, iL2, iC);
                                break;
                            case 2:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i1111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111110, i1111110, iL2, iC);
                                break;
                            case 3:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i1111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111, i1111111, iL2, iC);
                                break;
                            case 4:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i1111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111112, i1111112, iL2, iC);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i1111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111113, i1111113, iL2, iC);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i1111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111114, i1111114, iL2, iC);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iP2 = 1;
                                int i1111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111115, i1111115, iL2, iC);
                                break;
                            case 8:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iP2 = C0317Ke.k1((String) value);
                                }
                                int i1111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111116, i1111116, iL2, iC);
                                break;
                            case 9:
                                iP2 = ((AbstractC2748zu) ((AbstractC1820o0) value)).b(null);
                                int i1111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111117, i1111117, iL2, iC);
                                break;
                            case 10:
                                iA2 = ((AbstractC1820o0) value).a();
                                iN2 = C0317Ke.n1(iA2);
                                iP2 = iN2 + iA2;
                                int i1111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111118, i1111118, iL2, iC);
                                break;
                            case 11:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iN2 = C0317Ke.n1(iA2);
                                    iP2 = iN2 + iA2;
                                }
                                int i1111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111119, i1111119, iL2, iC);
                                break;
                            case 12:
                                iP2 = C0317Ke.n1(((Integer) value).intValue());
                                int i11111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111110, i11111110, iL2, iC);
                                break;
                            case 13:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i11111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111, i11111111, iL2, iC);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i11111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111112, i11111112, iL2, iC);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                int i11111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111113, i11111113, iL2, iC);
                                break;
                            case 16:
                                int iIntValue4 = ((Integer) value).intValue();
                                iP2 = C0317Ke.n1((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                                int i11111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111114, i11111114, iL2, iC);
                                break;
                            case 17:
                                long jLongValue4 = ((Long) value).longValue();
                                iP2 = C0317Ke.p1((jLongValue4 >> 63) ^ (jLongValue4 << 1));
                                int i11111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111115, i11111115, iL2, iC);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 4:
                        iP1 = C0317Ke.d1(((Integer) key).intValue());
                        i2 = iP1 + iL3;
                        iL1 = C0317Ke.l1(2);
                        hf0Var = (hf0) u2.c;
                        if (hf0Var == ef0Var) {
                            iL1 *= 2;
                        }
                        switch (hf0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i11111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111116, i11111116, iL2, iC);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iP2 = 4;
                                int i11111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111117, i11111117, iL2, iC);
                                break;
                            case 2:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i11111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111118, i11111118, iL2, iC);
                                break;
                            case 3:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i11111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111119, i11111119, iL2, iC);
                                break;
                            case 4:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111110, i111111110, iL2, iC);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111, i111111111, iL2, iC);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111112, i111111112, iL2, iC);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iP2 = 1;
                                int i111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111113, i111111113, iL2, iC);
                                break;
                            case 8:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iP2 = C0317Ke.k1((String) value);
                                }
                                int i111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111114, i111111114, iL2, iC);
                                break;
                            case 9:
                                iP2 = ((AbstractC2748zu) ((AbstractC1820o0) value)).b(null);
                                int i111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111115, i111111115, iL2, iC);
                                break;
                            case 10:
                                iA2 = ((AbstractC1820o0) value).a();
                                iN2 = C0317Ke.n1(iA2);
                                iP2 = iN2 + iA2;
                                int i111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111116, i111111116, iL2, iC);
                                break;
                            case 11:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iN2 = C0317Ke.n1(iA2);
                                    iP2 = iN2 + iA2;
                                }
                                int i111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111117, i111111117, iL2, iC);
                                break;
                            case 12:
                                iP2 = C0317Ke.n1(((Integer) value).intValue());
                                int i111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111118, i111111118, iL2, iC);
                                break;
                            case 13:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111119, i111111119, iL2, iC);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i1111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111110, i1111111110, iL2, iC);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                int i1111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111, i1111111111, iL2, iC);
                                break;
                            case 16:
                                int iIntValue5 = ((Integer) value).intValue();
                                iP2 = C0317Ke.n1((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                                int i1111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111112, i1111111112, iL2, iC);
                                break;
                            case 17:
                                long jLongValue5 = ((Long) value).longValue();
                                iP2 = C0317Ke.p1((jLongValue5 >> 63) ^ (jLongValue5 << 1));
                                int i1111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111113, i1111111113, iL2, iC);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 5:
                        ((Long) key).getClass();
                        iP1 = 8;
                        i2 = iP1 + iL3;
                        iL1 = C0317Ke.l1(2);
                        hf0Var = (hf0) u2.c;
                        if (hf0Var == ef0Var) {
                            iL1 *= 2;
                        }
                        switch (hf0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i1111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111114, i1111111114, iL2, iC);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iP2 = 4;
                                int i1111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111115, i1111111115, iL2, iC);
                                break;
                            case 2:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i1111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111116, i1111111116, iL2, iC);
                                break;
                            case 3:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i1111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111117, i1111111117, iL2, iC);
                                break;
                            case 4:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i1111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111118, i1111111118, iL2, iC);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i1111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111119, i1111111119, iL2, iC);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i11111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111110, i11111111110, iL2, iC);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iP2 = 1;
                                int i11111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111, i11111111111, iL2, iC);
                                break;
                            case 8:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iP2 = C0317Ke.k1((String) value);
                                }
                                int i11111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111112, i11111111112, iL2, iC);
                                break;
                            case 9:
                                iP2 = ((AbstractC2748zu) ((AbstractC1820o0) value)).b(null);
                                int i11111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111113, i11111111113, iL2, iC);
                                break;
                            case 10:
                                iA2 = ((AbstractC1820o0) value).a();
                                iN2 = C0317Ke.n1(iA2);
                                iP2 = iN2 + iA2;
                                int i11111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111114, i11111111114, iL2, iC);
                                break;
                            case 11:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iN2 = C0317Ke.n1(iA2);
                                    iP2 = iN2 + iA2;
                                }
                                int i11111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111115, i11111111115, iL2, iC);
                                break;
                            case 12:
                                iP2 = C0317Ke.n1(((Integer) value).intValue());
                                int i11111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111116, i11111111116, iL2, iC);
                                break;
                            case 13:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i11111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111117, i11111111117, iL2, iC);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i11111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111118, i11111111118, iL2, iC);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                int i11111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111119, i11111111119, iL2, iC);
                                break;
                            case 16:
                                int iIntValue6 = ((Integer) value).intValue();
                                iP2 = C0317Ke.n1((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                                int i111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111110, i111111111110, iL2, iC);
                                break;
                            case 17:
                                long jLongValue6 = ((Long) value).longValue();
                                iP2 = C0317Ke.p1((jLongValue6 >> 63) ^ (jLongValue6 << 1));
                                int i111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111, i111111111111, iL2, iC);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 6:
                        ((Integer) key).getClass();
                        iP1 = 4;
                        i2 = iP1 + iL3;
                        iL1 = C0317Ke.l1(2);
                        hf0Var = (hf0) u2.c;
                        if (hf0Var == ef0Var) {
                            iL1 *= 2;
                        }
                        switch (hf0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111112, i111111111112, iL2, iC);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iP2 = 4;
                                int i111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111113, i111111111113, iL2, iC);
                                break;
                            case 2:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111114, i111111111114, iL2, iC);
                                break;
                            case 3:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111115, i111111111115, iL2, iC);
                                break;
                            case 4:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111116, i111111111116, iL2, iC);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111117, i111111111117, iL2, iC);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111118, i111111111118, iL2, iC);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iP2 = 1;
                                int i111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111119, i111111111119, iL2, iC);
                                break;
                            case 8:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iP2 = C0317Ke.k1((String) value);
                                }
                                int i1111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111110, i1111111111110, iL2, iC);
                                break;
                            case 9:
                                iP2 = ((AbstractC2748zu) ((AbstractC1820o0) value)).b(null);
                                int i1111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111, i1111111111111, iL2, iC);
                                break;
                            case 10:
                                iA2 = ((AbstractC1820o0) value).a();
                                iN2 = C0317Ke.n1(iA2);
                                iP2 = iN2 + iA2;
                                int i1111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111112, i1111111111112, iL2, iC);
                                break;
                            case 11:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iN2 = C0317Ke.n1(iA2);
                                    iP2 = iN2 + iA2;
                                }
                                int i1111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111113, i1111111111113, iL2, iC);
                                break;
                            case 12:
                                iP2 = C0317Ke.n1(((Integer) value).intValue());
                                int i1111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111114, i1111111111114, iL2, iC);
                                break;
                            case 13:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i1111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111115, i1111111111115, iL2, iC);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i1111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111116, i1111111111116, iL2, iC);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                int i1111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111117, i1111111111117, iL2, iC);
                                break;
                            case 16:
                                int iIntValue7 = ((Integer) value).intValue();
                                iP2 = C0317Ke.n1((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                                int i1111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111118, i1111111111118, iL2, iC);
                                break;
                            case 17:
                                long jLongValue7 = ((Long) value).longValue();
                                iP2 = C0317Ke.p1((jLongValue7 >> 63) ^ (jLongValue7 << 1));
                                int i1111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111119, i1111111111119, iL2, iC);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 7:
                        ((Boolean) key).getClass();
                        iP1 = 1;
                        i2 = iP1 + iL3;
                        iL1 = C0317Ke.l1(2);
                        hf0Var = (hf0) u2.c;
                        if (hf0Var == ef0Var) {
                            iL1 *= 2;
                        }
                        switch (hf0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i11111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111110, i11111111111110, iL2, iC);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iP2 = 4;
                                int i11111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111, i11111111111111, iL2, iC);
                                break;
                            case 2:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i11111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111112, i11111111111112, iL2, iC);
                                break;
                            case 3:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i11111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111113, i11111111111113, iL2, iC);
                                break;
                            case 4:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i11111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111114, i11111111111114, iL2, iC);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i11111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111115, i11111111111115, iL2, iC);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i11111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111116, i11111111111116, iL2, iC);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iP2 = 1;
                                int i11111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111117, i11111111111117, iL2, iC);
                                break;
                            case 8:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iP2 = C0317Ke.k1((String) value);
                                }
                                int i11111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111118, i11111111111118, iL2, iC);
                                break;
                            case 9:
                                iP2 = ((AbstractC2748zu) ((AbstractC1820o0) value)).b(null);
                                int i11111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111119, i11111111111119, iL2, iC);
                                break;
                            case 10:
                                iA2 = ((AbstractC1820o0) value).a();
                                iN2 = C0317Ke.n1(iA2);
                                iP2 = iN2 + iA2;
                                int i111111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111110, i111111111111110, iL2, iC);
                                break;
                            case 11:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iN2 = C0317Ke.n1(iA2);
                                    iP2 = iN2 + iA2;
                                }
                                int i111111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111, i111111111111111, iL2, iC);
                                break;
                            case 12:
                                iP2 = C0317Ke.n1(((Integer) value).intValue());
                                int i111111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111112, i111111111111112, iL2, iC);
                                break;
                            case 13:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i111111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111113, i111111111111113, iL2, iC);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i111111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111114, i111111111111114, iL2, iC);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                int i111111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111115, i111111111111115, iL2, iC);
                                break;
                            case 16:
                                int iIntValue8 = ((Integer) value).intValue();
                                iP2 = C0317Ke.n1((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                                int i111111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111116, i111111111111116, iL2, iC);
                                break;
                            case 17:
                                long jLongValue8 = ((Long) value).longValue();
                                iP2 = C0317Ke.p1((jLongValue8 >> 63) ^ (jLongValue8 << 1));
                                int i111111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111117, i111111111111117, iL2, iC);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 8:
                        iP1 = key instanceof C0341Lc ? C0317Ke.V0((C0341Lc) key) : C0317Ke.k1((String) key);
                        i2 = iP1 + iL3;
                        iL1 = C0317Ke.l1(2);
                        hf0Var = (hf0) u2.c;
                        if (hf0Var == ef0Var) {
                            iL1 *= 2;
                        }
                        switch (hf0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i111111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111118, i111111111111118, iL2, iC);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iP2 = 4;
                                int i111111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111119, i111111111111119, iL2, iC);
                                break;
                            case 2:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i1111111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111110, i1111111111111110, iL2, iC);
                                break;
                            case 3:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i1111111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111, i1111111111111111, iL2, iC);
                                break;
                            case 4:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i1111111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111112, i1111111111111112, iL2, iC);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i1111111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111113, i1111111111111113, iL2, iC);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i1111111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111114, i1111111111111114, iL2, iC);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iP2 = 1;
                                int i1111111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111115, i1111111111111115, iL2, iC);
                                break;
                            case 8:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iP2 = C0317Ke.k1((String) value);
                                }
                                int i1111111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111116, i1111111111111116, iL2, iC);
                                break;
                            case 9:
                                iP2 = ((AbstractC2748zu) ((AbstractC1820o0) value)).b(null);
                                int i1111111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111117, i1111111111111117, iL2, iC);
                                break;
                            case 10:
                                iA2 = ((AbstractC1820o0) value).a();
                                iN2 = C0317Ke.n1(iA2);
                                iP2 = iN2 + iA2;
                                int i1111111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111118, i1111111111111118, iL2, iC);
                                break;
                            case 11:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iN2 = C0317Ke.n1(iA2);
                                    iP2 = iN2 + iA2;
                                }
                                int i1111111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111119, i1111111111111119, iL2, iC);
                                break;
                            case 12:
                                iP2 = C0317Ke.n1(((Integer) value).intValue());
                                int i11111111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111110, i11111111111111110, iL2, iC);
                                break;
                            case 13:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i11111111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111, i11111111111111111, iL2, iC);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i11111111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111112, i11111111111111112, iL2, iC);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                int i11111111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111113, i11111111111111113, iL2, iC);
                                break;
                            case 16:
                                int iIntValue9 = ((Integer) value).intValue();
                                iP2 = C0317Ke.n1((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                                int i11111111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111114, i11111111111111114, iL2, iC);
                                break;
                            case 17:
                                long jLongValue9 = ((Long) value).longValue();
                                iP2 = C0317Ke.p1((jLongValue9 >> 63) ^ (jLongValue9 << 1));
                                int i11111111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111115, i11111111111111115, iL2, iC);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 9:
                        iP1 = ((AbstractC2748zu) ((AbstractC1820o0) key)).b(null);
                        i2 = iP1 + iL3;
                        iL1 = C0317Ke.l1(2);
                        hf0Var = (hf0) u2.c;
                        if (hf0Var == ef0Var) {
                            iL1 *= 2;
                        }
                        switch (hf0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i11111111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111116, i11111111111111116, iL2, iC);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iP2 = 4;
                                int i11111111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111117, i11111111111111117, iL2, iC);
                                break;
                            case 2:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i11111111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111118, i11111111111111118, iL2, iC);
                                break;
                            case 3:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i11111111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111119, i11111111111111119, iL2, iC);
                                break;
                            case 4:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i111111111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111110, i111111111111111110, iL2, iC);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i111111111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111, i111111111111111111, iL2, iC);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i111111111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111112, i111111111111111112, iL2, iC);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iP2 = 1;
                                int i111111111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111113, i111111111111111113, iL2, iC);
                                break;
                            case 8:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iP2 = C0317Ke.k1((String) value);
                                }
                                int i111111111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111114, i111111111111111114, iL2, iC);
                                break;
                            case 9:
                                iP2 = ((AbstractC2748zu) ((AbstractC1820o0) value)).b(null);
                                int i111111111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111115, i111111111111111115, iL2, iC);
                                break;
                            case 10:
                                iA2 = ((AbstractC1820o0) value).a();
                                iN2 = C0317Ke.n1(iA2);
                                iP2 = iN2 + iA2;
                                int i111111111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111116, i111111111111111116, iL2, iC);
                                break;
                            case 11:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iN2 = C0317Ke.n1(iA2);
                                    iP2 = iN2 + iA2;
                                }
                                int i111111111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111117, i111111111111111117, iL2, iC);
                                break;
                            case 12:
                                iP2 = C0317Ke.n1(((Integer) value).intValue());
                                int i111111111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111118, i111111111111111118, iL2, iC);
                                break;
                            case 13:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i111111111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111119, i111111111111111119, iL2, iC);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i1111111111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111110, i1111111111111111110, iL2, iC);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                int i1111111111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111, i1111111111111111111, iL2, iC);
                                break;
                            case 16:
                                int iIntValue10 = ((Integer) value).intValue();
                                iP2 = C0317Ke.n1((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                                int i1111111111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111112, i1111111111111111112, iL2, iC);
                                break;
                            case 17:
                                long jLongValue10 = ((Long) value).longValue();
                                iP2 = C0317Ke.p1((jLongValue10 >> 63) ^ (jLongValue10 << 1));
                                int i1111111111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111113, i1111111111111111113, iL2, iC);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 10:
                        iA = ((AbstractC1820o0) key).a();
                        iN1 = C0317Ke.n1(iA);
                        iP1 = iA + iN1;
                        i2 = iP1 + iL3;
                        iL1 = C0317Ke.l1(2);
                        hf0Var = (hf0) u2.c;
                        if (hf0Var == ef0Var) {
                            iL1 *= 2;
                        }
                        switch (hf0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i1111111111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111114, i1111111111111111114, iL2, iC);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iP2 = 4;
                                int i1111111111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111115, i1111111111111111115, iL2, iC);
                                break;
                            case 2:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i1111111111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111116, i1111111111111111116, iL2, iC);
                                break;
                            case 3:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i1111111111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111117, i1111111111111111117, iL2, iC);
                                break;
                            case 4:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i1111111111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111118, i1111111111111111118, iL2, iC);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i1111111111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111119, i1111111111111111119, iL2, iC);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i11111111111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111110, i11111111111111111110, iL2, iC);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iP2 = 1;
                                int i11111111111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111, i11111111111111111111, iL2, iC);
                                break;
                            case 8:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iP2 = C0317Ke.k1((String) value);
                                }
                                int i11111111111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111112, i11111111111111111112, iL2, iC);
                                break;
                            case 9:
                                iP2 = ((AbstractC2748zu) ((AbstractC1820o0) value)).b(null);
                                int i11111111111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111113, i11111111111111111113, iL2, iC);
                                break;
                            case 10:
                                iA2 = ((AbstractC1820o0) value).a();
                                iN2 = C0317Ke.n1(iA2);
                                iP2 = iN2 + iA2;
                                int i11111111111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111114, i11111111111111111114, iL2, iC);
                                break;
                            case 11:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iN2 = C0317Ke.n1(iA2);
                                    iP2 = iN2 + iA2;
                                }
                                int i11111111111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111115, i11111111111111111115, iL2, iC);
                                break;
                            case 12:
                                iP2 = C0317Ke.n1(((Integer) value).intValue());
                                int i11111111111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111116, i11111111111111111116, iL2, iC);
                                break;
                            case 13:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i11111111111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111117, i11111111111111111117, iL2, iC);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i11111111111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111118, i11111111111111111118, iL2, iC);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                int i11111111111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111119, i11111111111111111119, iL2, iC);
                                break;
                            case 16:
                                int iIntValue11 = ((Integer) value).intValue();
                                iP2 = C0317Ke.n1((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                                int i111111111111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111110, i111111111111111111110, iL2, iC);
                                break;
                            case 17:
                                long jLongValue11 = ((Long) value).longValue();
                                iP2 = C0317Ke.p1((jLongValue11 >> 63) ^ (jLongValue11 << 1));
                                int i111111111111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111, i111111111111111111111, iL2, iC);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 11:
                        if (key instanceof C0341Lc) {
                            iP1 = C0317Ke.V0((C0341Lc) key);
                        } else {
                            iA = ((byte[]) key).length;
                            iN1 = C0317Ke.n1(iA);
                            iP1 = iA + iN1;
                        }
                        i2 = iP1 + iL3;
                        iL1 = C0317Ke.l1(2);
                        hf0Var = (hf0) u2.c;
                        if (hf0Var == ef0Var) {
                            iL1 *= 2;
                        }
                        switch (hf0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i111111111111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111112, i111111111111111111112, iL2, iC);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iP2 = 4;
                                int i111111111111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111113, i111111111111111111113, iL2, iC);
                                break;
                            case 2:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i111111111111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111114, i111111111111111111114, iL2, iC);
                                break;
                            case 3:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i111111111111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111115, i111111111111111111115, iL2, iC);
                                break;
                            case 4:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i111111111111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111116, i111111111111111111116, iL2, iC);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i111111111111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111117, i111111111111111111117, iL2, iC);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i111111111111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111118, i111111111111111111118, iL2, iC);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iP2 = 1;
                                int i111111111111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111119, i111111111111111111119, iL2, iC);
                                break;
                            case 8:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iP2 = C0317Ke.k1((String) value);
                                }
                                int i1111111111111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111110, i1111111111111111111110, iL2, iC);
                                break;
                            case 9:
                                iP2 = ((AbstractC2748zu) ((AbstractC1820o0) value)).b(null);
                                int i1111111111111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111, i1111111111111111111111, iL2, iC);
                                break;
                            case 10:
                                iA2 = ((AbstractC1820o0) value).a();
                                iN2 = C0317Ke.n1(iA2);
                                iP2 = iN2 + iA2;
                                int i1111111111111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111112, i1111111111111111111112, iL2, iC);
                                break;
                            case 11:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iN2 = C0317Ke.n1(iA2);
                                    iP2 = iN2 + iA2;
                                }
                                int i1111111111111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111113, i1111111111111111111113, iL2, iC);
                                break;
                            case 12:
                                iP2 = C0317Ke.n1(((Integer) value).intValue());
                                int i1111111111111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111114, i1111111111111111111114, iL2, iC);
                                break;
                            case 13:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i1111111111111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111115, i1111111111111111111115, iL2, iC);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i1111111111111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111116, i1111111111111111111116, iL2, iC);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                int i1111111111111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111117, i1111111111111111111117, iL2, iC);
                                break;
                            case 16:
                                int iIntValue12 = ((Integer) value).intValue();
                                iP2 = C0317Ke.n1((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                                int i1111111111111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111118, i1111111111111111111118, iL2, iC);
                                break;
                            case 17:
                                long jLongValue12 = ((Long) value).longValue();
                                iP2 = C0317Ke.p1((jLongValue12 >> 63) ^ (jLongValue12 << 1));
                                int i1111111111111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111119, i1111111111111111111119, iL2, iC);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 12:
                        iP1 = C0317Ke.n1(((Integer) key).intValue());
                        i2 = iP1 + iL3;
                        iL1 = C0317Ke.l1(2);
                        hf0Var = (hf0) u2.c;
                        if (hf0Var == ef0Var) {
                            iL1 *= 2;
                        }
                        switch (hf0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i11111111111111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111110, i11111111111111111111110, iL2, iC);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iP2 = 4;
                                int i11111111111111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111, i11111111111111111111111, iL2, iC);
                                break;
                            case 2:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i11111111111111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111112, i11111111111111111111112, iL2, iC);
                                break;
                            case 3:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i11111111111111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111113, i11111111111111111111113, iL2, iC);
                                break;
                            case 4:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i11111111111111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111114, i11111111111111111111114, iL2, iC);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i11111111111111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111115, i11111111111111111111115, iL2, iC);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i11111111111111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111116, i11111111111111111111116, iL2, iC);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iP2 = 1;
                                int i11111111111111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111117, i11111111111111111111117, iL2, iC);
                                break;
                            case 8:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iP2 = C0317Ke.k1((String) value);
                                }
                                int i11111111111111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111118, i11111111111111111111118, iL2, iC);
                                break;
                            case 9:
                                iP2 = ((AbstractC2748zu) ((AbstractC1820o0) value)).b(null);
                                int i11111111111111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111119, i11111111111111111111119, iL2, iC);
                                break;
                            case 10:
                                iA2 = ((AbstractC1820o0) value).a();
                                iN2 = C0317Ke.n1(iA2);
                                iP2 = iN2 + iA2;
                                int i111111111111111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111110, i111111111111111111111110, iL2, iC);
                                break;
                            case 11:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iN2 = C0317Ke.n1(iA2);
                                    iP2 = iN2 + iA2;
                                }
                                int i111111111111111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111, i111111111111111111111111, iL2, iC);
                                break;
                            case 12:
                                iP2 = C0317Ke.n1(((Integer) value).intValue());
                                int i111111111111111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111112, i111111111111111111111112, iL2, iC);
                                break;
                            case 13:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i111111111111111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111113, i111111111111111111111113, iL2, iC);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i111111111111111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111114, i111111111111111111111114, iL2, iC);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                int i111111111111111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111115, i111111111111111111111115, iL2, iC);
                                break;
                            case 16:
                                int iIntValue13 = ((Integer) value).intValue();
                                iP2 = C0317Ke.n1((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                                int i111111111111111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111116, i111111111111111111111116, iL2, iC);
                                break;
                            case 17:
                                long jLongValue13 = ((Long) value).longValue();
                                iP2 = C0317Ke.p1((jLongValue13 >> 63) ^ (jLongValue13 << 1));
                                int i111111111111111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111117, i111111111111111111111117, iL2, iC);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 13:
                        iP1 = C0317Ke.d1(((Integer) key).intValue());
                        i2 = iP1 + iL3;
                        iL1 = C0317Ke.l1(2);
                        hf0Var = (hf0) u2.c;
                        if (hf0Var == ef0Var) {
                            iL1 *= 2;
                        }
                        switch (hf0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i111111111111111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111118, i111111111111111111111118, iL2, iC);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iP2 = 4;
                                int i111111111111111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111119, i111111111111111111111119, iL2, iC);
                                break;
                            case 2:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i1111111111111111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111110, i1111111111111111111111110, iL2, iC);
                                break;
                            case 3:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i1111111111111111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111, i1111111111111111111111111, iL2, iC);
                                break;
                            case 4:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i1111111111111111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111112, i1111111111111111111111112, iL2, iC);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i1111111111111111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111113, i1111111111111111111111113, iL2, iC);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i1111111111111111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111114, i1111111111111111111111114, iL2, iC);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iP2 = 1;
                                int i1111111111111111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111115, i1111111111111111111111115, iL2, iC);
                                break;
                            case 8:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iP2 = C0317Ke.k1((String) value);
                                }
                                int i1111111111111111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111116, i1111111111111111111111116, iL2, iC);
                                break;
                            case 9:
                                iP2 = ((AbstractC2748zu) ((AbstractC1820o0) value)).b(null);
                                int i1111111111111111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111117, i1111111111111111111111117, iL2, iC);
                                break;
                            case 10:
                                iA2 = ((AbstractC1820o0) value).a();
                                iN2 = C0317Ke.n1(iA2);
                                iP2 = iN2 + iA2;
                                int i1111111111111111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111118, i1111111111111111111111118, iL2, iC);
                                break;
                            case 11:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iN2 = C0317Ke.n1(iA2);
                                    iP2 = iN2 + iA2;
                                }
                                int i1111111111111111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111119, i1111111111111111111111119, iL2, iC);
                                break;
                            case 12:
                                iP2 = C0317Ke.n1(((Integer) value).intValue());
                                int i11111111111111111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111110, i11111111111111111111111110, iL2, iC);
                                break;
                            case 13:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i11111111111111111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111, i11111111111111111111111111, iL2, iC);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i11111111111111111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111112, i11111111111111111111111112, iL2, iC);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                int i11111111111111111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111113, i11111111111111111111111113, iL2, iC);
                                break;
                            case 16:
                                int iIntValue14 = ((Integer) value).intValue();
                                iP2 = C0317Ke.n1((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                                int i11111111111111111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111114, i11111111111111111111111114, iL2, iC);
                                break;
                            case 17:
                                long jLongValue14 = ((Long) value).longValue();
                                iP2 = C0317Ke.p1((jLongValue14 >> 63) ^ (jLongValue14 << 1));
                                int i11111111111111111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111115, i11111111111111111111111115, iL2, iC);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 14:
                        ((Integer) key).getClass();
                        iP1 = 4;
                        i2 = iP1 + iL3;
                        iL1 = C0317Ke.l1(2);
                        hf0Var = (hf0) u2.c;
                        if (hf0Var == ef0Var) {
                            iL1 *= 2;
                        }
                        switch (hf0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i11111111111111111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111116, i11111111111111111111111116, iL2, iC);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iP2 = 4;
                                int i11111111111111111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111117, i11111111111111111111111117, iL2, iC);
                                break;
                            case 2:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i11111111111111111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111118, i11111111111111111111111118, iL2, iC);
                                break;
                            case 3:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i11111111111111111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111119, i11111111111111111111111119, iL2, iC);
                                break;
                            case 4:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i111111111111111111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111110, i111111111111111111111111110, iL2, iC);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i111111111111111111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111111, i111111111111111111111111111, iL2, iC);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i111111111111111111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111112, i111111111111111111111111112, iL2, iC);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iP2 = 1;
                                int i111111111111111111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111113, i111111111111111111111111113, iL2, iC);
                                break;
                            case 8:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iP2 = C0317Ke.k1((String) value);
                                }
                                int i111111111111111111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111114, i111111111111111111111111114, iL2, iC);
                                break;
                            case 9:
                                iP2 = ((AbstractC2748zu) ((AbstractC1820o0) value)).b(null);
                                int i111111111111111111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111115, i111111111111111111111111115, iL2, iC);
                                break;
                            case 10:
                                iA2 = ((AbstractC1820o0) value).a();
                                iN2 = C0317Ke.n1(iA2);
                                iP2 = iN2 + iA2;
                                int i111111111111111111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111116, i111111111111111111111111116, iL2, iC);
                                break;
                            case 11:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iN2 = C0317Ke.n1(iA2);
                                    iP2 = iN2 + iA2;
                                }
                                int i111111111111111111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111117, i111111111111111111111111117, iL2, iC);
                                break;
                            case 12:
                                iP2 = C0317Ke.n1(((Integer) value).intValue());
                                int i111111111111111111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111118, i111111111111111111111111118, iL2, iC);
                                break;
                            case 13:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i111111111111111111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111119, i111111111111111111111111119, iL2, iC);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i1111111111111111111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111110, i1111111111111111111111111110, iL2, iC);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                int i1111111111111111111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111111, i1111111111111111111111111111, iL2, iC);
                                break;
                            case 16:
                                int iIntValue15 = ((Integer) value).intValue();
                                iP2 = C0317Ke.n1((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                                int i1111111111111111111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111112, i1111111111111111111111111112, iL2, iC);
                                break;
                            case 17:
                                long jLongValue15 = ((Long) value).longValue();
                                iP2 = C0317Ke.p1((jLongValue15 >> 63) ^ (jLongValue15 << 1));
                                int i1111111111111111111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111113, i1111111111111111111111111113, iL2, iC);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 15:
                        ((Long) key).getClass();
                        iP1 = 8;
                        i2 = iP1 + iL3;
                        iL1 = C0317Ke.l1(2);
                        hf0Var = (hf0) u2.c;
                        if (hf0Var == ef0Var) {
                            iL1 *= 2;
                        }
                        switch (hf0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i1111111111111111111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111114, i1111111111111111111111111114, iL2, iC);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iP2 = 4;
                                int i1111111111111111111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111115, i1111111111111111111111111115, iL2, iC);
                                break;
                            case 2:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i1111111111111111111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111116, i1111111111111111111111111116, iL2, iC);
                                break;
                            case 3:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i1111111111111111111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111117, i1111111111111111111111111117, iL2, iC);
                                break;
                            case 4:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i1111111111111111111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111118, i1111111111111111111111111118, iL2, iC);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i1111111111111111111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111119, i1111111111111111111111111119, iL2, iC);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i11111111111111111111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111110, i11111111111111111111111111110, iL2, iC);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iP2 = 1;
                                int i11111111111111111111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111111, i11111111111111111111111111111, iL2, iC);
                                break;
                            case 8:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iP2 = C0317Ke.k1((String) value);
                                }
                                int i11111111111111111111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111112, i11111111111111111111111111112, iL2, iC);
                                break;
                            case 9:
                                iP2 = ((AbstractC2748zu) ((AbstractC1820o0) value)).b(null);
                                int i11111111111111111111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111113, i11111111111111111111111111113, iL2, iC);
                                break;
                            case 10:
                                iA2 = ((AbstractC1820o0) value).a();
                                iN2 = C0317Ke.n1(iA2);
                                iP2 = iN2 + iA2;
                                int i11111111111111111111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111114, i11111111111111111111111111114, iL2, iC);
                                break;
                            case 11:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iN2 = C0317Ke.n1(iA2);
                                    iP2 = iN2 + iA2;
                                }
                                int i11111111111111111111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111115, i11111111111111111111111111115, iL2, iC);
                                break;
                            case 12:
                                iP2 = C0317Ke.n1(((Integer) value).intValue());
                                int i11111111111111111111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111116, i11111111111111111111111111116, iL2, iC);
                                break;
                            case 13:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i11111111111111111111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111117, i11111111111111111111111111117, iL2, iC);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i11111111111111111111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111118, i11111111111111111111111111118, iL2, iC);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                int i11111111111111111111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111119, i11111111111111111111111111119, iL2, iC);
                                break;
                            case 16:
                                int iIntValue16 = ((Integer) value).intValue();
                                iP2 = C0317Ke.n1((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                                int i111111111111111111111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111111110, i111111111111111111111111111110, iL2, iC);
                                break;
                            case 17:
                                long jLongValue16 = ((Long) value).longValue();
                                iP2 = C0317Ke.p1((jLongValue16 >> 63) ^ (jLongValue16 << 1));
                                int i111111111111111111111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111111111, i111111111111111111111111111111, iL2, iC);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 16:
                        int iIntValue17 = ((Integer) key).intValue();
                        iP1 = C0317Ke.n1((iIntValue17 >> 31) ^ (iIntValue17 << 1));
                        i2 = iP1 + iL3;
                        iL1 = C0317Ke.l1(2);
                        hf0Var = (hf0) u2.c;
                        if (hf0Var == ef0Var) {
                            iL1 *= 2;
                        }
                        switch (hf0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i111111111111111111111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111111112, i111111111111111111111111111112, iL2, iC);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iP2 = 4;
                                int i111111111111111111111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111111113, i111111111111111111111111111113, iL2, iC);
                                break;
                            case 2:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i111111111111111111111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111111114, i111111111111111111111111111114, iL2, iC);
                                break;
                            case 3:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i111111111111111111111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111111115, i111111111111111111111111111115, iL2, iC);
                                break;
                            case 4:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i111111111111111111111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111111116, i111111111111111111111111111116, iL2, iC);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i111111111111111111111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111111117, i111111111111111111111111111117, iL2, iC);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i111111111111111111111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111111118, i111111111111111111111111111118, iL2, iC);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iP2 = 1;
                                int i111111111111111111111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111111119, i111111111111111111111111111119, iL2, iC);
                                break;
                            case 8:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iP2 = C0317Ke.k1((String) value);
                                }
                                int i1111111111111111111111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111111110, i1111111111111111111111111111110, iL2, iC);
                                break;
                            case 9:
                                iP2 = ((AbstractC2748zu) ((AbstractC1820o0) value)).b(null);
                                int i1111111111111111111111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111111111, i1111111111111111111111111111111, iL2, iC);
                                break;
                            case 10:
                                iA2 = ((AbstractC1820o0) value).a();
                                iN2 = C0317Ke.n1(iA2);
                                iP2 = iN2 + iA2;
                                int i1111111111111111111111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111111112, i1111111111111111111111111111112, iL2, iC);
                                break;
                            case 11:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iN2 = C0317Ke.n1(iA2);
                                    iP2 = iN2 + iA2;
                                }
                                int i1111111111111111111111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111111113, i1111111111111111111111111111113, iL2, iC);
                                break;
                            case 12:
                                iP2 = C0317Ke.n1(((Integer) value).intValue());
                                int i1111111111111111111111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111111114, i1111111111111111111111111111114, iL2, iC);
                                break;
                            case 13:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i1111111111111111111111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111111115, i1111111111111111111111111111115, iL2, iC);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i1111111111111111111111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111111116, i1111111111111111111111111111116, iL2, iC);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                int i1111111111111111111111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111111117, i1111111111111111111111111111117, iL2, iC);
                                break;
                            case 16:
                                int iIntValue18 = ((Integer) value).intValue();
                                iP2 = C0317Ke.n1((iIntValue18 >> 31) ^ (iIntValue18 << 1));
                                int i1111111111111111111111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111111118, i1111111111111111111111111111118, iL2, iC);
                                break;
                            case 17:
                                long jLongValue17 = ((Long) value).longValue();
                                iP2 = C0317Ke.p1((jLongValue17 >> 63) ^ (jLongValue17 << 1));
                                int i1111111111111111111111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i1111111111111111111111111111119, i1111111111111111111111111111119, iL2, iC);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 17:
                        long jLongValue18 = ((Long) key).longValue();
                        iP1 = C0317Ke.p1((jLongValue18 << 1) ^ (jLongValue18 >> 63));
                        i2 = iP1 + iL3;
                        iL1 = C0317Ke.l1(2);
                        hf0Var = (hf0) u2.c;
                        if (hf0Var == ef0Var) {
                            iL1 *= 2;
                        }
                        switch (hf0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i11111111111111111111111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111111110, i11111111111111111111111111111110, iL2, iC);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iP2 = 4;
                                int i11111111111111111111111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111111111, i11111111111111111111111111111111, iL2, iC);
                                break;
                            case 2:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i11111111111111111111111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111111112, i11111111111111111111111111111112, iL2, iC);
                                break;
                            case 3:
                                iP2 = C0317Ke.p1(((Long) value).longValue());
                                int i11111111111111111111111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111111113, i11111111111111111111111111111113, iL2, iC);
                                break;
                            case 4:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i11111111111111111111111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111111114, i11111111111111111111111111111114, iL2, iC);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i11111111111111111111111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111111115, i11111111111111111111111111111115, iL2, iC);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i11111111111111111111111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111111116, i11111111111111111111111111111116, iL2, iC);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iP2 = 1;
                                int i11111111111111111111111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111111117, i11111111111111111111111111111117, iL2, iC);
                                break;
                            case 8:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iP2 = C0317Ke.k1((String) value);
                                }
                                int i11111111111111111111111111111118 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111111118, i11111111111111111111111111111118, iL2, iC);
                                break;
                            case 9:
                                iP2 = ((AbstractC2748zu) ((AbstractC1820o0) value)).b(null);
                                int i11111111111111111111111111111119 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i11111111111111111111111111111119, i11111111111111111111111111111119, iL2, iC);
                                break;
                            case 10:
                                iA2 = ((AbstractC1820o0) value).a();
                                iN2 = C0317Ke.n1(iA2);
                                iP2 = iN2 + iA2;
                                int i111111111111111111111111111111110 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111111111110, i111111111111111111111111111111110, iL2, iC);
                                break;
                            case 11:
                                if (value instanceof C0341Lc) {
                                    iP2 = C0317Ke.V0((C0341Lc) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iN2 = C0317Ke.n1(iA2);
                                    iP2 = iN2 + iA2;
                                }
                                int i111111111111111111111111111111111 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111111111111, i111111111111111111111111111111111, iL2, iC);
                                break;
                            case 12:
                                iP2 = C0317Ke.n1(((Integer) value).intValue());
                                int i111111111111111111111111111111112 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111111111112, i111111111111111111111111111111112, iL2, iC);
                                break;
                            case 13:
                                iP2 = C0317Ke.d1(((Integer) value).intValue());
                                int i111111111111111111111111111111113 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111111111113, i111111111111111111111111111111113, iL2, iC);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iP2 = 4;
                                int i111111111111111111111111111111114 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111111111114, i111111111111111111111111111111114, iL2, iC);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                int i111111111111111111111111111111115 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111111111115, i111111111111111111111111111111115, iL2, iC);
                                break;
                            case 16:
                                int iIntValue19 = ((Integer) value).intValue();
                                iP2 = C0317Ke.n1((iIntValue19 >> 31) ^ (iIntValue19 << 1));
                                int i111111111111111111111111111111116 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111111111116, i111111111111111111111111111111116, iL2, iC);
                                break;
                            case 17:
                                long jLongValue19 = ((Long) value).longValue();
                                iP2 = C0317Ke.p1((jLongValue19 >> 63) ^ (jLongValue19 << 1));
                                int i111111111111111111111111111111117 = iP2 + iL1 + i2;
                                iC = AbstractC0329Kq.c(i111111111111111111111111111111117, i111111111111111111111111111111117, iL2, iC);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            }
        }
        return iC;
    }

    public static ZF b(Object obj, Object obj2) {
        ZF zfB = (ZF) obj;
        ZF zf = (ZF) obj2;
        if (!zf.isEmpty()) {
            if (!zfB.f1491a) {
                zfB = zfB.b();
            }
            zfB.a();
            if (!zf.isEmpty()) {
                zfB.putAll(zf);
            }
        }
        return zfB;
    }

    public static void c(Object obj) {
        ((ZF) obj).f1491a = false;
    }
}
