package a;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class X extends AbstractC1976q0 implements DE, Serializable {
    public final transient Map e;
    public transient int f;

    public X(Map map) {
        if (!map.isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.e = map;
    }

    @Override // a.InterfaceC1770nI
    public final Collection a() {
        Collection collection = this.f2366a;
        if (collection != null) {
            return collection;
        }
        Collection collectionI = i();
        this.f2366a = collectionI;
        return collectionI;
    }

    @Override // a.InterfaceC1770nI
    public final Map b() {
        Map map = this.d;
        if (map != null) {
            return map;
        }
        Map mapG = g();
        this.d = mapG;
        return mapG;
    }

    @Override // a.InterfaceC1770nI
    public final void clear() {
        Map map = this.e;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.f = 0;
    }

    @Override // a.AbstractC1976q0
    public final Iterator d() {
        return new Z(this, 1);
    }

    @Override // a.AbstractC1976q0
    public final Iterator f() {
        return new Z(this, 0);
    }

    public Map g() {
        return new C0886c0(this, this.e);
    }

    public abstract Collection h();

    public final Collection i() {
        return new C1898p0(this, 0);
    }

    public Set j() {
        return new C0965d0(this, this.e);
    }

    public final Collection k() {
        return new C1898p0(this, 1);
    }

    @Override // a.InterfaceC1770nI
    public final boolean put(Object obj, Object obj2) {
        Map map = this.e;
        Collection collection = (Collection) map.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f++;
            return true;
        }
        Collection collectionH = h();
        if (!collectionH.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f++;
        map.put(obj, collectionH);
        return true;
    }

    @Override // a.InterfaceC1770nI
    public final int size() {
        return this.f;
    }

    @Override // a.InterfaceC1770nI
    public final Collection values() {
        Collection collection = this.c;
        if (collection != null) {
            return collection;
        }
        Collection collectionK = k();
        this.c = collectionK;
        return collectionK;
    }

    @Override // a.InterfaceC1770nI
    public final List get(Object obj) {
        Collection collectionH = (Collection) this.e.get(obj);
        if (collectionH == null) {
            collectionH = h();
        }
        List list = (List) collectionH;
        return list instanceof RandomAccess ? new C1198g0(this, obj, list, null) : new C1586l0(this, obj, list, null);
    }
}
