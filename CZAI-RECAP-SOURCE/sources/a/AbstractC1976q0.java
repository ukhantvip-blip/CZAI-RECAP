package a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: a.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1976q0 implements InterfaceC1770nI {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Collection f2366a;
    public transient Set b;
    public transient Collection c;
    public transient Map d;

    public boolean c(Object obj) {
        Iterator it = b().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public abstract Iterator d();

    public final void e(String str, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        get(str).addAll(arrayList);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC1770nI) {
            return b().equals(((InterfaceC1770nI) obj).b());
        }
        return false;
    }

    public abstract Iterator f();

    public final int hashCode() {
        return b().hashCode();
    }

    @Override // a.InterfaceC1770nI
    public boolean remove(Object obj, Object obj2) {
        Collection collection = (Collection) b().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public final String toString() {
        return b().toString();
    }
}
