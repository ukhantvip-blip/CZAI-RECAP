package a;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: a.Hs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0253Hs implements InterfaceC0304Jr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f530a;
    public final /* synthetic */ List b;
    public final /* synthetic */ ZI c;

    public /* synthetic */ C0253Hs(ArrayList arrayList, ZI zi, int i) {
        this.f530a = i;
        this.b = arrayList;
        this.c = zi;
    }

    @Override // a.InterfaceC0304Jr
    public final Object emit(Object obj, InterfaceC1567ki interfaceC1567ki) {
        switch (this.f530a) {
            case 0:
                InterfaceC1583ky interfaceC1583ky = (InterfaceC1583ky) obj;
                boolean z = interfaceC1583ky instanceof C0201Fs;
                List list = this.b;
                if (z) {
                    list.add(interfaceC1583ky);
                } else if (interfaceC1583ky instanceof C0227Gs) {
                    list.remove(((C0227Gs) interfaceC1583ky).f481a);
                }
                this.c.setValue(Boolean.valueOf(!list.isEmpty()));
                break;
            case 1:
                InterfaceC1583ky interfaceC1583ky2 = (InterfaceC1583ky) obj;
                boolean z2 = interfaceC1583ky2 instanceof C0463Pv;
                List list2 = this.b;
                if (z2) {
                    list2.add(interfaceC1583ky2);
                } else if (interfaceC1583ky2 instanceof C0489Qv) {
                    list2.remove(((C0489Qv) interfaceC1583ky2).f1013a);
                }
                this.c.setValue(Boolean.valueOf(!list2.isEmpty()));
                break;
            default:
                InterfaceC1583ky interfaceC1583ky3 = (InterfaceC1583ky) obj;
                boolean z3 = interfaceC1583ky3 instanceof SR;
                List list3 = this.b;
                if (z3) {
                    list3.add(interfaceC1583ky3);
                } else if (interfaceC1583ky3 instanceof TR) {
                    list3.remove(((TR) interfaceC1583ky3).f1169a);
                } else if (interfaceC1583ky3 instanceof RR) {
                    list3.remove(((RR) interfaceC1583ky3).f1046a);
                }
                this.c.setValue(Boolean.valueOf(!list3.isEmpty()));
                break;
        }
        return C2258tb0.f2566a;
    }
}
