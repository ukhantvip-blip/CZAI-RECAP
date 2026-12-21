package a;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public final class H00 extends G00 implements SortedSet {
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.f434a).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.f434a.iterator();
        it.getClass();
        InterfaceC2168sR interfaceC2168sR = this.b;
        interfaceC2168sR.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (interfaceC2168sR.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new H00(((SortedSet) this.f434a).headSet(obj), this.b);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSetHeadSet = (SortedSet) this.f434a;
        while (true) {
            Object objLast = sortedSetHeadSet.last();
            if (this.b.apply(objLast)) {
                return objLast;
            }
            sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new H00(((SortedSet) this.f434a).subSet(obj, obj2), this.b);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new H00(((SortedSet) this.f434a).tailSet(obj), this.b);
    }
}
