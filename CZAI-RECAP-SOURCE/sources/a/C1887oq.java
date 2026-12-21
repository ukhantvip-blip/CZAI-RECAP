package a;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.util.Log;
import androidx.media3.extractor.ts.TsExtractor;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: renamed from: a.oq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1887oq {
    public static final byte[] A;
    public static final String[] B;
    public static final int[] C;
    public static final byte[] D;
    public static final C1653lq E;
    public static final C1653lq[][] F;
    public static final C1653lq[] G;
    public static final HashMap[] H;
    public static final HashMap[] I;
    public static final HashSet J;
    public static final HashMap K;
    public static final Charset L;
    public static final byte[] M;
    public static final byte[] N;
    public static final boolean l = Log.isLoggable("ExifInterface", 3);
    public static final int[] m;
    public static final int[] n;
    public static final byte[] o;
    public static final byte[] p;
    public static final byte[] q;
    public static final byte[] r;
    public static final byte[] s;
    public static final byte[] t;
    public static final byte[] u;
    public static final byte[] v;
    public static final byte[] w;
    public static final byte[] x;
    public static final byte[] y;
    public static final byte[] z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileDescriptor f2307a;
    public final AssetManager.AssetInputStream b;
    public int c;
    public final HashMap[] d;
    public final HashSet e;
    public ByteOrder f;
    public boolean g;
    public int h;
    public int i;
    public int j;
    public int k;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        m = new int[]{8, 8, 8};
        n = new int[]{8};
        o = new byte[]{-1, -40, -1};
        p = new byte[]{102, 116, 121, 112};
        q = new byte[]{109, 105, 102, 49};
        r = new byte[]{104, 101, 105, 99};
        s = new byte[]{79, 76, 89, 77, 80, 0};
        t = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        u = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        v = new byte[]{101, 88, 73, 102};
        w = new byte[]{73, 72, 68, 82};
        x = new byte[]{73, 69, 78, 68};
        y = new byte[]{82, 73, 70, 70};
        z = new byte[]{87, 69, 66, 80};
        A = new byte[]{69, 88, 73, 70};
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        B = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        C = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        D = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        C1653lq[] c1653lqArr = {new C1653lq("NewSubfileType", 254, 4), new C1653lq("SubfileType", 255, 4), new C1653lq("ImageWidth", 256, 3, 4), new C1653lq("ImageLength", TsExtractor.TS_STREAM_TYPE_AIT, 3, 4), new C1653lq("BitsPerSample", 258, 3), new C1653lq("Compression", 259, 3), new C1653lq("PhotometricInterpretation", 262, 3), new C1653lq("ImageDescription", 270, 2), new C1653lq("Make", 271, 2), new C1653lq("Model", 272, 2), new C1653lq("StripOffsets", 273, 3, 4), new C1653lq("Orientation", 274, 3), new C1653lq("SamplesPerPixel", 277, 3), new C1653lq("RowsPerStrip", 278, 3, 4), new C1653lq("StripByteCounts", 279, 3, 4), new C1653lq("XResolution", 282, 5), new C1653lq("YResolution", 283, 5), new C1653lq("PlanarConfiguration", 284, 3), new C1653lq("ResolutionUnit", 296, 3), new C1653lq("TransferFunction", 301, 3), new C1653lq("Software", 305, 2), new C1653lq("DateTime", 306, 2), new C1653lq("Artist", 315, 2), new C1653lq("WhitePoint", 318, 5), new C1653lq("PrimaryChromaticities", 319, 5), new C1653lq("SubIFDPointer", 330, 4), new C1653lq("JPEGInterchangeFormat", 513, 4), new C1653lq("JPEGInterchangeFormatLength", 514, 4), new C1653lq("YCbCrCoefficients", 529, 5), new C1653lq("YCbCrSubSampling", 530, 3), new C1653lq("YCbCrPositioning", 531, 3), new C1653lq("ReferenceBlackWhite", 532, 5), new C1653lq("Copyright", 33432, 2), new C1653lq("ExifIFDPointer", 34665, 4), new C1653lq("GPSInfoIFDPointer", 34853, 4), new C1653lq("SensorTopBorder", 4, 4), new C1653lq("SensorLeftBorder", 5, 4), new C1653lq("SensorBottomBorder", 6, 4), new C1653lq("SensorRightBorder", 7, 4), new C1653lq("ISO", 23, 3), new C1653lq("JpgFromRaw", 46, 7), new C1653lq("Xmp", 700, 1)};
        C1653lq[] c1653lqArr2 = {new C1653lq("ExposureTime", 33434, 5), new C1653lq("FNumber", 33437, 5), new C1653lq("ExposureProgram", 34850, 3), new C1653lq("SpectralSensitivity", 34852, 2), new C1653lq("PhotographicSensitivity", 34855, 3), new C1653lq("OECF", 34856, 7), new C1653lq("SensitivityType", 34864, 3), new C1653lq("StandardOutputSensitivity", 34865, 4), new C1653lq("RecommendedExposureIndex", 34866, 4), new C1653lq("ISOSpeed", 34867, 4), new C1653lq("ISOSpeedLatitudeyyy", 34868, 4), new C1653lq("ISOSpeedLatitudezzz", 34869, 4), new C1653lq("ExifVersion", 36864, 2), new C1653lq("DateTimeOriginal", 36867, 2), new C1653lq("DateTimeDigitized", 36868, 2), new C1653lq("OffsetTime", 36880, 2), new C1653lq("OffsetTimeOriginal", 36881, 2), new C1653lq("OffsetTimeDigitized", 36882, 2), new C1653lq("ComponentsConfiguration", 37121, 7), new C1653lq("CompressedBitsPerPixel", 37122, 5), new C1653lq("ShutterSpeedValue", 37377, 10), new C1653lq("ApertureValue", 37378, 5), new C1653lq("BrightnessValue", 37379, 10), new C1653lq("ExposureBiasValue", 37380, 10), new C1653lq("MaxApertureValue", 37381, 5), new C1653lq("SubjectDistance", 37382, 5), new C1653lq("MeteringMode", 37383, 3), new C1653lq("LightSource", 37384, 3), new C1653lq("Flash", 37385, 3), new C1653lq("FocalLength", 37386, 5), new C1653lq("SubjectArea", 37396, 3), new C1653lq("MakerNote", 37500, 7), new C1653lq("UserComment", 37510, 7), new C1653lq("SubSecTime", 37520, 2), new C1653lq("SubSecTimeOriginal", 37521, 2), new C1653lq("SubSecTimeDigitized", 37522, 2), new C1653lq("FlashpixVersion", 40960, 7), new C1653lq("ColorSpace", 40961, 3), new C1653lq("PixelXDimension", 40962, 3, 4), new C1653lq("PixelYDimension", 40963, 3, 4), new C1653lq("RelatedSoundFile", 40964, 2), new C1653lq("InteroperabilityIFDPointer", 40965, 4), new C1653lq("FlashEnergy", 41483, 5), new C1653lq("SpatialFrequencyResponse", 41484, 7), new C1653lq("FocalPlaneXResolution", 41486, 5), new C1653lq("FocalPlaneYResolution", 41487, 5), new C1653lq("FocalPlaneResolutionUnit", 41488, 3), new C1653lq("SubjectLocation", 41492, 3), new C1653lq("ExposureIndex", 41493, 5), new C1653lq("SensingMethod", 41495, 3), new C1653lq("FileSource", 41728, 7), new C1653lq("SceneType", 41729, 7), new C1653lq("CFAPattern", 41730, 7), new C1653lq("CustomRendered", 41985, 3), new C1653lq("ExposureMode", 41986, 3), new C1653lq("WhiteBalance", 41987, 3), new C1653lq("DigitalZoomRatio", 41988, 5), new C1653lq("FocalLengthIn35mmFilm", 41989, 3), new C1653lq("SceneCaptureType", 41990, 3), new C1653lq("GainControl", 41991, 3), new C1653lq("Contrast", 41992, 3), new C1653lq("Saturation", 41993, 3), new C1653lq("Sharpness", 41994, 3), new C1653lq("DeviceSettingDescription", 41995, 7), new C1653lq("SubjectDistanceRange", 41996, 3), new C1653lq("ImageUniqueID", 42016, 2), new C1653lq("CameraOwnerName", 42032, 2), new C1653lq("BodySerialNumber", 42033, 2), new C1653lq("LensSpecification", 42034, 5), new C1653lq("LensMake", 42035, 2), new C1653lq("LensModel", 42036, 2), new C1653lq("Gamma", 42240, 5), new C1653lq("DNGVersion", 50706, 1), new C1653lq("DefaultCropSize", 50720, 3, 4)};
        C1653lq[] c1653lqArr3 = {new C1653lq("GPSVersionID", 0, 1), new C1653lq("GPSLatitudeRef", 1, 2), new C1653lq("GPSLatitude", 2, 5, 10), new C1653lq("GPSLongitudeRef", 3, 2), new C1653lq("GPSLongitude", 4, 5, 10), new C1653lq("GPSAltitudeRef", 5, 1), new C1653lq("GPSAltitude", 6, 5), new C1653lq("GPSTimeStamp", 7, 5), new C1653lq("GPSSatellites", 8, 2), new C1653lq("GPSStatus", 9, 2), new C1653lq("GPSMeasureMode", 10, 2), new C1653lq("GPSDOP", 11, 5), new C1653lq("GPSSpeedRef", 12, 2), new C1653lq("GPSSpeed", 13, 5), new C1653lq("GPSTrackRef", 14, 2), new C1653lq("GPSTrack", 15, 5), new C1653lq("GPSImgDirectionRef", 16, 2), new C1653lq("GPSImgDirection", 17, 5), new C1653lq("GPSMapDatum", 18, 2), new C1653lq("GPSDestLatitudeRef", 19, 2), new C1653lq("GPSDestLatitude", 20, 5), new C1653lq("GPSDestLongitudeRef", 21, 2), new C1653lq("GPSDestLongitude", 22, 5), new C1653lq("GPSDestBearingRef", 23, 2), new C1653lq("GPSDestBearing", 24, 5), new C1653lq("GPSDestDistanceRef", 25, 2), new C1653lq("GPSDestDistance", 26, 5), new C1653lq("GPSProcessingMethod", 27, 7), new C1653lq("GPSAreaInformation", 28, 7), new C1653lq("GPSDateStamp", 29, 2), new C1653lq("GPSDifferential", 30, 3), new C1653lq("GPSHPositioningError", 31, 5)};
        C1653lq[] c1653lqArr4 = {new C1653lq("InteroperabilityIndex", 1, 2)};
        C1653lq[] c1653lqArr5 = {new C1653lq("NewSubfileType", 254, 4), new C1653lq("SubfileType", 255, 4), new C1653lq("ThumbnailImageWidth", 256, 3, 4), new C1653lq("ThumbnailImageLength", TsExtractor.TS_STREAM_TYPE_AIT, 3, 4), new C1653lq("BitsPerSample", 258, 3), new C1653lq("Compression", 259, 3), new C1653lq("PhotometricInterpretation", 262, 3), new C1653lq("ImageDescription", 270, 2), new C1653lq("Make", 271, 2), new C1653lq("Model", 272, 2), new C1653lq("StripOffsets", 273, 3, 4), new C1653lq("ThumbnailOrientation", 274, 3), new C1653lq("SamplesPerPixel", 277, 3), new C1653lq("RowsPerStrip", 278, 3, 4), new C1653lq("StripByteCounts", 279, 3, 4), new C1653lq("XResolution", 282, 5), new C1653lq("YResolution", 283, 5), new C1653lq("PlanarConfiguration", 284, 3), new C1653lq("ResolutionUnit", 296, 3), new C1653lq("TransferFunction", 301, 3), new C1653lq("Software", 305, 2), new C1653lq("DateTime", 306, 2), new C1653lq("Artist", 315, 2), new C1653lq("WhitePoint", 318, 5), new C1653lq("PrimaryChromaticities", 319, 5), new C1653lq("SubIFDPointer", 330, 4), new C1653lq("JPEGInterchangeFormat", 513, 4), new C1653lq("JPEGInterchangeFormatLength", 514, 4), new C1653lq("YCbCrCoefficients", 529, 5), new C1653lq("YCbCrSubSampling", 530, 3), new C1653lq("YCbCrPositioning", 531, 3), new C1653lq("ReferenceBlackWhite", 532, 5), new C1653lq("Copyright", 33432, 2), new C1653lq("ExifIFDPointer", 34665, 4), new C1653lq("GPSInfoIFDPointer", 34853, 4), new C1653lq("DNGVersion", 50706, 1), new C1653lq("DefaultCropSize", 50720, 3, 4)};
        E = new C1653lq("StripOffsets", 273, 3);
        F = new C1653lq[][]{c1653lqArr, c1653lqArr2, c1653lqArr3, c1653lqArr4, c1653lqArr5, c1653lqArr, new C1653lq[]{new C1653lq("ThumbnailImage", 256, 7), new C1653lq("CameraSettingsIFDPointer", 8224, 4), new C1653lq("ImageProcessingIFDPointer", 8256, 4)}, new C1653lq[]{new C1653lq("PreviewImageStart", TsExtractor.TS_STREAM_TYPE_AIT, 4), new C1653lq("PreviewImageLength", 258, 4)}, new C1653lq[]{new C1653lq("AspectFrame", 4371, 3)}, new C1653lq[]{new C1653lq("ColorSpace", 55, 3)}};
        G = new C1653lq[]{new C1653lq("SubIFDPointer", 330, 4), new C1653lq("ExifIFDPointer", 34665, 4), new C1653lq("GPSInfoIFDPointer", 34853, 4), new C1653lq("InteroperabilityIFDPointer", 40965, 4), new C1653lq("CameraSettingsIFDPointer", 8224, 1), new C1653lq("ImageProcessingIFDPointer", 8256, 1)};
        H = new HashMap[10];
        I = new HashMap[10];
        J = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        K = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        L = charsetForName;
        M = "Exif\u0000\u0000".getBytes(charsetForName);
        N = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            C1653lq[][] c1653lqArr6 = F;
            if (i >= c1653lqArr6.length) {
                HashMap map = K;
                C1653lq[] c1653lqArr7 = G;
                map.put(Integer.valueOf(c1653lqArr7[0].f2144a), 5);
                map.put(Integer.valueOf(c1653lqArr7[1].f2144a), 1);
                map.put(Integer.valueOf(c1653lqArr7[2].f2144a), 2);
                map.put(Integer.valueOf(c1653lqArr7[3].f2144a), 3);
                map.put(Integer.valueOf(c1653lqArr7[4].f2144a), 7);
                map.put(Integer.valueOf(c1653lqArr7[5].f2144a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            H[i] = new HashMap();
            I[i] = new HashMap();
            for (C1653lq c1653lq : c1653lqArr6[i]) {
                H[i].put(Integer.valueOf(c1653lq.f2144a), c1653lq);
                I[i].put(c1653lq.b, c1653lq);
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00aa A[Catch: all -> 0x0030, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0030, blocks: (B:3:0x0021, B:5:0x0024, B:12:0x0039, B:18:0x0056, B:20:0x0061, B:28:0x0077, B:23:0x0068, B:26:0x0070, B:27:0x0074, B:29:0x0081, B:31:0x008a, B:33:0x0090, B:35:0x0096, B:37:0x009c, B:42:0x00aa), top: B:52:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    public C1887oq(ByteArrayInputStream byteArrayInputStream) {
        C1653lq[][] c1653lqArr = F;
        this.d = new HashMap[c1653lqArr.length];
        this.e = new HashSet(c1653lqArr.length);
        this.f = ByteOrder.BIG_ENDIAN;
        this.b = null;
        this.f2307a = null;
        boolean z2 = l;
        for (int i = 0; i < c1653lqArr.length; i++) {
            try {
                try {
                    this.d[i] = new HashMap();
                } catch (Throwable th) {
                    a();
                    if (z2) {
                        p();
                    }
                    throw th;
                }
            } catch (IOException e) {
                e = e;
                if (z2) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                a();
                if (!z2) {
                    return;
                }
            } catch (UnsupportedOperationException e2) {
                e = e2;
                if (z2) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                a();
                if (!z2) {
                    return;
                }
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(byteArrayInputStream, 5000);
        int iF = f(bufferedInputStream);
        this.c = iF;
        if (iF == 4 || iF == 9 || iF == 13 || iF == 14) {
            C1497jq c1497jq = new C1497jq(bufferedInputStream);
            int i2 = this.c;
            if (i2 == 4) {
                e(c1497jq, 0, 0);
            } else if (i2 == 13) {
                h(c1497jq);
            } else if (i2 == 9) {
                i(c1497jq);
            } else if (i2 == 14) {
                l(c1497jq);
            }
        } else {
            C1809nq c1809nq = new C1809nq(bufferedInputStream);
            int i3 = this.c;
            if (i3 == 12) {
                d(c1809nq);
            } else if (i3 == 7) {
                g(c1809nq);
            } else if (i3 == 10) {
                k(c1809nq);
            } else {
                j(c1809nq);
            }
            c1809nq.b(this.h);
            u(c1809nq);
        }
        a();
        if (!z2) {
            return;
        }
        p();
    }

    public static ByteOrder q(C1497jq c1497jq) throws IOException {
        short s2 = c1497jq.readShort();
        if (s2 == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s2 == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s2));
    }

    public final void a() {
        String strB = b("DateTimeOriginal");
        HashMap[] mapArr = this.d;
        if (strB != null && b("DateTime") == null) {
            HashMap map = mapArr[0];
            byte[] bytes = strB.concat("\u0000").getBytes(L);
            map.put("DateTime", new C1575kq(2, bytes.length, bytes));
        }
        if (b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", C1575kq.a(0L, this.f));
        }
        if (b("ImageLength") == null) {
            mapArr[0].put("ImageLength", C1575kq.a(0L, this.f));
        }
        if (b("Orientation") == null) {
            mapArr[0].put("Orientation", C1575kq.a(0L, this.f));
        }
        if (b("LightSource") == null) {
            mapArr[1].put("LightSource", C1575kq.a(0L, this.f));
        }
    }

    public final String b(String str) {
        C1575kq c1575kqC = c(str);
        if (c1575kqC != null) {
            if (!J.contains(str)) {
                return c1575kqC.f(this.f);
            }
            if (str.equals("GPSTimeStamp")) {
                int i = c1575kqC.f2090a;
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i);
                    return null;
                }
                C1731mq[] c1731mqArr = (C1731mq[]) c1575kqC.g(this.f);
                if (c1731mqArr == null || c1731mqArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(c1731mqArr));
                    return null;
                }
                C1731mq c1731mq = c1731mqArr[0];
                Integer numValueOf = Integer.valueOf((int) (c1731mq.f2200a / c1731mq.b));
                C1731mq c1731mq2 = c1731mqArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (c1731mq2.f2200a / c1731mq2.b));
                C1731mq c1731mq3 = c1731mqArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (c1731mq3.f2200a / c1731mq3.b)));
            }
            try {
                return Double.toString(c1575kqC.d(this.f));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final C1575kq c(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < F.length; i++) {
            C1575kq c1575kq = (C1575kq) this.d[i].get(str);
            if (c1575kq != null) {
                return c1575kq;
            }
        }
        return null;
    }

    public final void d(C1809nq c1809nq) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                AbstractC2043qq.a(mediaMetadataRetriever, new C1420iq(c1809nq));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.d;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", C1575kq.c(Integer.parseInt(strExtractMetadata), this.f));
                }
                if (strExtractMetadata2 != null) {
                    mapArr[0].put("ImageLength", C1575kq.c(Integer.parseInt(strExtractMetadata2), this.f));
                }
                if (strExtractMetadata3 != null) {
                    int i2 = Integer.parseInt(strExtractMetadata3);
                    if (i2 == 90) {
                        i = 6;
                    } else if (i2 != 180) {
                        i = i2 != 270 ? 1 : 8;
                    } else {
                        i = 3;
                    }
                    mapArr[0].put("Orientation", C1575kq.c(i, this.f));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i3 = Integer.parseInt(strExtractMetadata4);
                    int i4 = Integer.parseInt(strExtractMetadata5);
                    if (i4 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    c1809nq.b(i3);
                    byte[] bArr = new byte[6];
                    if (c1809nq.read(bArr) != 6) {
                        throw new IOException("Can't read identifier");
                    }
                    int i5 = i3 + 6;
                    int i6 = i4 - 6;
                    if (!Arrays.equals(bArr, M)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i6];
                    if (c1809nq.read(bArr2) != i6) {
                        throw new IOException("Can't read exif");
                    }
                    this.h = i5;
                    r(0, bArr2);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0148 A[EDGE_INSN: B:104:0x0148->B:80:0x0148 BREAK  A[LOOP:2: B:69:0x00fb->B:74:0x0105], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x006b A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:74:0x0105 A[LOOP:2: B:69:0x00fb->B:74:0x0105, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x0117 A[EDGE_INSN: B:77:0x0117->B:80:0x0148 BREAK  A[LOOP:2: B:69:0x00fb->B:74:0x0105]] */
    /* JADX WARN: Code duplicated, block: B:82:0x014c A[LOOP:0: B:10:0x0024->B:82:0x014c, LOOP_END] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1091)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void e(a.C1497jq r23, int r24, int r25) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.C1887oq.e(a.jq, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0126 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:104:0x0129  */
    /* JADX WARN: Code duplicated, block: B:107:0x012f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0137 A[LOOP:2: B:105:0x012a->B:110:0x0137, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x013d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:115:0x0140  */
    /* JADX WARN: Code duplicated, block: B:118:0x0146  */
    /* JADX WARN: Code duplicated, block: B:121:0x014e A[LOOP:3: B:116:0x0141->B:121:0x014e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:125:0x0157  */
    /* JADX WARN: Code duplicated, block: B:128:0x0161 A[LOOP:4: B:123:0x0152->B:128:0x0161, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:131:0x0167 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:146:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x014c A[EDGE_INSN: B:158:0x014c->B:120:0x014c BREAK  A[LOOP:3: B:116:0x0141->B:121:0x014e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x014c A[EDGE_INSN: B:160:0x014c->B:120:0x014c BREAK  A[LOOP:3: B:116:0x0141->B:121:0x014e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x0107  */
    /* JADX WARN: Code duplicated, block: B:87:0x0109  */
    public final int f(BufferedInputStream bufferedInputStream) throws Throwable {
        C1497jq c1497jq;
        C1497jq c1497jq2;
        C1497jq c1497jq3;
        C1497jq c1497jq4;
        boolean z2;
        C1497jq c1497jq5;
        C1497jq c1497jq6;
        boolean z3;
        int i;
        byte[] bArr;
        boolean z4;
        int i2;
        byte[] bArr2;
        int i3;
        byte[] bArr3;
        boolean z5;
        C1497jq c1497jq7;
        short s2;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr4 = new byte[5000];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i4 = 0;
        while (true) {
            byte[] bArr5 = o;
            if (i4 >= bArr5.length) {
                return 4;
            }
            if (bArr4[i4] != bArr5[i4]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                int i5 = 0;
                while (true) {
                    if (i5 >= bytes.length) {
                        return 9;
                    }
                    if (bArr4[i5] != bytes[i5]) {
                        try {
                            c1497jq2 = new C1497jq(bArr4);
                            try {
                                long j2 = c1497jq2.readInt();
                                byte[] bArr6 = new byte[4];
                                c1497jq2.read(bArr6);
                                if (Arrays.equals(bArr6, p)) {
                                    if (j2 == 1) {
                                        j2 = c1497jq2.readLong();
                                        j = 16;
                                        if (j2 < 16) {
                                        }
                                    } else {
                                        j = 8;
                                    }
                                    long j3 = 5000;
                                    if (j2 > j3) {
                                        j2 = j3;
                                    }
                                    long j4 = j2 - j;
                                    if (j4 >= 8) {
                                        byte[] bArr7 = new byte[4];
                                        long j5 = 0;
                                        boolean z6 = false;
                                        boolean z7 = false;
                                        while (true) {
                                            if (j5 >= j4 / 4 || c1497jq2.read(bArr7) != 4) {
                                                break;
                                                break;
                                            }
                                            if (j5 != 1) {
                                                if (Arrays.equals(bArr7, q)) {
                                                    z6 = true;
                                                } else if (Arrays.equals(bArr7, r)) {
                                                    z7 = true;
                                                }
                                                if (z6 && z7) {
                                                    c1497jq2.close();
                                                    return 12;
                                                }
                                            }
                                            j5++;
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                                if (c1497jq2 != null) {
                                    break;
                                }
                                c1497jq4 = new C1497jq(bArr4);
                                ByteOrder byteOrderQ = q(c1497jq4);
                                this.f = byteOrderQ;
                                c1497jq4.b = byteOrderQ;
                                s2 = c1497jq4.readShort();
                                if (s2 != 20306) {
                                    z2 = true;
                                } else {
                                    z2 = true;
                                }
                                c1497jq4.close();
                                if (z2) {
                                    return 7;
                                }
                                try {
                                    c1497jq7 = new C1497jq(bArr4);
                                    try {
                                        ByteOrder byteOrderQ2 = q(c1497jq7);
                                        this.f = byteOrderQ2;
                                        c1497jq7.b = byteOrderQ2;
                                        if (c1497jq7.readShort() == 85) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        c1497jq7.close();
                                    } catch (Exception unused2) {
                                        c1497jq6 = c1497jq7;
                                        if (c1497jq6 != null) {
                                            c1497jq6.close();
                                        }
                                        z3 = false;
                                    } catch (Throwable th) {
                                        th = th;
                                        c1497jq5 = c1497jq7;
                                        if (c1497jq5 != null) {
                                            c1497jq5.close();
                                        }
                                        throw th;
                                    }
                                } catch (Exception unused3) {
                                    c1497jq6 = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    c1497jq5 = null;
                                }
                                if (z3) {
                                    return 10;
                                }
                                i = 0;
                                while (true) {
                                    bArr = u;
                                    if (i < bArr.length) {
                                        z4 = true;
                                        break;
                                    }
                                    if (bArr4[i] != bArr[i]) {
                                        z4 = false;
                                        break;
                                    }
                                    i++;
                                }
                                if (z4) {
                                    return 13;
                                }
                                i2 = 0;
                                while (true) {
                                    bArr2 = y;
                                    if (i2 < bArr2.length) {
                                        i3 = 0;
                                        while (true) {
                                            bArr3 = z;
                                            if (i3 < bArr3.length) {
                                                z5 = true;
                                                break;
                                            }
                                            if (bArr4[bArr2.length + i3 + 4] != bArr3[i3]) {
                                                break;
                                            }
                                            i3++;
                                        }
                                        if (z5) {
                                            return 14;
                                        }
                                        return 0;
                                    }
                                    if (bArr4[i2] != bArr2[i2]) {
                                        break;
                                    }
                                    i2++;
                                }
                                z5 = false;
                                if (z5) {
                                    return 14;
                                }
                                return 0;
                            } catch (Throwable th3) {
                                th = th3;
                                c1497jq = c1497jq2;
                                if (c1497jq != null) {
                                    c1497jq.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused4) {
                            c1497jq2 = null;
                        } catch (Throwable th4) {
                            th = th4;
                            c1497jq = null;
                        }
                        c1497jq2.close();
                        try {
                            c1497jq4 = new C1497jq(bArr4);
                            try {
                                ByteOrder byteOrderQ3 = q(c1497jq4);
                                this.f = byteOrderQ3;
                                c1497jq4.b = byteOrderQ3;
                                s2 = c1497jq4.readShort();
                                if (s2 != 20306 || s2 == 21330) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                c1497jq4.close();
                            } catch (Exception unused5) {
                                if (c1497jq4 != null) {
                                    c1497jq4.close();
                                }
                                z2 = false;
                            } catch (Throwable th5) {
                                th = th5;
                                c1497jq3 = c1497jq4;
                                if (c1497jq3 != null) {
                                    c1497jq3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused6) {
                            c1497jq4 = null;
                        } catch (Throwable th6) {
                            th = th6;
                            c1497jq3 = null;
                        }
                        if (z2) {
                            return 7;
                        }
                        c1497jq7 = new C1497jq(bArr4);
                        ByteOrder byteOrderQ4 = q(c1497jq7);
                        this.f = byteOrderQ4;
                        c1497jq7.b = byteOrderQ4;
                        if (c1497jq7.readShort() == 85) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        c1497jq7.close();
                        if (z3) {
                            return 10;
                        }
                        i = 0;
                        while (true) {
                            bArr = u;
                            if (i < bArr.length) {
                                z4 = true;
                                break;
                            }
                            if (bArr4[i] != bArr[i]) {
                                z4 = false;
                                break;
                            }
                            i++;
                        }
                        if (z4) {
                            return 13;
                        }
                        i2 = 0;
                        while (true) {
                            bArr2 = y;
                            if (i2 < bArr2.length) {
                                i3 = 0;
                                while (true) {
                                    bArr3 = z;
                                    if (i3 < bArr3.length) {
                                        z5 = true;
                                        break;
                                    }
                                    if (bArr4[bArr2.length + i3 + 4] != bArr3[i3]) {
                                        break;
                                        break;
                                    }
                                    i3++;
                                }
                                if (z5) {
                                    return 14;
                                }
                                return 0;
                            }
                            if (bArr4[i2] != bArr2[i2]) {
                                break;
                                break;
                            }
                            i2++;
                        }
                        z5 = false;
                        if (z5) {
                            return 14;
                        }
                        return 0;
                    }
                    i5++;
                }
            } else {
                i4++;
            }
        }
    }

    public final void g(C1809nq c1809nq) throws IOException {
        int i;
        int i2;
        j(c1809nq);
        HashMap[] mapArr = this.d;
        C1575kq c1575kq = (C1575kq) mapArr[1].get("MakerNote");
        if (c1575kq != null) {
            C1809nq c1809nq2 = new C1809nq(c1575kq.d);
            c1809nq2.b = this.f;
            byte[] bArr = s;
            byte[] bArr2 = new byte[bArr.length];
            c1809nq2.readFully(bArr2);
            c1809nq2.b(0L);
            byte[] bArr3 = t;
            byte[] bArr4 = new byte[bArr3.length];
            c1809nq2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                c1809nq2.b(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                c1809nq2.b(12L);
            }
            s(c1809nq2, 6);
            C1575kq c1575kq2 = (C1575kq) mapArr[7].get("PreviewImageStart");
            C1575kq c1575kq3 = (C1575kq) mapArr[7].get("PreviewImageLength");
            if (c1575kq2 != null && c1575kq3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", c1575kq2);
                mapArr[5].put("JPEGInterchangeFormatLength", c1575kq3);
            }
            C1575kq c1575kq4 = (C1575kq) mapArr[8].get("AspectFrame");
            if (c1575kq4 != null) {
                int[] iArr = (int[]) c1575kq4.g(this.f);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                C1575kq c1575kqC = C1575kq.c(i5, this.f);
                C1575kq c1575kqC2 = C1575kq.c(i6, this.f);
                mapArr[0].put("ImageWidth", c1575kqC);
                mapArr[0].put("ImageLength", c1575kqC2);
            }
        }
    }

    public final void h(C1497jq c1497jq) throws IOException {
        if (l) {
            Objects.toString(c1497jq);
        }
        c1497jq.b = ByteOrder.BIG_ENDIAN;
        byte[] bArr = u;
        c1497jq.a(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i = c1497jq.readInt();
                byte[] bArr2 = new byte[4];
                if (c1497jq.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i2 = length + 8;
                if (i2 == 16 && !Arrays.equals(bArr2, w)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, x)) {
                    return;
                }
                if (Arrays.equals(bArr2, v)) {
                    byte[] bArr3 = new byte[i];
                    if (c1497jq.read(bArr3) != i) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + AbstractC0925cT.g(bArr2));
                    }
                    int i3 = c1497jq.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i3) {
                        this.h = i2;
                        r(0, bArr3);
                        x();
                        u(new C1497jq(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i3 + ", calculated CRC value: " + crc32.getValue());
                }
                int i4 = i + 4;
                c1497jq.a(i4);
                length = i2 + i4;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void i(C1497jq c1497jq) throws IOException {
        if (l) {
            Objects.toString(c1497jq);
        }
        c1497jq.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        c1497jq.read(bArr);
        c1497jq.read(bArr2);
        c1497jq.read(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        c1497jq.a(i - c1497jq.c);
        c1497jq.read(bArr4);
        e(new C1497jq(bArr4), i, 5);
        c1497jq.a(i3 - c1497jq.c);
        c1497jq.b = ByteOrder.BIG_ENDIAN;
        int i4 = c1497jq.readInt();
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = c1497jq.readUnsignedShort();
            int unsignedShort2 = c1497jq.readUnsignedShort();
            if (unsignedShort == E.f2144a) {
                short s2 = c1497jq.readShort();
                short s3 = c1497jq.readShort();
                C1575kq c1575kqC = C1575kq.c(s2, this.f);
                C1575kq c1575kqC2 = C1575kq.c(s3, this.f);
                HashMap[] mapArr = this.d;
                mapArr[0].put("ImageLength", c1575kqC);
                mapArr[0].put("ImageWidth", c1575kqC2);
                return;
            }
            c1497jq.a(unsignedShort2);
        }
    }

    public final void j(C1809nq c1809nq) throws IOException {
        o(c1809nq);
        s(c1809nq, 0);
        w(c1809nq, 0);
        w(c1809nq, 5);
        w(c1809nq, 4);
        x();
        if (this.c == 8) {
            HashMap[] mapArr = this.d;
            C1575kq c1575kq = (C1575kq) mapArr[1].get("MakerNote");
            if (c1575kq != null) {
                C1809nq c1809nq2 = new C1809nq(c1575kq.d);
                c1809nq2.b = this.f;
                c1809nq2.a(6);
                s(c1809nq2, 9);
                C1575kq c1575kq2 = (C1575kq) mapArr[9].get("ColorSpace");
                if (c1575kq2 != null) {
                    mapArr[1].put("ColorSpace", c1575kq2);
                }
            }
        }
    }

    public final void k(C1809nq c1809nq) throws IOException {
        if (l) {
            Objects.toString(c1809nq);
        }
        j(c1809nq);
        HashMap[] mapArr = this.d;
        C1575kq c1575kq = (C1575kq) mapArr[0].get("JpgFromRaw");
        if (c1575kq != null) {
            e(new C1497jq(c1575kq.d), (int) c1575kq.c, 5);
        }
        C1575kq c1575kq2 = (C1575kq) mapArr[0].get("ISO");
        C1575kq c1575kq3 = (C1575kq) mapArr[1].get("PhotographicSensitivity");
        if (c1575kq2 == null || c1575kq3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", c1575kq2);
    }

    public final void l(C1497jq c1497jq) throws IOException {
        if (l) {
            Objects.toString(c1497jq);
        }
        c1497jq.b = ByteOrder.LITTLE_ENDIAN;
        c1497jq.a(y.length);
        int i = c1497jq.readInt() + 8;
        byte[] bArr = z;
        c1497jq.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (c1497jq.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i2 = c1497jq.readInt();
                int i3 = length + 8;
                if (Arrays.equals(A, bArr2)) {
                    byte[] bArr3 = new byte[i2];
                    if (c1497jq.read(bArr3) == i2) {
                        this.h = i3;
                        r(0, bArr3);
                        u(new C1497jq(bArr3));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + AbstractC0925cT.g(bArr2));
                    }
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                c1497jq.a(i2);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final void m(C1497jq c1497jq, HashMap map) throws IOException {
        C1575kq c1575kq = (C1575kq) map.get("JPEGInterchangeFormat");
        C1575kq c1575kq2 = (C1575kq) map.get("JPEGInterchangeFormatLength");
        if (c1575kq == null || c1575kq2 == null) {
            return;
        }
        int iE = c1575kq.e(this.f);
        int iE2 = c1575kq2.e(this.f);
        if (this.c == 7) {
            iE += this.i;
        }
        if (iE <= 0 || iE2 <= 0 || this.b != null || this.f2307a != null) {
            return;
        }
        c1497jq.skip(iE);
        c1497jq.read(new byte[iE2]);
    }

    public final boolean n(HashMap map) {
        C1575kq c1575kq = (C1575kq) map.get("ImageLength");
        C1575kq c1575kq2 = (C1575kq) map.get("ImageWidth");
        if (c1575kq == null || c1575kq2 == null) {
            return false;
        }
        return c1575kq.e(this.f) <= 512 && c1575kq2.e(this.f) <= 512;
    }

    public final void o(C1497jq c1497jq) throws IOException {
        ByteOrder byteOrderQ = q(c1497jq);
        this.f = byteOrderQ;
        c1497jq.b = byteOrderQ;
        int unsignedShort = c1497jq.readUnsignedShort();
        int i = this.c;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i2 = c1497jq.readInt();
        if (i2 < 8) {
            throw new IOException(LM.h(i2, "Invalid first Ifd offset: "));
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            c1497jq.a(i3);
        }
    }

    public final void p() {
        int i = 0;
        while (true) {
            HashMap[] mapArr = this.d;
            if (i >= mapArr.length) {
                return;
            }
            mapArr[i].size();
            for (Map.Entry entry : mapArr[i].entrySet()) {
                C1575kq c1575kq = (C1575kq) entry.getValue();
                c1575kq.toString();
                c1575kq.f(this.f);
            }
            i++;
        }
    }

    public final void r(int i, byte[] bArr) throws IOException {
        C1809nq c1809nq = new C1809nq(bArr);
        o(c1809nq);
        s(c1809nq, i);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019c  */
    /* JADX WARN: Code duplicated, block: B:103:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:19:0x0071  */
    /* JADX WARN: Code duplicated, block: B:98:0x0187  */
    public final void s(C1809nq c1809nq, int i) throws IOException {
        boolean z2;
        HashMap[] mapArr;
        HashMap[] mapArr2;
        long j;
        int i2;
        boolean z3;
        HashSet hashSet;
        int unsignedShort;
        long j2;
        Integer numValueOf = Integer.valueOf(c1809nq.c);
        HashSet hashSet2 = this.e;
        hashSet2.add(numValueOf);
        short s2 = c1809nq.readShort();
        if (s2 <= 0) {
            return;
        }
        short s3 = 0;
        while (true) {
            z2 = l;
            mapArr = this.d;
            if (s3 >= s2) {
                break;
            }
            int unsignedShort2 = c1809nq.readUnsignedShort();
            int unsignedShort3 = c1809nq.readUnsignedShort();
            int i3 = c1809nq.readInt();
            short s4 = s3;
            long j3 = ((long) c1809nq.c) + 4;
            C1653lq c1653lq = (C1653lq) H[i].get(Integer.valueOf(unsignedShort2));
            if (z2) {
                String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i), Integer.valueOf(unsignedShort2), c1653lq != null ? c1653lq.b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i3));
            }
            if (c1653lq != null && unsignedShort3 > 0) {
                int[] iArr = C;
                if (unsignedShort3 < iArr.length) {
                    int i4 = c1653lq.c;
                    if (i4 == 7 || unsignedShort3 == 7 || i4 == unsignedShort3 || (i2 = c1653lq.d) == unsignedShort3 || (((i4 == 4 || i2 == 4) && unsignedShort3 == 3) || (((i4 == 9 || i2 == 9) && unsignedShort3 == 8) || ((i4 == 12 || i2 == 12) && unsignedShort3 == 11)))) {
                        if (unsignedShort3 == 7) {
                            unsignedShort3 = i4;
                        }
                        mapArr2 = mapArr;
                        j = ((long) i3) * ((long) iArr[unsignedShort3]);
                        z3 = j >= 0 && j <= 2147483647L;
                    } else {
                        if (z2) {
                            String str = B[unsignedShort3];
                        }
                        mapArr2 = mapArr;
                        j = 0;
                    }
                } else {
                    mapArr2 = mapArr;
                    j = 0;
                }
            } else {
                mapArr2 = mapArr;
                j = 0;
            }
            if (z3) {
                if (j > 4) {
                    int i5 = c1809nq.readInt();
                    if (this.c == 7) {
                        if ("MakerNote".equals(c1653lq.b)) {
                            this.i = i5;
                        } else if (i == 6 && "ThumbnailImage".equals(c1653lq.b)) {
                            this.j = i5;
                            this.k = i3;
                            C1575kq c1575kqC = C1575kq.c(6, this.f);
                            C1575kq c1575kqA = C1575kq.a(this.j, this.f);
                            C1575kq c1575kqA2 = C1575kq.a(this.k, this.f);
                            mapArr2[4].put("Compression", c1575kqC);
                            mapArr2[4].put("JPEGInterchangeFormat", c1575kqA);
                            mapArr2[4].put("JPEGInterchangeFormatLength", c1575kqA2);
                        }
                    }
                    c1809nq.b(i5);
                } else {
                    j = j;
                    i3 = i3;
                }
                Integer num = (Integer) K.get(Integer.valueOf(unsignedShort2));
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            j2 = ((long) c1809nq.readInt()) & 4294967295L;
                        } else if (unsignedShort3 == 8) {
                            unsignedShort = c1809nq.readShort();
                        } else if (unsignedShort3 == 9 || unsignedShort3 == 13) {
                            unsignedShort = c1809nq.readInt();
                        } else {
                            j2 = -1;
                        }
                        if (z2) {
                            String.format("Offset: %d, tagName: %s", Long.valueOf(j2), c1653lq.b);
                        }
                        if (j2 > 0) {
                            hashSet = hashSet2;
                            if (!hashSet.contains(Integer.valueOf((int) j2))) {
                                c1809nq.b(j2);
                                s(c1809nq, num.intValue());
                            }
                        } else {
                            hashSet = hashSet2;
                        }
                        c1809nq.b(j3);
                    } else {
                        unsignedShort = c1809nq.readUnsignedShort();
                    }
                    j2 = unsignedShort;
                    if (z2) {
                        String.format("Offset: %d, tagName: %s", Long.valueOf(j2), c1653lq.b);
                    }
                    if (j2 > 0) {
                        hashSet = hashSet2;
                        if (!hashSet.contains(Integer.valueOf((int) j2))) {
                            c1809nq.b(j2);
                            s(c1809nq, num.intValue());
                        }
                    } else {
                        hashSet = hashSet2;
                    }
                    c1809nq.b(j3);
                } else {
                    hashSet = hashSet2;
                    int i6 = c1809nq.c + this.h;
                    byte[] bArr = new byte[(int) j];
                    c1809nq.readFully(bArr);
                    C1575kq c1575kq = new C1575kq(i6, bArr, unsignedShort3, i3);
                    mapArr2[i].put(c1653lq.b, c1575kq);
                    String str2 = c1653lq.b;
                    if ("DNGVersion".equals(str2)) {
                        this.c = 3;
                    }
                    if ((("Make".equals(str2) || "Model".equals(str2)) && c1575kq.f(this.f).contains("PENTAX")) || ("Compression".equals(str2) && c1575kq.e(this.f) == 65535)) {
                        this.c = 8;
                    }
                    if (c1809nq.c != j3) {
                        c1809nq.b(j3);
                    }
                }
            } else {
                c1809nq.b(j3);
                hashSet = hashSet2;
            }
            s3 = (short) (s4 + 1);
            hashSet2 = hashSet;
            s2 = s2;
        }
        HashSet hashSet3 = hashSet2;
        int i7 = c1809nq.readInt();
        if (z2) {
            String.format("nextIfdOffset: %d", Integer.valueOf(i7));
        }
        long j4 = i7;
        if (j4 <= 0 || hashSet3.contains(Integer.valueOf(i7))) {
            return;
        }
        c1809nq.b(j4);
        if (mapArr[4].isEmpty()) {
            s(c1809nq, 4);
        } else if (mapArr[5].isEmpty()) {
            s(c1809nq, 5);
        }
    }

    public final void t(int i, String str, String str2) {
        HashMap[] mapArr = this.d;
        if (mapArr[i].isEmpty() || mapArr[i].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i];
        map.put(str2, map.get(str));
        mapArr[i].remove(str);
    }

    public final void u(C1497jq c1497jq) throws IOException {
        C1575kq c1575kq;
        HashMap map = this.d[4];
        C1575kq c1575kq2 = (C1575kq) map.get("Compression");
        if (c1575kq2 == null) {
            m(c1497jq, map);
            return;
        }
        int iE = c1575kq2.e(this.f);
        if (iE != 1) {
            if (iE == 6) {
                m(c1497jq, map);
                return;
            } else if (iE != 7) {
                return;
            }
        }
        C1575kq c1575kq3 = (C1575kq) map.get("BitsPerSample");
        if (c1575kq3 != null) {
            int[] iArr = (int[]) c1575kq3.g(this.f);
            int[] iArr2 = m;
            if (!Arrays.equals(iArr2, iArr)) {
                if (this.c != 3 || (c1575kq = (C1575kq) map.get("PhotometricInterpretation")) == null) {
                    return;
                }
                int iE2 = c1575kq.e(this.f);
                if ((iE2 != 1 || !Arrays.equals(iArr, n)) && (iE2 != 6 || !Arrays.equals(iArr, iArr2))) {
                    return;
                }
            }
            C1575kq c1575kq4 = (C1575kq) map.get("StripOffsets");
            C1575kq c1575kq5 = (C1575kq) map.get("StripByteCounts");
            if (c1575kq4 == null || c1575kq5 == null) {
                return;
            }
            long[] jArrM = AbstractC0925cT.m(c1575kq4.g(this.f));
            long[] jArrM2 = AbstractC0925cT.m(c1575kq5.g(this.f));
            if (jArrM == null || jArrM.length == 0) {
                Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                return;
            }
            if (jArrM2 == null || jArrM2.length == 0) {
                Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                return;
            }
            if (jArrM.length != jArrM2.length) {
                Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                return;
            }
            long j = 0;
            for (long j2 : jArrM2) {
                j += j2;
            }
            byte[] bArr = new byte[(int) j];
            this.g = true;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < jArrM.length; i3++) {
                int i4 = (int) jArrM[i3];
                int i5 = (int) jArrM2[i3];
                if (i3 < jArrM.length - 1 && i4 + i5 != jArrM[i3 + 1]) {
                    this.g = false;
                }
                int i6 = i4 - i;
                if (i6 < 0) {
                    return;
                }
                long j3 = i6;
                if (c1497jq.skip(j3) != j3) {
                    return;
                }
                int i7 = i + i6;
                byte[] bArr2 = new byte[i5];
                if (c1497jq.read(bArr2) != i5) {
                    return;
                }
                i = i7 + i5;
                System.arraycopy(bArr2, 0, bArr, i2, i5);
                i2 += i5;
            }
            if (this.g) {
                long j4 = jArrM[0];
            }
        }
    }

    public final void v(int i, int i2) {
        HashMap[] mapArr = this.d;
        if (mapArr[i].isEmpty() || mapArr[i2].isEmpty()) {
            return;
        }
        C1575kq c1575kq = (C1575kq) mapArr[i].get("ImageLength");
        C1575kq c1575kq2 = (C1575kq) mapArr[i].get("ImageWidth");
        C1575kq c1575kq3 = (C1575kq) mapArr[i2].get("ImageLength");
        C1575kq c1575kq4 = (C1575kq) mapArr[i2].get("ImageWidth");
        if (c1575kq == null || c1575kq2 == null || c1575kq3 == null || c1575kq4 == null) {
            return;
        }
        int iE = c1575kq.e(this.f);
        int iE2 = c1575kq2.e(this.f);
        int iE3 = c1575kq3.e(this.f);
        int iE4 = c1575kq4.e(this.f);
        if (iE >= iE3 || iE2 >= iE4) {
            return;
        }
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    public final void w(C1809nq c1809nq, int i) throws IOException {
        C1575kq c1575kqC;
        C1575kq c1575kqC2;
        HashMap[] mapArr = this.d;
        C1575kq c1575kq = (C1575kq) mapArr[i].get("DefaultCropSize");
        C1575kq c1575kq2 = (C1575kq) mapArr[i].get("SensorTopBorder");
        C1575kq c1575kq3 = (C1575kq) mapArr[i].get("SensorLeftBorder");
        C1575kq c1575kq4 = (C1575kq) mapArr[i].get("SensorBottomBorder");
        C1575kq c1575kq5 = (C1575kq) mapArr[i].get("SensorRightBorder");
        if (c1575kq != null) {
            if (c1575kq.f2090a == 5) {
                C1731mq[] c1731mqArr = (C1731mq[]) c1575kq.g(this.f);
                if (c1731mqArr == null || c1731mqArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(c1731mqArr));
                    return;
                }
                c1575kqC = C1575kq.b(c1731mqArr[0], this.f);
                c1575kqC2 = C1575kq.b(c1731mqArr[1], this.f);
            } else {
                int[] iArr = (int[]) c1575kq.g(this.f);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                c1575kqC = C1575kq.c(iArr[0], this.f);
                c1575kqC2 = C1575kq.c(iArr[1], this.f);
            }
            mapArr[i].put("ImageWidth", c1575kqC);
            mapArr[i].put("ImageLength", c1575kqC2);
            return;
        }
        if (c1575kq2 != null && c1575kq3 != null && c1575kq4 != null && c1575kq5 != null) {
            int iE = c1575kq2.e(this.f);
            int iE2 = c1575kq4.e(this.f);
            int iE3 = c1575kq5.e(this.f);
            int iE4 = c1575kq3.e(this.f);
            if (iE2 <= iE || iE3 <= iE4) {
                return;
            }
            C1575kq c1575kqC3 = C1575kq.c(iE2 - iE, this.f);
            C1575kq c1575kqC4 = C1575kq.c(iE3 - iE4, this.f);
            mapArr[i].put("ImageLength", c1575kqC3);
            mapArr[i].put("ImageWidth", c1575kqC4);
            return;
        }
        C1575kq c1575kq6 = (C1575kq) mapArr[i].get("ImageLength");
        C1575kq c1575kq7 = (C1575kq) mapArr[i].get("ImageWidth");
        if (c1575kq6 == null || c1575kq7 == null) {
            C1575kq c1575kq8 = (C1575kq) mapArr[i].get("JPEGInterchangeFormat");
            C1575kq c1575kq9 = (C1575kq) mapArr[i].get("JPEGInterchangeFormatLength");
            if (c1575kq8 == null || c1575kq9 == null) {
                return;
            }
            int iE5 = c1575kq8.e(this.f);
            int iE6 = c1575kq8.e(this.f);
            c1809nq.b(iE5);
            byte[] bArr = new byte[iE6];
            c1809nq.read(bArr);
            e(new C1497jq(bArr), iE5, i);
        }
    }

    public final void x() {
        v(0, 5);
        v(0, 4);
        v(5, 4);
        HashMap[] mapArr = this.d;
        C1575kq c1575kq = (C1575kq) mapArr[1].get("PixelXDimension");
        C1575kq c1575kq2 = (C1575kq) mapArr[1].get("PixelYDimension");
        if (c1575kq != null && c1575kq2 != null) {
            mapArr[0].put("ImageWidth", c1575kq);
            mapArr[0].put("ImageLength", c1575kq2);
        }
        if (mapArr[4].isEmpty() && n(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        n(mapArr[4]);
        t(0, "ThumbnailOrientation", "Orientation");
        t(0, "ThumbnailImageLength", "ImageLength");
        t(0, "ThumbnailImageWidth", "ImageWidth");
        t(5, "ThumbnailOrientation", "Orientation");
        t(5, "ThumbnailImageLength", "ImageLength");
        t(5, "ThumbnailImageWidth", "ImageWidth");
        t(4, "Orientation", "ThumbnailOrientation");
        t(4, "ImageLength", "ThumbnailImageLength");
        t(4, "ImageWidth", "ThumbnailImageWidth");
    }
}
