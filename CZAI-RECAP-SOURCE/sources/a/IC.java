package a;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class IC {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RX f550a;
    public final InterfaceC0695Yt b;
    public final LinkedHashMap c = new LinkedHashMap();

    public IC(RX rx, C1879oi c1879oi) {
        this.f550a = rx;
        this.b = c1879oi;
    }

    public final InterfaceC1035du a(Object obj, int i, Object obj2) {
        C0319Kg c0319Kg;
        LinkedHashMap linkedHashMap = this.c;
        HC hc = (HC) linkedHashMap.get(obj);
        if (hc != null && hc.c == i && AbstractC0155Dy.n(hc.b, obj2)) {
            InterfaceC1035du interfaceC1035du = hc.d;
            if (interfaceC1035du != null) {
                return interfaceC1035du;
            }
            c0319Kg = new C0319Kg(1403994769, new T3(hc.e, 8, hc), true);
            hc.d = c0319Kg;
        } else {
            HC hc2 = new HC(this, i, obj, obj2);
            linkedHashMap.put(obj, hc2);
            InterfaceC1035du interfaceC1035du2 = hc2.d;
            if (interfaceC1035du2 != null) {
                return interfaceC1035du2;
            }
            c0319Kg = new C0319Kg(1403994769, new T3(this, 8, hc2), true);
            hc2.d = c0319Kg;
        }
        return c0319Kg;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        HC hc = (HC) this.c.get(obj);
        if (hc != null) {
            return hc.b;
        }
        JC jc = (JC) this.b.invoke();
        int iC = jc.c(obj);
        if (iC != -1) {
            return jc.e(iC);
        }
        return null;
    }
}
