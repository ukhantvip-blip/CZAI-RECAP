package a;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class WX implements VX {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0721Zt f1340a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;

    public WX(Map map, InterfaceC0721Zt interfaceC0721Zt) {
        this.f1340a = interfaceC0721Zt;
        this.b = map != null ? AbstractC1224gG.s0(map) : new LinkedHashMap();
        this.c = new LinkedHashMap();
    }

    @Override // a.VX
    public final UX a(String str, InterfaceC0695Yt interfaceC0695Yt) {
        if (!(!AbstractC1753n50.R0(str))) {
            throw new IllegalArgumentException("Registered key is empty or blank".toString());
        }
        LinkedHashMap linkedHashMap = this.c;
        Object arrayList = linkedHashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(str, arrayList);
        }
        ((List) arrayList).add(interfaceC0695Yt);
        return new G8(this, str, interfaceC0695Yt, 17);
    }

    @Override // a.VX
    public final boolean b(Object obj) {
        return ((Boolean) this.f1340a.invoke(obj)).booleanValue();
    }

    @Override // a.VX
    public final Map c() {
        LinkedHashMap linkedHashMapS0 = AbstractC1224gG.s0(this.b);
        for (Map.Entry entry : this.c.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() == 1) {
                Object objInvoke = ((InterfaceC0695Yt) list.get(0)).invoke();
                if (objInvoke == null) {
                    continue;
                } else {
                    if (!b(objInvoke)) {
                        throw new IllegalStateException("item can't be saved".toString());
                    }
                    linkedHashMapS0.put(str, AbstractC0394Ne.h0(objInvoke));
                }
            } else {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    Object objInvoke2 = ((InterfaceC0695Yt) list.get(i)).invoke();
                    if (objInvoke2 != null && !b(objInvoke2)) {
                        throw new IllegalStateException("item can't be saved".toString());
                    }
                    arrayList.add(objInvoke2);
                }
                linkedHashMapS0.put(str, arrayList);
            }
        }
        return linkedHashMapS0;
    }

    @Override // a.VX
    public final Object d(String str) {
        LinkedHashMap linkedHashMap = this.b;
        List list = (List) linkedHashMap.remove(str);
        if (list == null || !(!list.isEmpty())) {
            return null;
        }
        if (list.size() > 1) {
            linkedHashMap.put(str, list.subList(1, list.size()));
        }
        return list.get(0);
    }
}
