package a;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: renamed from: a.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0886c0 extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient C0729a0 f1635a;
    public transient C1022dg b;
    public final transient Map c;
    public final /* synthetic */ X d;

    public C0886c0(X x, Map map) {
        this.d = x;
        this.c = map;
    }

    public final C0257Hw a(Map.Entry entry) {
        Object key = entry.getKey();
        Collection collection = (Collection) entry.getValue();
        X x = this.d;
        x.getClass();
        List list = (List) collection;
        return new C0257Hw(key, list instanceof RandomAccess ? new C1198g0(x, key, list, null) : new C1586l0(x, key, list, null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        X x = this.d;
        Map map = x.e;
        Map map2 = this.c;
        if (map2 == map) {
            x.clear();
            return;
        }
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Collection collection = (Collection) entry.getValue();
            a(entry);
            if (!(collection != null)) {
                throw new IllegalStateException("no calls to next() since the last call to remove()");
            }
            it.remove();
            x.f -= collection.size();
            collection.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.c;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C0729a0 c0729a0 = this.f1635a;
        if (c0729a0 != null) {
            return c0729a0;
        }
        C0729a0 c0729a1 = new C0729a0(this);
        this.f1635a = c0729a1;
        return c0729a1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.c.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.c;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        X x = this.d;
        x.getClass();
        List list = (List) collection;
        return list instanceof RandomAccess ? new C1198g0(x, obj, list, null) : new C1586l0(x, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        X x = this.d;
        Set set = x.b;
        if (set != null) {
            return set;
        }
        Set setJ = x.j();
        x.b = setJ;
        return setJ;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.c.remove(obj);
        if (collection == null) {
            return null;
        }
        X x = this.d;
        Collection collectionH = x.h();
        collectionH.addAll(collection);
        x.f -= collection.size();
        collection.clear();
        return collectionH;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.c.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.c.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C1022dg c1022dg = this.b;
        if (c1022dg != null) {
            return c1022dg;
        }
        C1022dg c1022dg2 = new C1022dg(this);
        this.b = c1022dg2;
        return c1022dg2;
    }
}
