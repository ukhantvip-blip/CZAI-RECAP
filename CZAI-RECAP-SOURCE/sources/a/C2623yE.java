package a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: a.yE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2623yE extends CE {
    public static final Class c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    public static List d(int i, long j, Object obj) {
        List list;
        List list2 = (List) Sb0.c.i(j, obj);
        if (list2.isEmpty()) {
            List cd = list2 instanceof ED ? new CD(i) : new ArrayList(i);
            Sb0.s(j, obj, cd);
            return cd;
        }
        if (c.isAssignableFrom(list2.getClass())) {
            ArrayList arrayList = new ArrayList(list2.size() + i);
            arrayList.addAll(list2);
            Sb0.s(j, obj, arrayList);
            list = arrayList;
        } else {
            if (!(list2 instanceof Db0)) {
                return list2;
            }
            CD cd2 = new CD(list2.size() + i);
            cd2.addAll((Db0) list2);
            Sb0.s(j, obj, cd2);
            list = cd2;
        }
        return list;
    }

    @Override // a.CE
    public final void a(long j, Object obj) {
        Object objUnmodifiableList;
        List list = (List) Sb0.c.i(j, obj);
        if (list instanceof ED) {
            objUnmodifiableList = ((ED) list).b();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            } else {
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
        }
        Sb0.s(j, obj, objUnmodifiableList);
    }

    @Override // a.CE
    public final void b(long j, Object obj, Object obj2) {
        List list = (List) Sb0.c.i(j, obj2);
        List listD = d(list.size(), j, obj);
        int size = listD.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listD.addAll(list);
        }
        if (size > 0) {
            list = listD;
        }
        Sb0.s(j, obj, list);
    }

    @Override // a.CE
    public final List c(long j, Object obj) {
        return d(10, j, obj);
    }
}
