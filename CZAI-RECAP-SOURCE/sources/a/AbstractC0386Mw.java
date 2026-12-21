package a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: a.Mw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0386Mw extends AbstractC0231Gw implements List, RandomAccess {
    public static final C2746zs b = new C2746zs(0, WU.e);

    public static WU m(Object[] objArr, int i) {
        return i == 0 ? WU.e : new WU(objArr, i);
    }

    public static C0309Jw o() {
        return new C0309Jw(4);
    }

    public static AbstractC0386Mw p(Collection collection) {
        if (!(collection instanceof AbstractC0231Gw)) {
            Object[] array = collection.toArray();
            AbstractC2439vx.k(array, array.length);
            return m(array, array.length);
        }
        AbstractC0386Mw abstractC0386MwE = ((AbstractC0231Gw) collection).e();
        if (!abstractC0386MwE.j()) {
            return abstractC0386MwE;
        }
        Object[] array2 = abstractC0386MwE.toArray(AbstractC0231Gw.f484a);
        return m(array2, array2.length);
    }

    public static WU q(Object[] objArr) {
        if (objArr.length == 0) {
            return WU.e;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        AbstractC2439vx.k(objArr2, objArr2.length);
        return m(objArr2, objArr2.length);
    }

    public static WU s() {
        return WU.e;
    }

    public static WU t(Object obj) {
        Object[] objArr = {obj};
        AbstractC2439vx.k(objArr, 1);
        return m(objArr, 1);
    }

    public static WU u(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        AbstractC2439vx.k(objArr, 2);
        return m(objArr, 2);
    }

    public static WU v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        Object[] objArr = {obj, obj2, obj3, obj4, obj5};
        AbstractC2439vx.k(objArr, 5);
        return m(objArr, 5);
    }

    public static WU w(Iterable iterable, Comparator comparator) {
        Collection collection;
        comparator.getClass();
        if (iterable instanceof Collection) {
            collection = (Collection) iterable;
        } else {
            Iterator it = iterable.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            collection = arrayList;
        }
        Object[] array = collection.toArray();
        AbstractC2439vx.k(array, array.length);
        Arrays.sort(array, comparator);
        return m(array, array.length);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // a.AbstractC0231Gw, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // a.AbstractC0231Gw
    public final AbstractC0386Mw e() {
        return this;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i = 0; i < size; i++) {
                        if (AbstractC0128Cx.r(get(i), list.get(i))) {
                        }
                    }
                    return true;
                }
                Iterator it = iterator();
                Iterator it2 = list.iterator();
                while (it.hasNext()) {
                    if (it2.hasNext() && AbstractC0128Cx.r(it.next(), it2.next())) {
                    }
                }
                return !it2.hasNext();
            }
        }
        return false;
    }

    @Override // a.AbstractC0231Gw
    public int f(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~(get(i2).hashCode() + (i * 31)));
        }
        return i;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // a.AbstractC0231Gw, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // a.AbstractC0231Gw
    /* JADX INFO: renamed from: l */
    public final AbstractC2726zb0 iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final C2746zs listIterator(int i) {
        AbstractC2127rx.s(i, size());
        return isEmpty() ? b : new C2746zs(i, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public AbstractC0386Mw subList(int i, int i2) {
        AbstractC2127rx.t(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? WU.e : new C0335Kw(this, i, i3);
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }
}
