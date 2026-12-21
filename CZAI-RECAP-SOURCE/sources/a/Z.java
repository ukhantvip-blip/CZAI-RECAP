package a;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class Z implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f1469a;
    public Object b = null;
    public Collection c = null;
    public Iterator d = EnumC0806az.f1576a;
    public final /* synthetic */ X e;
    public final /* synthetic */ int f;

    public Z(X x, int i) {
        this.f = i;
        this.e = x;
        this.f1469a = x.e.entrySet().iterator();
    }

    public final Object a(Object obj, Object obj2) {
        switch (this.f) {
            case 0:
                return obj2;
            default:
                return new C0257Hw(obj, obj2);
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1469a.hasNext() || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f1469a.next();
            this.b = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.c = collection;
            this.d = collection.iterator();
        }
        return a(this.b, this.d.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.d.remove();
        Collection collection = this.c;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f1469a.remove();
        }
        this.e.f--;
    }
}
