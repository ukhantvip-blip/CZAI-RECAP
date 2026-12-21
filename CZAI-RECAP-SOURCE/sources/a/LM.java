package a;

import androidx.media3.common.util.Log;
import com.recapai.app.di.AppContainer;
import com.recapai.app.ui.util.ViewModelHelpersKt;
import java.util.List;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class LM {
    public static void A(StringBuilder sb, String str, long j, String str2) {
        sb.append(str);
        sb.append(j);
        sb.append(str2);
    }

    public static void B(StringBuilder sb, String str, ConfigurableProvider configurableProvider, String str2) {
        sb.append(str);
        configurableProvider.addAlgorithm(str2, sb.toString());
    }

    public static int C(int i, int i2, int i3, int i4) {
        return (i * i2) + i3 + i4;
    }

    public static int a(int i, int i2, int i3, int i4) {
        return ((i * i2) / i3) + i4;
    }

    public static int b(int i, int i2, long j) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static int c(List list, int i, int i2) {
        return (list.hashCode() + i) * i2;
    }

    public static long d(DH dh, float f, C1800nh c1800nh, int i) {
        AbstractC2438vw.g(c1800nh, androidx.compose.foundation.layout.d.n(dh, f));
        return AbstractC1194fx.I(i);
    }

    public static C0086Bh e(C1489ji c1489ji, C1800nh c1800nh) {
        C0086Bh c0086Bh = new C0086Bh(c1489ji);
        c1800nh.n0(c0086Bh);
        return c0086Bh;
    }

    public static ViewModelHelpersKt.AnonymousClass1 f(InterfaceC0721Zt interfaceC0721Zt, AppContainer appContainer, C1800nh c1800nh, int i) {
        ViewModelHelpersKt.AnonymousClass1 anonymousClass1 = new ViewModelHelpersKt.AnonymousClass1(interfaceC0721Zt, appContainer);
        c1800nh.b0(i);
        return anonymousClass1;
    }

    public static String g(int i, int i2, String str, String str2) {
        return str + i + str2 + i2;
    }

    public static String h(int i, String str) {
        return str + i;
    }

    public static String i(long j, String str) {
        return str + j;
    }

    public static String j(long j, String str, StringBuilder sb) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public static String k(Class cls, String str) {
        return str + cls;
    }

    public static String l(Object obj, String str) {
        return str.concat(obj.getClass().getName());
    }

    public static String m(String str, long j, String str2) {
        return str + j + str2;
    }

    public static String n(String str, String str2) {
        return str + str2;
    }

    public static String o(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String p(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String q(String str, String str2, ConfigurableProvider configurableProvider, String str3, String str4) {
        configurableProvider.addAlgorithm(str, str2);
        return str3 + str4;
    }

    public static String r(StringBuilder sb, boolean z, String str) {
        sb.append(z);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder s(String str, long j, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder t(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder u(String str, String str2, String str3, StringBuilder sb, ConfigurableProvider configurableProvider) {
        sb.append(str);
        configurableProvider.addAlgorithm(str2, sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str3);
        return sb2;
    }

    public static StringBuilder v(String str, String str2, ConfigurableProvider configurableProvider, String str3, String str4) {
        configurableProvider.addAlgorithm(str3, str + str2);
        return new StringBuilder(str4);
    }

    public static StringBuilder w(ConfigurableProvider configurableProvider, String str, String str2, String str3, String str4) {
        configurableProvider.addAlgorithm(str, str2);
        configurableProvider.addAlgorithm(str3, str4);
        return new StringBuilder();
    }

    public static ASN1ObjectIdentifier x(String str) {
        return new ASN1ObjectIdentifier(str).intern();
    }

    public static void y(long j, String str, StringBuilder sb) {
        sb.append((Object) C0576Ue.j(j));
        sb.append(str);
    }

    public static void z(String str, String str2, String str3) {
        Log.w(str3, str + str2);
    }
}
