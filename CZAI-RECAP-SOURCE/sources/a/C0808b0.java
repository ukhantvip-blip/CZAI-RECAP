package a;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: renamed from: a.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0808b0 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1577a = 0;
    public final Iterator b;
    public Object c;
    public final /* synthetic */ Object d;

    public C0808b0(AbstractC1430j0 abstractC1430j0) {
        this.d = abstractC1430j0;
        Collection collection = abstractC1430j0.b;
        this.c = collection;
        this.b = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public void a() {
        AbstractC1430j0 abstractC1430j0 = (AbstractC1430j0) this.d;
        abstractC1430j0.f();
        if (abstractC1430j0.b != ((Collection) this.c)) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1577a) {
            case 0:
                break;
            case 1:
                break;
            default:
                a();
                break;
        }
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1577a) {
            case 0:
                Map.Entry entry = (Map.Entry) this.b.next();
                this.c = (Collection) entry.getValue();
                return ((C0886c0) this.d).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) this.b.next();
                this.c = entry2;
                return entry2.getKey();
            default:
                a();
                return this.b.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1577a) {
            case 0:
                if (!(((Collection) this.c) != null)) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                this.b.remove();
                ((C0886c0) this.d).d.f -= ((Collection) this.c).size();
                ((Collection) this.c).clear();
                this.c = null;
                return;
            case 1:
                Map.Entry entry = (Map.Entry) this.c;
                if (!(entry != null)) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                Collection collection = (Collection) entry.getValue();
                this.b.remove();
                ((C0965d0) this.d).b.f -= collection.size();
                collection.clear();
                this.c = null;
                return;
            default:
                this.b.remove();
                AbstractC1430j0 abstractC1430j0 = (AbstractC1430j0) this.d;
                abstractC1430j0.e.f--;
                abstractC1430j0.g();
                return;
        }
    }

    public C0808b0(AbstractC1430j0 abstractC1430j0, ListIterator listIterator) {
        this.d = abstractC1430j0;
        this.c = abstractC1430j0.b;
        this.b = listIterator;
    }

    public C0808b0(C0965d0 c0965d0, Iterator it) {
        this.d = c0965d0;
        this.b = it;
    }

    public C0808b0(C0886c0 c0886c0) {
        this.d = c0886c0;
        this.b = c0886c0.c.entrySet().iterator();
    }
}
