package a;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class SU implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pattern f1109a;

    public SU(String str) {
        Pattern patternCompile = Pattern.compile(str);
        AbstractC0155Dy.t(patternCompile, "compile(...)");
        this.f1109a = patternCompile;
    }

    public static C1266gr d(SU su, CharSequence charSequence) {
        su.getClass();
        AbstractC0155Dy.u(charSequence, "input");
        if (charSequence.length() >= 0) {
            return new C1266gr(new QU(su, charSequence, 0), RU.f1049a);
        }
        StringBuilder sbM = AbstractC0329Kq.m(0, "Start index out of bounds: ", ", input length: ");
        sbM.append(charSequence.length());
        throw new IndexOutOfBoundsException(sbM.toString());
    }

    public final boolean a(CharSequence charSequence) {
        AbstractC0155Dy.u(charSequence, "input");
        return this.f1109a.matcher(charSequence).find();
    }

    public final C1690mG b(CharSequence charSequence, int i) {
        AbstractC0155Dy.u(charSequence, "input");
        Matcher matcher = this.f1109a.matcher(charSequence);
        AbstractC0155Dy.t(matcher, "matcher(...)");
        return AbstractC1194fx.d(matcher, i, charSequence);
    }

    public final C1690mG e(CharSequence charSequence) {
        AbstractC0155Dy.u(charSequence, "input");
        Matcher matcher = this.f1109a.matcher(charSequence);
        AbstractC0155Dy.t(matcher, "matcher(...)");
        if (matcher.matches()) {
            return new C1690mG(matcher, charSequence);
        }
        return null;
    }

    public final boolean f(CharSequence charSequence) {
        AbstractC0155Dy.u(charSequence, "input");
        return this.f1109a.matcher(charSequence).matches();
    }

    public final String g(CharSequence charSequence, InterfaceC0721Zt interfaceC0721Zt) {
        AbstractC0155Dy.u(charSequence, "input");
        int i = 0;
        C1690mG c1690mGB = b(charSequence, 0);
        if (c1690mGB == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append(charSequence, i, c1690mGB.b().f1575a);
            sb.append((CharSequence) interfaceC0721Zt.invoke(c1690mGB));
            i = c1690mGB.b().b + 1;
            c1690mGB = c1690mGB.d();
            if (i >= length) {
                break;
            }
        } while (c1690mGB != null);
        if (i < length) {
            sb.append(charSequence, i, length);
        }
        String string = sb.toString();
        AbstractC0155Dy.t(string, "toString(...)");
        return string;
    }

    public final String h(CharSequence charSequence, String str) {
        AbstractC0155Dy.u(charSequence, "input");
        AbstractC0155Dy.u(str, "replacement");
        String strReplaceAll = this.f1109a.matcher(charSequence).replaceAll(str);
        AbstractC0155Dy.t(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public final List i(CharSequence charSequence, int i) {
        AbstractC0155Dy.u(charSequence, "input");
        AbstractC1753n50.e1(i);
        Matcher matcher = this.f1109a.matcher(charSequence);
        if (i == 1 || !matcher.find()) {
            return Ua0.P(charSequence.toString());
        }
        int i2 = 10;
        if (i > 0 && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = i - 1;
        int iEnd = 0;
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i3 >= 0 && arrayList.size() == i3) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    public final String toString() {
        String string = this.f1109a.toString();
        AbstractC0155Dy.t(string, "toString(...)");
        return string;
    }

    public SU(String str, int i) {
        TU[] tuArr = TU.f1172a;
        Pattern patternCompile = Pattern.compile(str, 66);
        AbstractC0155Dy.t(patternCompile, "compile(...)");
        this.f1109a = patternCompile;
    }
}
