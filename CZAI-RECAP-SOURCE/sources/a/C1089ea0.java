package a;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: a.ea0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1089ea0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0380Mq f1773a;
    public final C1591l20 b;
    public final C2417vd c;
    public final C2643yY d;
    public final boolean e;
    public final Map f;

    public C1089ea0(C0380Mq c0380Mq, C1591l20 c1591l20, C2417vd c2417vd, C2643yY c2643yY, boolean z, Map map) {
        this.f1773a = c0380Mq;
        this.b = c1591l20;
        this.c = c2417vd;
        this.d = c2643yY;
        this.e = z;
        this.f = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1089ea0)) {
            return false;
        }
        C1089ea0 c1089ea0 = (C1089ea0) obj;
        return AbstractC0155Dy.n(this.f1773a, c1089ea0.f1773a) && AbstractC0155Dy.n(this.b, c1089ea0.b) && AbstractC0155Dy.n(this.c, c1089ea0.c) && AbstractC0155Dy.n(this.d, c1089ea0.d) && this.e == c1089ea0.e && AbstractC0155Dy.n(this.f, c1089ea0.f);
    }

    public final int hashCode() {
        C0380Mq c0380Mq = this.f1773a;
        int iHashCode = (c0380Mq == null ? 0 : c0380Mq.hashCode()) * 31;
        C1591l20 c1591l20 = this.b;
        int iHashCode2 = (iHashCode + (c1591l20 == null ? 0 : c1591l20.hashCode())) * 31;
        C2417vd c2417vd = this.c;
        int iHashCode3 = (iHashCode2 + (c2417vd == null ? 0 : c2417vd.hashCode())) * 31;
        C2643yY c2643yY = this.d;
        return this.f.hashCode() + AbstractC2146s70.e((iHashCode3 + (c2643yY != null ? c2643yY.hashCode() : 0)) * 31, 31, this.e);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.f1773a + ", slide=" + this.b + ", changeSize=" + this.c + ", scale=" + this.d + ", hold=" + this.e + ", effectsMap=" + this.f + ')';
    }

    public /* synthetic */ C1089ea0(C0380Mq c0380Mq, C1591l20 c1591l20, C2417vd c2417vd, C2643yY c2643yY, boolean z, LinkedHashMap linkedHashMap, int i) {
        this((i & 1) != 0 ? null : c0380Mq, (i & 2) != 0 ? null : c1591l20, (i & 4) != 0 ? null : c2417vd, (i & 8) == 0 ? c2643yY : null, (i & 16) != 0 ? false : z, (i & 32) != 0 ? C1264gp.f1877a : linkedHashMap);
    }
}
