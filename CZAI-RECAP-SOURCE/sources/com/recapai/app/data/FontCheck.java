package com.recapai.app.data;

import a.AbstractC0129Cy;
import a.AbstractC0155Dy;
import a.AbstractC0523Sd;
import a.AbstractC0621Vx;
import a.AbstractC0673Xx;
import a.AbstractC1060e9;
import a.AbstractC1500jt;
import a.AbstractC2205sx;
import a.C1268gt;
import a.C2659yj;
import a.EB;
import a.InterfaceC0172Ep;
import a.JE;
import a.Q1;
import android.graphics.Typeface;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class FontCheck {
    public static final FontCheck INSTANCE = new FontCheck();
    private static final EB sampleCodePoints$delegate = AbstractC0673Xx.L(new C2659yj(3));
    private static final ConcurrentHashMap<String, Cached> cache = new ConcurrentHashMap<>();
    public static final int $stable = 8;

    public static final class Cached {
        private final String key;
        private final Typeface typeface;

        public Cached(String str, Typeface typeface) {
            AbstractC0155Dy.u(str, "key");
            this.key = str;
            this.typeface = typeface;
        }

        public final String getKey() {
            return this.key;
        }

        public final Typeface getTypeface() {
            return this.typeface;
        }
    }

    public interface Reader {
        long getSize();

        byte[] read(long j, int i);
    }

    public enum Result {
        OK,
        NOT_A_FONT,
        NO_UNICODE_CMAP,
        NO_MYANMAR;

        private static final /* synthetic */ InterfaceC0172Ep $ENTRIES = AbstractC0155Dy.E(values());

        public static InterfaceC0172Ep getEntries() {
            return $ENTRIES;
        }
    }

    private FontCheck() {
    }

    private final Boolean coversFormat12(byte[] bArr, int i) {
        int[] iArr;
        int i2 = i + 16;
        if (i2 > bArr.length) {
            return null;
        }
        int i3 = 12;
        long jU32 = u32(bArr, i + 12);
        if (jU32 >= 0) {
            if ((((long) 12) * jU32) + ((long) i2) <= bArr.length) {
                int[] sampleCodePoints = getSampleCodePoints();
                int length = sampleCodePoints.length;
                boolean z = false;
                int i4 = 0;
                while (i4 < length) {
                    int i5 = sampleCodePoints[i4];
                    Iterable iterableG0 = AbstractC2205sx.g0(0, (int) jU32);
                    if (!(iterableG0 instanceof Collection) || !((Collection) iterableG0).isEmpty()) {
                        Iterator it = iterableG0.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                int iA = (((AbstractC0621Vx) it).a() * i3) + i2;
                                FontCheck fontCheck = INSTANCE;
                                long jU33 = fontCheck.u32(bArr, iA);
                                long jU34 = fontCheck.u32(bArr, iA + 4);
                                iArr = sampleCodePoints;
                                long j = i5;
                                if (jU33 > j || j > jU34) {
                                    sampleCodePoints = iArr;
                                    i3 = 12;
                                }
                            }
                        }
                        i4++;
                        sampleCodePoints = iArr;
                        i3 = 12;
                    }
                    return Boolean.valueOf(z);
                }
                z = true;
                return Boolean.valueOf(z);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    private final Boolean coversFormat4(byte[] bArr, int i) {
        boolean z;
        int i2;
        boolean z2;
        int iU16;
        int i3 = i + 14;
        if (i3 > bArr.length) {
            return null;
        }
        int iU17 = u16(bArr, i + 6);
        int i4 = i3 + iU17 + 2;
        int i5 = i4 + iU17;
        int i6 = i5 + iU17;
        if (i6 + iU17 > bArr.length) {
            return null;
        }
        for (int i7 : getSampleCodePoints()) {
            if (i7 > 65535) {
                z2 = false;
            } else {
                int i8 = iU17 / 2;
                int i9 = 0;
                while (true) {
                    if (i9 < i8) {
                        FontCheck fontCheck = INSTANCE;
                        int i10 = i9 * 2;
                        if (i7 <= fontCheck.u16(bArr, i3 + i10)) {
                            int iU18 = fontCheck.u16(bArr, i4 + i10);
                            if (i7 >= iU18) {
                                int iU19 = fontCheck.u16(bArr, i5 + i10);
                                int i11 = i6 + i10;
                                int iU110 = fontCheck.u16(bArr, i11);
                                if (iU110 == 0) {
                                    i2 = (i7 + iU19) & 65535;
                                    break;
                                }
                                int i12 = ((i7 - iU18) * 2) + i11 + iU110;
                                if (i12 + 2 <= bArr.length && (iU16 = fontCheck.u16(bArr, i12)) != 0) {
                                    i2 = (iU16 + iU19) & 65535;
                                    break;
                                }
                            }
                        } else {
                            i9++;
                        }
                    }
                    i2 = 0;
                    break;
                }
                if (i2 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (!z2) {
                z = false;
                return Boolean.valueOf(z);
            }
        }
        z = true;
        return Boolean.valueOf(z);
    }

    private final int[] getSampleCodePoints() {
        Object value = sampleCodePoints$delegate.getValue();
        AbstractC0155Dy.t(value, "getValue(...)");
        return (int[]) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int[] sampleCodePoints_delegate$lambda$1() {
        return SubtitleFonts.SAMPLE_TEXT.codePoints().filter(new C1268gt()).distinct().toArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean sampleCodePoints_delegate$lambda$1$lambda$0(int i) {
        return !Character.isWhitespace(i);
    }

    private final int u16(byte[] bArr, int i) {
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }

    private final long u32(byte[] bArr, int i) {
        return ((long) u16(bArr, i + 2)) | (((long) u16(bArr, i)) << 16);
    }

    public final Result check(File file) {
        AbstractC0155Dy.u(file, "file");
        if (!file.exists() || file.length() < 12) {
            return Result.NOT_A_FONT;
        }
        try {
            final RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                Result resultCheck = INSTANCE.check(new Reader(randomAccessFile) { // from class: com.recapai.app.data.FontCheck$check$1$1
                    final /* synthetic */ RandomAccessFile $raf;
                    private final long size;

                    {
                        this.$raf = randomAccessFile;
                        this.size = randomAccessFile.length();
                    }

                    @Override // com.recapai.app.data.FontCheck.Reader
                    public long getSize() {
                        return this.size;
                    }

                    @Override // com.recapai.app.data.FontCheck.Reader
                    public byte[] read(long j, int i) throws IOException {
                        if (j < 0 || i < 0 || ((long) i) + j > getSize()) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                        byte[] bArr = new byte[i];
                        this.$raf.seek(j);
                        this.$raf.readFully(bArr);
                        return bArr;
                    }
                });
                AbstractC0129Cy.m(randomAccessFile, null);
                return resultCheck;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC0129Cy.m(randomAccessFile, th);
                    throw th2;
                }
            }
        } catch (Throwable unused) {
            return Result.NOT_A_FONT;
        }
    }

    public final AbstractC1500jt composeFamily(File file) {
        Typeface typefaceLoadTypeface = loadTypeface(file);
        if (typefaceLoadTypeface != null) {
            return new JE(new Q1(typefaceLoadTypeface, 4));
        }
        return null;
    }

    public final boolean isBroken(File file) {
        return file != null && file.exists() && loadTypeface(file) == null;
    }

    public final Typeface loadTypeface(File file) {
        Typeface typefaceBuild;
        if (file == null) {
            return null;
        }
        try {
            if (!file.exists()) {
                return null;
            }
            String str = file.length() + ":" + file.lastModified();
            Cached cached = cache.get(file.getAbsolutePath());
            if (cached != null) {
                if (!AbstractC0155Dy.n(cached.getKey(), str)) {
                    cached = null;
                }
                if (cached != null) {
                    return cached.getTypeface();
                }
            }
            if (check(file) == Result.OK) {
                try {
                    typefaceBuild = new Typeface.Builder(file).build();
                } catch (Throwable unused) {
                    typefaceBuild = null;
                }
            } else {
                typefaceBuild = null;
            }
            cache.put(file.getAbsolutePath(), new Cached(str, typefaceBuild));
            return typefaceBuild;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public final Result check(byte[] bArr) {
        AbstractC0155Dy.u(bArr, "bytes");
        try {
            return check(new Reader(bArr) { // from class: com.recapai.app.data.FontCheck.check.2
                final /* synthetic */ byte[] $bytes;
                private final long size;

                {
                    this.$bytes = bArr;
                    this.size = bArr.length;
                }

                @Override // com.recapai.app.data.FontCheck.Reader
                public long getSize() {
                    return this.size;
                }

                @Override // com.recapai.app.data.FontCheck.Reader
                public byte[] read(long j, int i) {
                    if (j < 0 || i < 0 || ((long) i) + j > getSize()) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    int i2 = (int) j;
                    return AbstractC1060e9.A0(this.$bytes, i2, i + i2);
                }
            });
        } catch (Throwable unused) {
            return Result.NOT_A_FONT;
        }
    }

    private final Result check(Reader reader) {
        long jU32;
        Boolean boolCoversFormat4;
        byte[] bArr = reader.read(0L, 12);
        Charset charset = AbstractC0523Sd.b;
        if (!new String(bArr, 0, 4, charset).equals("ttcf")) {
            jU32 = 0;
        } else {
            if (u32(bArr, 8) < 1) {
                return Result.NOT_A_FONT;
            }
            jU32 = u32(reader.read(12L, 4), 0);
        }
        byte[] bArr2 = reader.read(jU32, 12);
        long jU33 = u32(bArr2, 0);
        String str = new String(bArr2, 0, 4, charset);
        if (jU33 != 65536 && !str.equals("OTTO") && !str.equals("true")) {
            return Result.NOT_A_FONT;
        }
        int iU16 = u16(bArr2, 4);
        if (iU16 == 0) {
            return Result.NOT_A_FONT;
        }
        byte[] bArr3 = reader.read(jU32 + ((long) 12), iU16 * 16);
        long jU34 = -1;
        long jU35 = 0;
        for (int i = 0; i < iU16; i++) {
            int i2 = i * 16;
            if (new String(bArr3, i2, 4, AbstractC0523Sd.b).equals("cmap")) {
                jU34 = u32(bArr3, i2 + 8);
                jU35 = u32(bArr3, i2 + 12);
            }
        }
        if (jU34 >= 0 && jU35 >= 4) {
            long jMin = Math.min(jU35, reader.getSize() - jU34);
            if (jMin >= 4 && jMin <= 2147483647L) {
                byte[] bArr4 = reader.read(jU34, (int) jMin);
                int iU17 = u16(bArr4, 2);
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < iU17; i5++) {
                    int i6 = i5 * 8;
                    int i7 = i6 + 4;
                    if (i6 + 12 > bArr4.length) {
                        break;
                    }
                    int iU18 = u16(bArr4, i7);
                    int iU19 = u16(bArr4, i6 + 6);
                    if (iU18 == 0 || (iU18 == 3 && (iU19 == 1 || iU19 == 10))) {
                        i4++;
                        int iU32 = (int) u32(bArr4, i6 + 8);
                        if (iU32 >= 0 && iU32 + 2 <= bArr4.length) {
                            int iU110 = u16(bArr4, iU32);
                            if (iU110 != 4) {
                                boolCoversFormat4 = iU110 != 12 ? null : coversFormat12(bArr4, iU32);
                            } else {
                                boolCoversFormat4 = coversFormat4(bArr4, iU32);
                            }
                            if (boolCoversFormat4 != null) {
                                i3++;
                                if (boolCoversFormat4.booleanValue()) {
                                    return Result.OK;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                if (i4 == 0) {
                    return Result.NO_UNICODE_CMAP;
                }
                if (i3 == 0) {
                    return Result.OK;
                }
                return Result.NO_MYANMAR;
            }
            return Result.NOT_A_FONT;
        }
        return Result.NO_UNICODE_CMAP;
    }
}
