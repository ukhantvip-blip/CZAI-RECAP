package a;

import androidx.media3.common.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: a.gG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1224gG extends AbstractC2205sx {
    public static Object i0(Object obj, Map map) {
        AbstractC0155Dy.u(map, "<this>");
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static int j0(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        return i < 1073741824 ? (int) ((i / 0.75f) + 1.0f) : Log.LOG_LEVEL_OFF;
    }

    public static Map k0(TO to) {
        AbstractC0155Dy.u(to, "pair");
        Map mapSingletonMap = Collections.singletonMap(to.f1166a, to.b);
        AbstractC0155Dy.t(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    public static Map l0(TO... toArr) {
        if (toArr.length <= 0) {
            return C1264gp.f1877a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(j0(toArr.length));
        p0(linkedHashMap, toArr);
        return linkedHashMap;
    }

    public static LinkedHashMap m0(TO... toArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(j0(toArr.length));
        p0(linkedHashMap, toArr);
        return linkedHashMap;
    }

    public static LinkedHashMap n0(Map map, Map map2) {
        AbstractC0155Dy.u(map, "<this>");
        AbstractC0155Dy.u(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static Map o0(Map map, TO to) {
        AbstractC0155Dy.u(map, "<this>");
        if (map.isEmpty()) {
            return k0(to);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(to.f1166a, to.b);
        return linkedHashMap;
    }

    public static final void p0(HashMap map, TO[] toArr) {
        for (TO to : toArr) {
            map.put(to.f1166a, to.b);
        }
    }

    public static Map q0(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return C1264gp.f1877a;
        }
        if (size == 1) {
            return k0((TO) arrayList.get(0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(j0(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            TO to = (TO) it.next();
            linkedHashMap.put(to.f1166a, to.b);
        }
        return linkedHashMap;
    }

    public static Map r0(Map map) {
        AbstractC0155Dy.u(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? s0(map) : t0(map);
        }
        return C1264gp.f1877a;
    }

    public static LinkedHashMap s0(Map map) {
        AbstractC0155Dy.u(map, "<this>");
        return new LinkedHashMap(map);
    }

    public static final Map t0(Map map) {
        AbstractC0155Dy.u(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        AbstractC0155Dy.t(mapSingletonMap, "with(...)");
        return mapSingletonMap;
    }
}
