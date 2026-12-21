package a;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: a.ge, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1252ge {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f1872a = new HashMap();
    public final Map b;

    public C1252ge(HashMap map) {
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            QD qd = (QD) entry.getValue();
            List arrayList = (List) this.f1872a.get(qd);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f1872a.put(qd, arrayList);
            }
            arrayList.add((C1330he) entry.getKey());
        }
    }

    public static void a(List list, ZD zd, QD qd, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C1330he c1330he = (C1330he) list.get(size);
                c1330he.getClass();
                try {
                    int i = c1330he.f1920a;
                    Method method = c1330he.b;
                    if (i == 0) {
                        method.invoke(obj, null);
                    } else if (i == 1) {
                        method.invoke(obj, zd);
                    } else if (i == 2) {
                        method.invoke(obj, zd, qd);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException("Failed to call observer method", e2.getCause());
                }
            }
        }
    }
}
