package a;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class AE extends CE {
    @Override // a.CE
    public final void a(long j, Object obj) {
        ((AbstractC2521x0) ((InterfaceC1895oy) Sb0.c.i(j, obj))).f2760a = false;
    }

    @Override // a.CE
    public final void b(long j, Object obj, Object obj2) {
        Qb0 qb0 = Sb0.c;
        InterfaceC1895oy interfaceC1895oyA = (InterfaceC1895oy) qb0.i(j, obj);
        InterfaceC1895oy interfaceC1895oy = (InterfaceC1895oy) qb0.i(j, obj2);
        int size = interfaceC1895oyA.size();
        int size2 = interfaceC1895oy.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC2521x0) interfaceC1895oyA).f2760a) {
                interfaceC1895oyA = interfaceC1895oyA.a(size2 + size);
            }
            interfaceC1895oyA.addAll(interfaceC1895oy);
        }
        if (size > 0) {
            interfaceC1895oy = interfaceC1895oyA;
        }
        Sb0.s(j, obj, interfaceC1895oy);
    }

    @Override // a.CE
    public final List c(long j, Object obj) {
        InterfaceC1895oy interfaceC1895oy = (InterfaceC1895oy) Sb0.c.i(j, obj);
        if (((AbstractC2521x0) interfaceC1895oy).f2760a) {
            return interfaceC1895oy;
        }
        int size = interfaceC1895oy.size();
        InterfaceC1895oy interfaceC1895oyA = interfaceC1895oy.a(size == 0 ? 10 : size * 2);
        Sb0.s(j, obj, interfaceC1895oyA);
        return interfaceC1895oyA;
    }
}
