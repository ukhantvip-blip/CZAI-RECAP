package a;

import java.io.IOException;
import java.security.Key;
import java.security.spec.KeySpec;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class J7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f595a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48};

    public static void A(StringBuilder sb, String str, int i, String str2, int i2) {
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
    }

    public static void B(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static /* synthetic */ int C(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static /* synthetic */ int[] D(int i) {
        int[] iArr = new int[i];
        System.arraycopy(f595a, 0, iArr, 0, i);
        return iArr;
    }

    public static int a(int i, int i2, int i3, int i4) {
        return i + i2 + i3 + i4;
    }

    public static long b(long j, long j2, long j3, long j4) {
        return (j * j2) + j3 + j4;
    }

    public static InterfaceC2157sG c(float f, C1800nh c1800nh, int i, C0105Ca c0105Ca, C1800nh c1800nh2) {
        Q8 q8G = S8.g(f);
        c1800nh.b0(i);
        return CX.a(q8G, c0105Ca, c1800nh2);
    }

    public static GH d(DH dh, float f, C1800nh c1800nh, DH dh2, float f2) {
        AbstractC2438vw.g(c1800nh, androidx.compose.foundation.layout.d.h(dh, f));
        return androidx.compose.foundation.layout.d.f(dh2, f2);
    }

    public static Object e(C1800nh c1800nh, boolean z, int i) {
        c1800nh.u(z);
        c1800nh.b0(i);
        return c1800nh.Q();
    }

    public static String f(IOException iOException, StringBuilder sb) {
        sb.append(iOException.getMessage());
        return sb.toString();
    }

    public static String g(Class cls, StringBuilder sb) {
        sb.append(cls.getCanonicalName());
        return sb.toString();
    }

    public static String h(Exception exc, StringBuilder sb) {
        sb.append(exc.toString());
        return sb.toString();
    }

    public static String i(String str, String str2, float f) {
        return str + f + str2;
    }

    public static String j(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String k(String str, CipherParameters cipherParameters) {
        return str.concat(cipherParameters.getClass().getName());
    }

    public static String l(StringBuilder sb, float f, char c) {
        sb.append(f);
        sb.append(c);
        return sb.toString();
    }

    public static String m(StringBuilder sb, int i, char c) {
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    public static String n(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String o(Key key, StringBuilder sb, String str) {
        sb.append(key.getClass());
        sb.append(str);
        return sb.toString();
    }

    public static String p(KeySpec keySpec, StringBuilder sb, String str) {
        sb.append(keySpec.getClass());
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder q(String str, int i, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    public static StringBuilder r(String str, String str2, String str3, long j) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(j);
        return sb;
    }

    public static StringBuilder s(String str, String str2, StringBuilder sb, ASN1ObjectIdentifier aSN1ObjectIdentifier, ConfigurableProvider configurableProvider) {
        sb.append(str);
        configurableProvider.addAlgorithm(str2, aSN1ObjectIdentifier, sb.toString());
        return new StringBuilder();
    }

    public static StringBuilder t(ConfigurableProvider configurableProvider, String str, String str2, String str3, ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        configurableProvider.addAlgorithm(str, aSN1ObjectIdentifier, str2);
        StringBuilder sb = new StringBuilder();
        sb.append(str3);
        return sb;
    }

    public static void u(int i, C0319Kg c0319Kg, C1513k20 c1513k20, C1800nh c1800nh, int i2) {
        c0319Kg.invoke(c1513k20, c1800nh, Integer.valueOf(i));
        c1800nh.b0(i2);
    }

    public static void v(int i, C1800nh c1800nh, int i2, X6 x6) {
        c1800nh.n0(Integer.valueOf(i));
        c1800nh.c(Integer.valueOf(i2), x6);
    }

    public static void w(C1800nh c1800nh, boolean z, boolean z2, boolean z3, boolean z4) {
        c1800nh.u(z);
        c1800nh.u(z2);
        c1800nh.u(z3);
        c1800nh.u(z4);
    }

    public static void x(GH gh, C1800nh c1800nh, int i, boolean z, boolean z2) {
        AbstractC0132Db.a(gh, c1800nh, i);
        c1800nh.u(z);
        c1800nh.u(z2);
    }

    public static /* synthetic */ void y(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void z(StringBuilder sb, int i, String str, int i2, String str2) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
    }
}
