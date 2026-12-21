package a;

import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.extractor.ts.PsExtractor;
import java.nio.charset.Charset;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class Zb0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1508a;

    public static final AbstractC2730zd0 c(Gd0 gd0, C1174fe c1174fe, String str, Cd0 cd0, AbstractC1646lj abstractC1646lj) {
        C2559xS c2559xS;
        AbstractC0155Dy.u(gd0, "<this>");
        AbstractC0155Dy.u(abstractC1646lj, "extras");
        if (cd0 != null) {
            Fd0 viewModelStore = gd0.getViewModelStore();
            AbstractC0155Dy.u(viewModelStore, "store");
            c2559xS = new C2559xS(viewModelStore, cd0, abstractC1646lj);
        } else {
            boolean z = gd0 instanceof InterfaceC1036dv;
            if (z) {
                Fd0 viewModelStore2 = gd0.getViewModelStore();
                Cd0 defaultViewModelProviderFactory = ((InterfaceC1036dv) gd0).getDefaultViewModelProviderFactory();
                AbstractC0155Dy.u(viewModelStore2, "store");
                AbstractC0155Dy.u(defaultViewModelProviderFactory, "factory");
                c2559xS = new C2559xS(viewModelStore2, defaultViewModelProviderFactory, abstractC1646lj);
            } else {
                Cd0 defaultViewModelProviderFactory2 = z ? ((InterfaceC1036dv) gd0).getDefaultViewModelProviderFactory() : C0453Pl.f950a;
                AbstractC1646lj defaultViewModelCreationExtras = z ? ((InterfaceC1036dv) gd0).getDefaultViewModelCreationExtras() : C1490jj.b;
                AbstractC0155Dy.u(defaultViewModelProviderFactory2, "factory");
                AbstractC0155Dy.u(defaultViewModelCreationExtras, "extras");
                c2559xS = new C2559xS(gd0.getViewModelStore(), defaultViewModelProviderFactory2, defaultViewModelCreationExtras);
            }
        }
        return str != null ? ((G8) c2559xS.b).x(c1174fe, str) : c2559xS.j(c1174fe);
    }

    public static void e(Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 30) {
            AbstractC1875oe0.a(window, z);
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
    }

    public static int f(long j, byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            Zb0 zb0 = AbstractC1016dc0.f1725a;
            if (i > -12) {
                return -1;
            }
            return i;
        }
        if (i2 == 1) {
            return AbstractC1016dc0.c(i, Rb0.g(bArr, j));
        }
        if (i2 == 2) {
            return AbstractC1016dc0.d(i, Rb0.g(bArr, j), Rb0.g(bArr, j + 1));
        }
        throw new AssertionError();
    }

    public static final AbstractC2730zd0 g(C1174fe c1174fe, Gd0 gd0, Cd0 cd0, AbstractC1646lj abstractC1646lj, InterfaceC1411ih interfaceC1411ih) {
        C1800nh c1800nh = (C1800nh) interfaceC1411ih;
        c1800nh.b0(1673618944);
        AbstractC2730zd0 abstractC2730zd0C = c(gd0, c1174fe, null, cd0, abstractC1646lj);
        c1800nh.u(false);
        return abstractC2730zd0C;
    }

    public final String a(int i, int i2, byte[] bArr) {
        switch (this.f1508a) {
            case 0:
                if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
                }
                int i3 = i + i2;
                char[] cArr = new char[i2];
                int i4 = 0;
                while (i < i3) {
                    byte b = bArr[i];
                    if (b < 0) {
                        break;
                    }
                    i++;
                    cArr[i4] = (char) b;
                    i4++;
                }
                while (true) {
                    if (i >= i3) {
                        return new String(cArr, 0, i4);
                    }
                    int i5 = i + 1;
                    byte b2 = bArr[i];
                    if (b2 >= 0) {
                        int i6 = i4 + 1;
                        cArr[i4] = (char) b2;
                        while (i5 < i3) {
                            byte b3 = bArr[i5];
                            if (b3 < 0) {
                                break;
                            }
                            i5++;
                            cArr[i6] = (char) b3;
                            i6++;
                        }
                        i4 = i6;
                        i = i5;
                    } else if (b2 < -32) {
                        if (i5 >= i3) {
                            throw C0414Ny.b();
                        }
                        i += 2;
                        byte b4 = bArr[i5];
                        int i7 = i4 + 1;
                        if (b2 < -62 || AbstractC0569Tx.F(b4)) {
                            throw C0414Ny.b();
                        }
                        cArr[i4] = (char) ((b4 & Utf8.REPLACEMENT_BYTE) | ((b2 & 31) << 6));
                        i4 = i7;
                    } else {
                        if (b2 >= -16) {
                            if (i5 >= i3 - 2) {
                                throw C0414Ny.b();
                            }
                            byte b5 = bArr[i5];
                            int i8 = i + 3;
                            byte b6 = bArr[i + 2];
                            i += 4;
                            byte b7 = bArr[i8];
                            int i9 = i4 + 1;
                            if (!AbstractC0569Tx.F(b5)) {
                                if ((((b5 + 112) + (b2 << 28)) >> 30) == 0 && !AbstractC0569Tx.F(b6) && !AbstractC0569Tx.F(b7)) {
                                    int i10 = ((b5 & Utf8.REPLACEMENT_BYTE) << 12) | ((b2 & 7) << 18) | ((b6 & Utf8.REPLACEMENT_BYTE) << 6) | (b7 & Utf8.REPLACEMENT_BYTE);
                                    cArr[i4] = (char) ((i10 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                                    cArr[i9] = (char) ((i10 & AnalyticsListener.EVENT_DRM_KEYS_LOADED) + Utf8.LOG_SURROGATE_HEADER);
                                    i4 += 2;
                                }
                            }
                            throw C0414Ny.b();
                        }
                        if (i5 >= i3 - 1) {
                            throw C0414Ny.b();
                        }
                        int i11 = i + 2;
                        byte b8 = bArr[i5];
                        i += 3;
                        byte b9 = bArr[i11];
                        int i12 = i4 + 1;
                        if (AbstractC0569Tx.F(b8) || ((b2 == -32 && b8 < -96) || ((b2 == -19 && b8 >= -96) || AbstractC0569Tx.F(b9)))) {
                            throw C0414Ny.b();
                        }
                        cArr[i4] = (char) (((b8 & Utf8.REPLACEMENT_BYTE) << 6) | ((b2 & 15) << 12) | (b9 & Utf8.REPLACEMENT_BYTE));
                        i4 = i12;
                    }
                }
                break;
            default:
                Charset charset = AbstractC1973py.f2364a;
                String str = new String(bArr, i, i2, charset);
                if (str.contains("�") && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i, i2 + i))) {
                    throw C0414Ny.b();
                }
                return str;
        }
    }

    public final int b(CharSequence charSequence, byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        char cCharAt;
        long j;
        String str;
        String str2;
        int i5;
        char cCharAt2;
        switch (this.f1508a) {
            case 0:
                int length = charSequence.length();
                int i6 = i2 + i;
                int i7 = 0;
                while (i7 < length && (i4 = i7 + i) < i6 && (cCharAt = charSequence.charAt(i7)) < 128) {
                    bArr[i4] = (byte) cCharAt;
                    i7++;
                }
                if (i7 == length) {
                    return i + length;
                }
                int i8 = i + i7;
                while (true) {
                    if (i7 >= length) {
                        return i8;
                    }
                    char cCharAt3 = charSequence.charAt(i7);
                    if (cCharAt3 < 128 && i8 < i6) {
                        bArr[i8] = (byte) cCharAt3;
                        i8++;
                    } else if (cCharAt3 < 2048 && i8 <= i6 - 2) {
                        int i9 = i8 + 1;
                        bArr[i8] = (byte) ((cCharAt3 >>> 6) | 960);
                        i8 += 2;
                        bArr[i9] = (byte) ((cCharAt3 & '?') | 128);
                    } else {
                        if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || i8 > i6 - 3) {
                            if (i8 > i6 - 4) {
                                if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i3 = i7 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt3, charSequence.charAt(i3)))) {
                                    throw new C0859bc0(i7, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt3 + " at index " + i8);
                            }
                            int i10 = i7 + 1;
                            if (i10 != charSequence.length()) {
                                char cCharAt4 = charSequence.charAt(i10);
                                if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                    int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                    bArr[i8] = (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                                    bArr[i8 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i11 = i8 + 3;
                                    bArr[i8 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i8 += 4;
                                    bArr[i11] = (byte) ((codePoint & 63) | 128);
                                    i7 = i10;
                                } else {
                                    i7 = i10;
                                }
                            }
                            throw new C0859bc0(i7 - 1, length);
                        }
                        bArr[i8] = (byte) ((cCharAt3 >>> '\f') | 480);
                        int i12 = i8 + 2;
                        bArr[i8 + 1] = (byte) (((cCharAt3 >>> 6) & 63) | 128);
                        i8 += 3;
                        bArr[i12] = (byte) ((cCharAt3 & '?') | 128);
                    }
                    i7++;
                }
                break;
            default:
                long j2 = i;
                long j3 = ((long) i2) + j2;
                int length2 = charSequence.length();
                String str3 = " at index ";
                String str4 = "Failed writing ";
                if (length2 > i2 || bArr.length - i2 < i) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length2 - 1) + " at index " + (i + i2));
                }
                int i13 = 0;
                while (true) {
                    j = 1;
                    if (i13 >= length2 || (cCharAt2 = charSequence.charAt(i13)) >= 128) {
                        break;
                    }
                    Rb0.o(bArr, j2, (byte) cCharAt2);
                    i13++;
                    j2 = 1 + j2;
                }
                if (i13 != length2) {
                    while (true) {
                        if (i13 >= length2) {
                            break;
                        }
                        char cCharAt5 = charSequence.charAt(i13);
                        if (cCharAt5 < 128 && j2 < j3) {
                            Rb0.o(bArr, j2, (byte) cCharAt5);
                            str2 = str4;
                            j2 += j;
                            str = str3;
                        } else if (cCharAt5 >= 2048 || j2 > j3 - 2) {
                            str = str3;
                            str2 = str4;
                            if ((cCharAt5 >= 55296 && 57343 >= cCharAt5) || j2 > j3 - 3) {
                                if (j2 > j3 - 4) {
                                    if (55296 <= cCharAt5 && cCharAt5 <= 57343 && ((i5 = i13 + 1) == length2 || !Character.isSurrogatePair(cCharAt5, charSequence.charAt(i5)))) {
                                        throw new C0859bc0(i13, length2);
                                    }
                                    throw new ArrayIndexOutOfBoundsException(str2 + cCharAt5 + str + j2);
                                }
                                int i14 = i13 + 1;
                                if (i14 != length2) {
                                    char cCharAt6 = charSequence.charAt(i14);
                                    if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                        int codePoint2 = Character.toCodePoint(cCharAt5, cCharAt6);
                                        Rb0.o(bArr, j2, (byte) ((codePoint2 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                        Rb0.o(bArr, j2 + 1, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        long j4 = 3 + j2;
                                        Rb0.o(bArr, j2 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        j2 += 4;
                                        Rb0.o(bArr, j4, (byte) ((codePoint2 & 63) | 128));
                                        i13 = i14;
                                    } else {
                                        i13 = i14;
                                    }
                                }
                                throw new C0859bc0(i13 - 1, length2);
                            }
                            Rb0.o(bArr, j2, (byte) ((cCharAt5 >>> '\f') | 480));
                            long j5 = j2 + 2;
                            Rb0.o(bArr, j2 + 1, (byte) (((cCharAt5 >>> 6) & 63) | 128));
                            j2 += 3;
                            Rb0.o(bArr, j5, (byte) ((cCharAt5 & '?') | 128));
                        } else {
                            str = str3;
                            str2 = str4;
                            long j6 = j2 + j;
                            Rb0.o(bArr, j2, (byte) ((cCharAt5 >>> 6) | 960));
                            j2 += 2;
                            Rb0.o(bArr, j6, (byte) ((cCharAt5 & '?') | 128));
                        }
                        i13++;
                        str3 = str;
                        str4 = str2;
                        j = 1;
                    }
                }
                return (int) j2;
        }
    }

    public final int d(int i, int i2, byte[] bArr) {
        int i3;
        int i4 = i;
        switch (this.f1508a) {
            case 0:
                break;
            default:
                if ((i4 | i2 | (bArr.length - i2)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
                }
                long j = i4;
                int i5 = (int) (((long) i2) - j);
                long j2 = 1;
                if (i5 >= 16) {
                    int i6 = 8 - (((int) j) & 7);
                    long j3 = j;
                    i3 = 0;
                    while (true) {
                        if (i3 >= i6) {
                            while (true) {
                                int i7 = i3 + 8;
                                if (i7 > i5) {
                                    break;
                                }
                                if ((Rb0.c.h(Rb0.f + j3, bArr) & (-9187201950435737472L)) != 0) {
                                    break;
                                }
                                j3 += 8;
                                i3 = i7;
                            }
                            while (true) {
                                if (i3 >= i5) {
                                    i3 = i5;
                                    break;
                                }
                                long j4 = j3 + 1;
                                if (Rb0.g(bArr, j3) < 0) {
                                    break;
                                }
                                i3++;
                                j3 = j4;
                            }
                        } else {
                            long j5 = j3 + 1;
                            if (Rb0.g(bArr, j3) < 0) {
                                break;
                            }
                            i3++;
                            j3 = j5;
                        }
                    }
                } else {
                    i3 = 0;
                }
                int i8 = i5 - i3;
                long j6 = j + ((long) i3);
                while (true) {
                    byte bG = 0;
                    while (i8 > 0) {
                        long j7 = j6 + j2;
                        bG = Rb0.g(bArr, j6);
                        if (bG < 0) {
                            j6 = j7;
                            break;
                        }
                        i8--;
                        j6 = j7;
                    }
                    if (i8 == 0) {
                        return 0;
                    }
                    int i9 = i8 - 1;
                    if (bG < -32) {
                        if (i9 == 0) {
                            return bG;
                        }
                        i8 -= 2;
                        if (bG >= -62) {
                            long j8 = j6 + j2;
                            if (Rb0.g(bArr, j6) <= -65) {
                                j6 = j8;
                                j2 = 1;
                            }
                        }
                        return -1;
                    }
                    if (bG < -16) {
                        if (i9 < 2) {
                            return f(j6, bArr, bG, i9);
                        }
                        i8 -= 3;
                        long j9 = j6 + j2;
                        byte bG2 = Rb0.g(bArr, j6);
                        if (bG2 <= -65 && ((bG != -32 || bG2 >= -96) && (bG != -19 || bG2 < -96))) {
                            j6 += 2;
                            if (Rb0.g(bArr, j9) <= -65) {
                                j2 = 1;
                            }
                        }
                        return -1;
                    }
                    if (i9 < 3) {
                        return f(j6, bArr, bG, i9);
                    }
                    i8 -= 4;
                    long j10 = j6 + j2;
                    byte bG3 = Rb0.g(bArr, j6);
                    if (bG3 <= -65) {
                        if ((((bG3 + 112) + (bG << 28)) >> 30) == 0) {
                            long j11 = j6 + 2;
                            if (Rb0.g(bArr, j10) <= -65) {
                                j6 += 3;
                                if (Rb0.g(bArr, j11) <= -65) {
                                    j2 = 1;
                                }
                            }
                        }
                    }
                    return -1;
                }
        }
        while (i4 < i2 && bArr[i4] >= 0) {
            i4++;
        }
        if (i4 >= i2) {
            return 0;
        }
        while (i4 < i2) {
            int i10 = i4 + 1;
            byte b = bArr[i4];
            if (b < 0) {
                if (b < -32) {
                    if (i10 >= i2) {
                        return b;
                    }
                    if (b >= -62) {
                        i4 += 2;
                        if (bArr[i10] > -65) {
                        }
                    }
                    return -1;
                }
                if (b < -16) {
                    if (i10 >= i2 - 1) {
                        return AbstractC1016dc0.a(i10, i2, bArr);
                    }
                    int i11 = i4 + 2;
                    byte b2 = bArr[i10];
                    if (b2 <= -65 && ((b != -32 || b2 >= -96) && (b != -19 || b2 < -96))) {
                        i4 += 3;
                        if (bArr[i11] > -65) {
                        }
                    }
                    return -1;
                }
                if (i10 >= i2 - 2) {
                    return AbstractC1016dc0.a(i10, i2, bArr);
                }
                int i12 = i4 + 2;
                byte b3 = bArr[i10];
                if (b3 <= -65) {
                    if ((((b3 + 112) + (b << 28)) >> 30) == 0) {
                        int i13 = i4 + 3;
                        if (bArr[i12] <= -65) {
                            i4 += 4;
                            if (bArr[i13] > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
            i4 = i10;
        }
        return 0;
    }
}
