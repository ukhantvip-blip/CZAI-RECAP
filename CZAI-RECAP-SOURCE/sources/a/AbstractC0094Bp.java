package a;

/* JADX INFO: renamed from: a.Bp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0094Bp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0120Cp f213a = new C0120Cp(new C1089ea0(null, null, null, null, false, null, 63));

    public final C0120Cp a(AbstractC0094Bp abstractC0094Bp) {
        C1089ea0 c1089ea0 = ((C0120Cp) this).b;
        C0380Mq c0380Mq = c1089ea0.f1773a;
        if (c0380Mq == null) {
            c0380Mq = ((C0120Cp) abstractC0094Bp).b.f1773a;
        }
        C1591l20 c1591l20 = c1089ea0.b;
        if (c1591l20 == null) {
            c1591l20 = ((C0120Cp) abstractC0094Bp).b.b;
        }
        C2417vd c2417vd = c1089ea0.c;
        if (c2417vd == null) {
            c2417vd = ((C0120Cp) abstractC0094Bp).b.c;
        }
        C2643yY c2643yY = c1089ea0.d;
        if (c2643yY == null) {
            c2643yY = ((C0120Cp) abstractC0094Bp).b.d;
        }
        return new C0120Cp(new C1089ea0(c0380Mq, c1591l20, c2417vd, c2643yY, false, AbstractC1224gG.n0(c1089ea0.f, ((C0120Cp) abstractC0094Bp).b.f), 16));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof AbstractC0094Bp) && AbstractC0155Dy.n(((C0120Cp) ((AbstractC0094Bp) obj)).b, ((C0120Cp) this).b);
    }

    public final int hashCode() {
        return ((C0120Cp) this).b.hashCode();
    }

    public final String toString() {
        if (equals(f213a)) {
            return "EnterTransition.None";
        }
        StringBuilder sb = new StringBuilder("EnterTransition: \nFade - ");
        C1089ea0 c1089ea0 = ((C0120Cp) this).b;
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
        return sb.toString();
    }
}
