package a;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: a.sG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2157sG {
    default int a(InterfaceC0077Ay interfaceC0077Ay, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new C1882ol((InterfaceC2752zy) list.get(i2), 1, 2, 0));
        }
        return e(new C0311Jy(interfaceC0077Ay, interfaceC0077Ay.getLayoutDirection()), arrayList, AbstractC1768nG.d(i, 0, 13)).getHeight();
    }

    default int b(InterfaceC0077Ay interfaceC0077Ay, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = 1;
            arrayList.add(new C1882ol((InterfaceC2752zy) list.get(i2), i3, i3, 0));
        }
        return e(new C0311Jy(interfaceC0077Ay, interfaceC0077Ay.getLayoutDirection()), arrayList, AbstractC1768nG.d(0, i, 7)).a();
    }

    default int c(InterfaceC0077Ay interfaceC0077Ay, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = 2;
            arrayList.add(new C1882ol((InterfaceC2752zy) list.get(i2), i3, i3, 0));
        }
        return e(new C0311Jy(interfaceC0077Ay, interfaceC0077Ay.getLayoutDirection()), arrayList, AbstractC1768nG.d(i, 0, 13)).getHeight();
    }

    default int d(InterfaceC0077Ay interfaceC0077Ay, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new C1882ol((InterfaceC2752zy) list.get(i2), 2, 1, 0));
        }
        return e(new C0311Jy(interfaceC0077Ay, interfaceC0077Ay.getLayoutDirection()), arrayList, AbstractC1768nG.d(0, i, 7)).a();
    }

    InterfaceC2235tG e(InterfaceC2313uG interfaceC2313uG, List list, long j);
}
