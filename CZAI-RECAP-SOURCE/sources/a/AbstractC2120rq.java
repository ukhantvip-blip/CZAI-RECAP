package a;

/* JADX INFO: renamed from: a.rq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2120rq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2198sq f2465a = new C2198sq(new C1089ea0(null, null, null, null, false, null, 63));
    public static final C2198sq b = new C2198sq(new C1089ea0(null, null, null, null, true, null, 47));

    public final C2198sq a(AbstractC2120rq abstractC2120rq) {
        C1089ea0 c1089ea0 = ((C2198sq) this).c;
        C0380Mq c0380Mq = c1089ea0.f1773a;
        if (c0380Mq == null) {
            c0380Mq = ((C2198sq) abstractC2120rq).c.f1773a;
        }
        C1591l20 c1591l20 = c1089ea0.b;
        if (c1591l20 == null) {
            c1591l20 = ((C2198sq) abstractC2120rq).c.b;
        }
        C2417vd c2417vd = c1089ea0.c;
        if (c2417vd == null) {
            c2417vd = ((C2198sq) abstractC2120rq).c.c;
        }
        C2643yY c2643yY = c1089ea0.d;
        if (c2643yY == null) {
            c2643yY = ((C2198sq) abstractC2120rq).c.d;
        }
        return new C2198sq(new C1089ea0(c0380Mq, c1591l20, c2417vd, c2643yY, c1089ea0.e || ((C2198sq) abstractC2120rq).c.e, AbstractC1224gG.n0(c1089ea0.f, ((C2198sq) abstractC2120rq).c.f)));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof AbstractC2120rq) && AbstractC0155Dy.n(((C2198sq) ((AbstractC2120rq) obj)).c, ((C2198sq) this).c);
    }

    public final int hashCode() {
        return ((C2198sq) this).c.hashCode();
    }

    public final String toString() {
        if (equals(f2465a)) {
            return "ExitTransition.None";
        }
        if (equals(b)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        StringBuilder sb = new StringBuilder("ExitTransition: \nFade - ");
        C1089ea0 c1089ea0 = ((C2198sq) this).c;
        C0380Mq c0380Mq = c1089ea0.f1773a;
        sb.append(c0380Mq != null ? c0380Mq.toString() : null);
        sb.append(",\nSlide - ");
        C1591l20 c1591l20 = c1089ea0.b;
        sb.append(c1591l20 != null ? c1591l20.toString() : null);
        sb.append(",\nShrink - ");
        C2417vd c2417vd = c1089ea0.c;
        sb.append(c2417vd != null ? c2417vd.toString() : null);
        sb.append(",\nScale - ");
        C2643yY c2643yY = c1089ea0.d;
        sb.append(c2643yY != null ? c2643yY.toString() : null);
        sb.append(",\nKeepUntilTransitionsFinished - ");
        sb.append(c1089ea0.e);
        return sb.toString();
    }
}
