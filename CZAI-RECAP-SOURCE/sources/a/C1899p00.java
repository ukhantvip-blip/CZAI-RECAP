package a;

import java.util.List;

/* JADX INFO: renamed from: a.p00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1899p00 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2315a;
    public final double b;
    public final double c;
    public final String d;
    public final boolean e;
    public final List f;
    public final double g;
    public final String h;

    public C1899p00(String str, double d, double d2, String str2, boolean z, List list, double d3, String str3) {
        AbstractC0155Dy.u(str, "sourceText");
        AbstractC0155Dy.u(str3, "speakers");
        this.f2315a = str;
        this.b = d;
        this.c = d2;
        this.d = str2;
        this.e = z;
        this.f = list;
        this.g = d3;
        this.h = str3;
    }

    public static C1899p00 a(C1899p00 c1899p00, String str, double d, List list, int i) {
        double d2 = (i & 2) != 0 ? c1899p00.b : d;
        List list2 = (i & 32) != 0 ? c1899p00.f : list;
        AbstractC0155Dy.u(str, "sourceText");
        String str2 = c1899p00.d;
        AbstractC0155Dy.u(str2, "boundary");
        AbstractC0155Dy.u(list2, "sourceSegmentIds");
        String str3 = c1899p00.h;
        AbstractC0155Dy.u(str3, "speakers");
        return new C1899p00(str, d2, c1899p00.c, str2, c1899p00.e, list2, c1899p00.g, str3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1899p00)) {
            return false;
        }
        C1899p00 c1899p00 = (C1899p00) obj;
        return AbstractC0155Dy.n(this.f2315a, c1899p00.f2315a) && Double.compare(this.b, c1899p00.b) == 0 && Double.compare(this.c, c1899p00.c) == 0 && AbstractC0155Dy.n(this.d, c1899p00.d) && this.e == c1899p00.e && AbstractC0155Dy.n(this.f, c1899p00.f) && Double.compare(this.g, c1899p00.g) == 0 && AbstractC0155Dy.n(this.h, c1899p00.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + AbstractC2146s70.c(LM.c(this.f, AbstractC2146s70.e(AbstractC2146s70.d(AbstractC2146s70.c(AbstractC2146s70.c(this.f2315a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpeechUnit(sourceText=");
        sb.append(this.f2315a);
        sb.append(", speechStartSec=");
        sb.append(this.b);
        sb.append(", speechEndSec=");
        sb.append(this.c);
        sb.append(", boundary=");
        sb.append(this.d);
        sb.append(", forced=");
        sb.append(this.e);
        sb.append(", sourceSegmentIds=");
        sb.append(this.f);
        sb.append(", confidence=");
        sb.append(this.g);
        sb.append(", speakers=");
        return AbstractC2146s70.m(sb, this.h, ")");
    }
}
