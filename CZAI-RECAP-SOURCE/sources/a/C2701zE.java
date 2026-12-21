package a;

import java.util.List;

/* JADX INFO: renamed from: a.zE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2701zE extends BE {
    @Override // a.BE
    public final void a(long j, Object obj) {
        ((AbstractC2443w0) ((InterfaceC1817ny) Rb0.c.i(j, obj))).f2704a = false;
    }

    @Override // a.BE
    public final void b(long j, Object obj, Object obj2) {
        Pb0 pb0 = Rb0.c;
        InterfaceC1817ny interfaceC1817nyA = (InterfaceC1817ny) pb0.i(j, obj);
        InterfaceC1817ny interfaceC1817ny = (InterfaceC1817ny) pb0.i(j, obj2);
        int size = interfaceC1817nyA.size();
        int size2 = interfaceC1817ny.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC2443w0) interfaceC1817nyA).f2704a) {
                interfaceC1817nyA = interfaceC1817nyA.a(size2 + size);
            }
            interfaceC1817nyA.addAll(interfaceC1817ny);
        }
        if (size > 0) {
            interfaceC1817ny = interfaceC1817nyA;
        }
        Rb0.v(j, obj, interfaceC1817ny);
    }

    @Override // a.BE
    public final List c(long j, Object obj) {
        InterfaceC1817ny interfaceC1817ny = (InterfaceC1817ny) Rb0.c.i(j, obj);
        if (((AbstractC2443w0) interfaceC1817ny).f2704a) {
            return interfaceC1817ny;
        }
        int size = interfaceC1817ny.size();
        InterfaceC1817ny interfaceC1817nyA = interfaceC1817ny.a(size == 0 ? 10 : size * 2);
        Rb0.v(j, obj, interfaceC1817nyA);
        return interfaceC1817nyA;
    }
}
