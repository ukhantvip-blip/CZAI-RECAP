package a;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: a.kq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1575kq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2090a;
    public final int b;
    public final long c;
    public final byte[] d;

    public C1575kq(int i, int i2, byte[] bArr) {
        this(-1L, bArr, i, i2);
    }

    public static C1575kq a(long j, ByteOrder byteOrder) {
        long[] jArr = {j};
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C1887oq.C[4]]);
        byteBufferWrap.order(byteOrder);
        byteBufferWrap.putInt((int) jArr[0]);
        return new C1575kq(4, 1, byteBufferWrap.array());
    }

    public static C1575kq b(C1731mq c1731mq, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C1887oq.C[5]]);
        byteBufferWrap.order(byteOrder);
        C1731mq c1731mq2 = new C1731mq[]{c1731mq}[0];
        byteBufferWrap.putInt((int) c1731mq2.f2200a);
        byteBufferWrap.putInt((int) c1731mq2.b);
        return new C1575kq(5, 1, byteBufferWrap.array());
    }

    public static C1575kq c(int i, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C1887oq.C[3]]);
        byteBufferWrap.order(byteOrder);
        byteBufferWrap.putShort((short) new int[]{i}[0]);
        return new C1575kq(3, 1, byteBufferWrap.array());
    }

    public final double d(ByteOrder byteOrder) throws Throwable {
        Object objG = g(byteOrder);
        if (objG == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (objG instanceof String) {
            return Double.parseDouble((String) objG);
        }
        if (objG instanceof long[]) {
            long[] jArr = (long[]) objG;
            if (jArr.length == 1) {
                return jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objG instanceof int[]) {
            int[] iArr = (int[]) objG;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objG instanceof double[]) {
            double[] dArr = (double[]) objG;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objG instanceof C1731mq[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        C1731mq[] c1731mqArr = (C1731mq[]) objG;
        if (c1731mqArr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        C1731mq c1731mq = c1731mqArr[0];
        return c1731mq.f2200a / c1731mq.b;
    }

    public final int e(ByteOrder byteOrder) {
        Object objG = g(byteOrder);
        if (objG == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (objG instanceof String) {
            return Integer.parseInt((String) objG);
        }
        if (objG instanceof long[]) {
            long[] jArr = (long[]) objG;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objG instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objG;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    public final String f(ByteOrder byteOrder) {
        Object objG = g(byteOrder);
        if (objG == null) {
            return null;
        }
        if (objG instanceof String) {
            return (String) objG;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (objG instanceof long[]) {
            long[] jArr = (long[]) objG;
            while (i < jArr.length) {
                sb.append(jArr[i]);
                i++;
                if (i != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objG instanceof int[]) {
            int[] iArr = (int[]) objG;
            while (i < iArr.length) {
                sb.append(iArr[i]);
                i++;
                if (i != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objG instanceof double[]) {
            double[] dArr = (double[]) objG;
            while (i < dArr.length) {
                sb.append(dArr[i]);
                i++;
                if (i != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(objG instanceof C1731mq[])) {
            return null;
        }
        C1731mq[] c1731mqArr = (C1731mq[]) objG;
        while (i < c1731mqArr.length) {
            sb.append(c1731mqArr[i].f2200a);
            sb.append('/');
            sb.append(c1731mqArr[i].b);
            i++;
            if (i != c1731mqArr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0171 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0032: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:17:0x0032 */
    /* JADX WARN: Type inference failed for: r15v23, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v24, types: [java.io.Serializable, long[]] */
    /* JADX WARN: Type inference failed for: r15v25, types: [a.mq[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v26, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v27, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v28, types: [a.mq[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v29, types: [double[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v30, types: [double[], java.io.Serializable] */
    public final Serializable g(ByteOrder byteOrder) throws Throwable {
        C1497jq c1497jq;
        InputStream inputStream;
        byte b;
        int length = 0;
        byte[] bArr = this.d;
        InputStream inputStream2 = null;
        try {
            try {
                c1497jq = new C1497jq(bArr);
                try {
                    c1497jq.b = byteOrder;
                    int i = this.f2090a;
                    int i2 = this.b;
                    switch (i) {
                        case 1:
                        case 6:
                            if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                                String str = new String(bArr, C1887oq.L);
                                try {
                                    c1497jq.close();
                                    break;
                                } catch (IOException e) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
                                }
                                return str;
                            }
                            String str2 = new String(new char[]{(char) (b + 48)});
                            try {
                                c1497jq.close();
                                break;
                            } catch (IOException e2) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                            }
                            return str2;
                        case 2:
                        case 7:
                            if (i2 >= C1887oq.D.length) {
                                int i3 = 0;
                                while (true) {
                                    byte[] bArr2 = C1887oq.D;
                                    if (i3 >= bArr2.length) {
                                        length = bArr2.length;
                                        break;
                                    }
                                    if (bArr[i3] != bArr2[i3]) {
                                        break;
                                    }
                                    i3++;
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            while (length < i2) {
                                byte b2 = bArr[length];
                                if (b2 == 0) {
                                    break;
                                }
                                if (b2 >= 32) {
                                    sb.append((char) b2);
                                } else {
                                    sb.append('?');
                                }
                                length++;
                            }
                            String string = sb.toString();
                            try {
                                c1497jq.close();
                                break;
                            } catch (IOException e3) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                            }
                            return string;
                        case 3:
                            ?? r15 = new int[i2];
                            while (length < i2) {
                                r15[length] = c1497jq.readUnsignedShort();
                                length++;
                            }
                            try {
                                c1497jq.close();
                                break;
                            } catch (IOException e4) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                            }
                            return r15;
                        case 4:
                            ?? r16 = new long[i2];
                            while (length < i2) {
                                r16[length] = ((long) c1497jq.readInt()) & 4294967295L;
                                length++;
                            }
                            try {
                                c1497jq.close();
                                break;
                            } catch (IOException e5) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e5);
                            }
                            return r16;
                        case 5:
                            ?? r17 = new C1731mq[i2];
                            while (length < i2) {
                                r17[length] = new C1731mq(((long) c1497jq.readInt()) & 4294967295L, ((long) c1497jq.readInt()) & 4294967295L);
                                length++;
                            }
                            try {
                                c1497jq.close();
                                break;
                            } catch (IOException e6) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                            }
                            return r17;
                        case 8:
                            ?? r18 = new int[i2];
                            while (length < i2) {
                                r18[length] = c1497jq.readShort();
                                length++;
                            }
                            try {
                                c1497jq.close();
                                break;
                            } catch (IOException e7) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                            }
                            return r18;
                        case 9:
                            ?? r19 = new int[i2];
                            while (length < i2) {
                                r19[length] = c1497jq.readInt();
                                length++;
                            }
                            try {
                                c1497jq.close();
                                break;
                            } catch (IOException e8) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e8);
                            }
                            return r19;
                        case 10:
                            ?? r110 = new C1731mq[i2];
                            while (length < i2) {
                                r110[length] = new C1731mq(c1497jq.readInt(), c1497jq.readInt());
                                length++;
                            }
                            try {
                                c1497jq.close();
                                break;
                            } catch (IOException e9) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e9);
                            }
                            return r110;
                        case 11:
                            ?? r111 = new double[i2];
                            while (length < i2) {
                                r111[length] = c1497jq.readFloat();
                                length++;
                            }
                            try {
                                c1497jq.close();
                                break;
                            } catch (IOException e10) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                            }
                            return r111;
                        case 12:
                            ?? r112 = new double[i2];
                            while (length < i2) {
                                r112[length] = c1497jq.readDouble();
                                length++;
                            }
                            try {
                                c1497jq.close();
                                break;
                            } catch (IOException e11) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                            }
                            return r112;
                        default:
                            try {
                                c1497jq.close();
                                break;
                            } catch (IOException e12) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                            }
                            return null;
                    }
                } catch (IOException e13) {
                    e = e13;
                    Log.w("ExifInterface", "IOException occurred during reading a value", e);
                    if (c1497jq != null) {
                        try {
                            c1497jq.close();
                        } catch (IOException e14) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException e15) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                    }
                }
                throw th;
            }
        } catch (IOException e16) {
            e = e16;
            c1497jq = null;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream2 != null) {
                inputStream2.close();
            }
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(C1887oq.B[this.f2090a]);
        sb.append(", data length:");
        return J7.n(sb, this.d.length, ")");
    }

    public C1575kq(long j, byte[] bArr, int i, int i2) {
        this.f2090a = i;
        this.b = i2;
        this.c = j;
        this.d = bArr;
    }
}
