package a;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: renamed from: a.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1430j0 extends AbstractCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1985a;
    public Collection b;
    public final AbstractC1430j0 c;
    public final Collection d;
    public final /* synthetic */ X e;

    public AbstractC1430j0(X x, Object obj, Collection collection, AbstractC1430j0 abstractC1430j0) {
        this.e = x;
        this.f1985a = obj;
        this.b = collection;
        this.c = abstractC1430j0;
        this.d = abstractC1430j0 == null ? null : abstractC1430j0.b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        f();
        boolean zIsEmpty = this.b.isEmpty();
        boolean zAdd = this.b.add(obj);
        if (zAdd) {
            this.e.f++;
            if (zIsEmpty) {
                e();
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.b.addAll(collection);
        if (zAddAll) {
            this.e.f += this.b.size() - size;
            if (size == 0) {
                e();
            }
        }
        return zAddAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.b.clear();
        this.e.f -= size;
        g();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        f();
        return this.b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        f();
        return this.b.containsAll(collection);
    }

    public final void e() {
        AbstractC1430j0 abstractC1430j0 = this.c;
        if (abstractC1430j0 != null) {
            abstractC1430j0.e();
        } else {
            this.e.e.put(this.f1985a, this.b);
        }
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        f();
        return this.b.equals(obj);
    }

    public final void f() {
        Collection collection;
        AbstractC1430j0 abstractC1430j0 = this.c;
        if (abstractC1430j0 != null) {
            abstractC1430j0.f();
            if (abstractC1430j0.b != this.d) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.b.isEmpty() || (collection = (Collection) this.e.e.get(this.f1985a)) == null) {
                return;
            }
            this.b = collection;
        }
    }

    public final void g() {
        AbstractC1430j0 abstractC1430j0 = this.c;
        if (abstractC1430j0 != null) {
            abstractC1430j0.g();
        } else if (this.b.isEmpty()) {
            this.e.e.remove(this.f1985a);
        }
    }

    @Override // java.util.Collection
    public final int hashCode() {
        f();
        return this.b.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        f();
        return new C0808b0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        f();
        boolean zRemove = this.b.remove(obj);
        if (zRemove) {
            this.e.f--;
            g();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.b.removeAll(collection);
        if (zRemoveAll) {
            this.e.f += this.b.size() - size;
            g();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.b.retainAll(collection);
        if (zRetainAll) {
            this.e.f += this.b.size() - size;
            g();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        f();
        return this.b.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        f();
        return this.b.toString();
    }
}
