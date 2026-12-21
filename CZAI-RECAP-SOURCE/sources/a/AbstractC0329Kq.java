package a;

import androidx.media3.common.util.Log;
import com.recapai.app.util.DiagnosticsLogger;
import java.io.IOException;
import okio.Path;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.util.Arrays;

/* JADX INFO: renamed from: a.Kq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC0329Kq {
    public static int a(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    public static int b(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    public static int c(int i, int i2, int i3, int i4) {
        return C0317Ke.n1(i) + i2 + i3 + i4;
    }

    public static int d(ASN1Sequence aSN1Sequence, int i) {
        return ASN1Integer.getInstance(aSN1Sequence.getObjectAt(i)).intValueExact();
    }

    public static Object e(C1800nh c1800nh, int i, int i2) {
        c1800nh.b0(i);
        c1800nh.b0(i2);
        return c1800nh.Q();
    }

    public static Object f(DH dh, float f, C1800nh c1800nh, Q40 q40) {
        AbstractC2438vw.g(c1800nh, androidx.compose.foundation.layout.d.n(dh, f));
        return c1800nh.n(q40);
    }

    public static String g(String str, int i, String str2, int i2, String str3) {
        return str + i + str2 + i2 + str3;
    }

    public static String h(String str, IOException iOException) {
        return str + iOException;
    }

    public static String i(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static String j(Path path, String str) {
        return str + path;
    }

    public static String k(ASN1Sequence aSN1Sequence, StringBuilder sb) {
        sb.append(aSN1Sequence.size());
        return sb.toString();
    }

    public static String l(ConfigurableProvider configurableProvider, String str, String str2, String str3, ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        configurableProvider.addAlgorithm(str, str2);
        return str3 + aSN1ObjectIdentifier;
    }

    public static StringBuilder m(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder n(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    public static ASN1EncodableVector o(ASN1EncodableVector aSN1EncodableVector, ASN1EncodableVector aSN1EncodableVector2) {
        aSN1EncodableVector2.add(new DERSequence(aSN1EncodableVector));
        return new ASN1EncodableVector();
    }

    public static void p(int i, int i2, int i3, int i4, int i5) {
        AbstractC2438vw.e(i);
        AbstractC2438vw.e(i2);
        AbstractC2438vw.e(i3);
        AbstractC2438vw.e(i4);
        AbstractC2438vw.e(i5);
    }

    public static /* synthetic */ void q(int i, String str) {
        if (i == 0) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = AbstractC0155Dy.class.getName();
            int i2 = 0;
            while (!stackTrace[i2].getClassName().equals(name)) {
                i2++;
            }
            while (stackTrace[i2].getClassName().equals(name)) {
                i2++;
            }
            StackTraceElement stackTraceElement = stackTrace[i2];
            StringBuilder sbN = AbstractC2146s70.n("Parameter specified as non-null is null: method ", stackTraceElement.getClassName(), ".", stackTraceElement.getMethodName(), ", parameter ");
            sbN.append(str);
            NullPointerException nullPointerException = new NullPointerException(sbN.toString());
            AbstractC0155Dy.b0(nullPointerException, AbstractC0155Dy.class.getName());
            throw nullPointerException;
        }
    }

    public static void r(int i, String str, String str2) {
        Log.w(str2, str + i);
    }

    public static /* synthetic */ void s(InterfaceC0321Ki interfaceC0321Ki) {
        if (interfaceC0321Ki != null) {
            throw new ClassCastException();
        }
    }

    public static void t(String str, String str2, DiagnosticsLogger diagnosticsLogger, String str3) {
        diagnosticsLogger.log(str3, str + str2);
    }

    public static void u(StringBuilder sb, String str, DiagnosticsLogger diagnosticsLogger, String str2) {
        sb.append(str);
        diagnosticsLogger.log(str2, sb.toString());
    }

    public static byte[] v(ASN1Sequence aSN1Sequence, int i) {
        return ASN1OctetString.getInstance(aSN1Sequence.getObjectAt(i)).getOctets();
    }

    public static int w(int i, int i2, int i3, int i4) {
        return C0265Ie.r0(i) + i2 + i3 + i4;
    }

    public static byte[] x(ASN1Sequence aSN1Sequence, int i) {
        return Arrays.clone(ASN1OctetString.getInstance(aSN1Sequence.getObjectAt(i)).getOctets());
    }

    public static /* synthetic */ String y(int i) {
        if (i == 1) {
            return "Measuring";
        }
        if (i == 2) {
            return "LookaheadMeasuring";
        }
        if (i == 3) {
            return "LayingOut";
        }
        if (i != 4) {
            return i != 5 ? "null" : "Idle";
        }
        return "LookaheadLayingOut";
    }
}
