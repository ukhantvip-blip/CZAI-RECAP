package a;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: a.ka, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1554ka {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f2076a = Charset.forName("UTF-8");

    /* JADX WARN: Code duplicated, block: B:37:0x00b9  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e2, code lost:
    
        if (r7 != 4) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] a(java.lang.String r15) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.AbstractC1554ka.a(java.lang.String):byte[]");
    }

    public static byte[] b(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = AbstractC1476ja.v;
        int i = (length / 3) * 4;
        if (length % 3 > 0) {
            i += 4;
        }
        byte[] bArr3 = new byte[i];
        int i2 = 0;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            int i5 = i2 + 3;
            if (i5 > length) {
                break;
            }
            int i6 = (bArr[i2 + 2] & 255) | ((bArr[i2] & 255) << 16) | ((bArr[i2 + 1] & 255) << 8);
            bArr3[i4] = bArr2[(i6 >> 18) & 63];
            bArr3[i4 + 1] = bArr2[(i6 >> 12) & 63];
            bArr3[i4 + 2] = bArr2[(i6 >> 6) & 63];
            bArr3[i4 + 3] = bArr2[i6 & 63];
            int i7 = i4 + 4;
            i3--;
            if (i3 == 0) {
                i4 += 5;
                bArr3[i7] = 10;
                i3 = 19;
            } else {
                i4 = i7;
            }
            i2 = i5;
        }
        if (i2 == length - 1) {
            int i8 = (bArr[i2] & 255) << 4;
            bArr3[i4] = bArr2[(i8 >> 6) & 63];
            bArr3[i4 + 1] = bArr2[i8 & 63];
            bArr3[i4 + 2] = 61;
            bArr3[i4 + 3] = 61;
        } else if (i2 == length - 2) {
            int i9 = ((bArr[i2 + 1] & 255) << 2) | ((bArr[i2] & 255) << 10);
            bArr3[i4] = bArr2[(i9 >> 12) & 63];
            bArr3[i4 + 1] = bArr2[(i9 >> 6) & 63];
            bArr3[i4 + 2] = bArr2[i9 & 63];
            bArr3[i4 + 3] = 61;
        }
        return bArr3;
    }
}
