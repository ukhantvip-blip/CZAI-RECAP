package a;

import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: renamed from: a.mG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1690mG implements InterfaceC1456jG {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matcher f2171a;
    public final CharSequence b;
    public final C1612lG c;
    public C1534kG d;

    public C1690mG(Matcher matcher, CharSequence charSequence) {
        AbstractC0155Dy.u(charSequence, "input");
        this.f2171a = matcher;
        this.b = charSequence;
        this.c = new C1612lG(this, 0);
    }

    public final List a() {
        if (this.d == null) {
            this.d = new C1534kG(this);
        }
        C1534kG c1534kG = this.d;
        AbstractC0155Dy.r(c1534kG);
        return c1534kG;
    }

    public final C1039dy b() {
        Matcher matcher = this.f2171a;
        return AbstractC2205sx.g0(matcher.start(), matcher.end());
    }

    public final String c() {
        String strGroup = this.f2171a.group();
        AbstractC0155Dy.t(strGroup, "group(...)");
        return strGroup;
    }

    public final C1690mG d() {
        Matcher matcher = this.f2171a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        AbstractC0155Dy.t(matcher2, "matcher(...)");
        return AbstractC1194fx.d(matcher2, iEnd, charSequence);
    }
}
