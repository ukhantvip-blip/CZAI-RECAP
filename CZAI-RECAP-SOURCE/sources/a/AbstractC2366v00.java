package a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: a.v00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2366v00 extends AbstractC2444w00 {
    public static InterfaceC2132s00 a0(Iterator it) {
        AbstractC0155Dy.u(it, "<this>");
        return b0(new C0550Te(it, 3));
    }

    public static InterfaceC2132s00 b0(InterfaceC2132s00 interfaceC2132s00) {
        return interfaceC2132s00 instanceof C0371Mh ? interfaceC2132s00 : new C0371Mh(interfaceC2132s00);
    }

    public static C1888or c0(InterfaceC2132s00 interfaceC2132s00, InterfaceC0721Zt interfaceC0721Zt) {
        AbstractC0155Dy.u(interfaceC0721Zt, "predicate");
        return new C1888or(interfaceC2132s00, true, interfaceC0721Zt);
    }

    public static Object d0(InterfaceC2132s00 interfaceC2132s00) {
        Iterator it = interfaceC2132s00.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static InterfaceC2132s00 e0(Object obj, InterfaceC0721Zt interfaceC0721Zt) {
        AbstractC0155Dy.u(interfaceC0721Zt, "nextFunction");
        return obj == null ? C1496jp.f2033a : new C1266gr(new HO(obj, 8), interfaceC0721Zt);
    }

    public static M60 f0(InterfaceC2132s00 interfaceC2132s00, InterfaceC0721Zt interfaceC0721Zt) {
        AbstractC0155Dy.u(interfaceC2132s00, "<this>");
        return new M60(interfaceC2132s00, interfaceC0721Zt, 1);
    }

    public static C1888or g0(InterfaceC2132s00 interfaceC2132s00, InterfaceC0721Zt interfaceC0721Zt) {
        return new C1888or(new M60(interfaceC2132s00, interfaceC0721Zt, 1), false, C2015qT.G);
    }

    public static List h0(InterfaceC2132s00 interfaceC2132s00) {
        Iterator it = interfaceC2132s00.iterator();
        if (!it.hasNext()) {
            return C1186fp.f1835a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return Ua0.P(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
