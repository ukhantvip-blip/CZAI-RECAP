package a;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.pqc.crypto.xmss.XMSSMTParameters;

/* JADX INFO: renamed from: a.s70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC2146s70 {
    public static final boolean a(int i) {
        return !AbstractC2228t90.b.get();
    }

    public static final boolean b(int i) {
        Boolean bool;
        if (AbstractC2228t90.b.get()) {
            try {
                bool = (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
            } catch (Exception unused) {
                AbstractC2228t90.f2543a.info("Conscrypt is not available or does not support checking for FIPS build.");
                bool = Boolean.FALSE;
            }
            if (!bool.booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static int c(int i, int i2, double d) {
        return (Double.hashCode(d) + i) * i2;
    }

    public static int d(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static int e(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static X6 f(C1800nh c1800nh, InterfaceC2157sG interfaceC2157sG, C1800nh c1800nh2, YP yp) {
        AbstractC0128Cx.K(c1800nh, C1023dh.c(), interfaceC2157sG);
        AbstractC0128Cx.K(c1800nh2, C1023dh.d(), yp);
        return C1023dh.b();
    }

    public static Object g(C1800nh c1800nh, int i) {
        c1800nh.x();
        c1800nh.b0(i);
        return c1800nh.Q();
    }

    public static String h(int i, String str, String str2) {
        return str + i + str2;
    }

    public static String i(Class cls, String str, String str2) {
        return str + cls + str2;
    }

    public static String j(Exception exc, StringBuilder sb) {
        sb.append(exc.getMessage());
        return sb.toString();
    }

    public static String k(String str, String str2) {
        return str + str2;
    }

    public static String l(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String m(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder n(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static void o(int i, int i2, ASN1ObjectIdentifier aSN1ObjectIdentifier, HashMap map, Integer num) {
        map.put(num, new XMSSMTParameters(i, i2, aSN1ObjectIdentifier));
    }

    public static void p(C1800nh c1800nh) {
        c1800nh.x();
        c1800nh.w();
        c1800nh.x();
        c1800nh.x();
    }

    public static /* synthetic */ void q(AtomicReference atomicReference) {
        while (!atomicReference.compareAndSet(null, "VoxCPM line blank") && atomicReference.get() == null) {
        }
    }

    public static /* synthetic */ void r(AtomicReference atomicReference, String str) {
        while (!atomicReference.compareAndSet(null, str) && atomicReference.get() == null) {
        }
    }

    public static /* synthetic */ void s(AtomicReference atomicReference, Throwable th) {
        while (!atomicReference.compareAndSet(null, th) && atomicReference.get() == null) {
        }
    }
}
