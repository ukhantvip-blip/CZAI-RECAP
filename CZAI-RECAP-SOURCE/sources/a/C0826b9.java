package a;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: a.b9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0826b9 implements Collection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0904c9 f1592a;

    public C0826b9(C0904c9 c0904c9) {
        this.f1592a = c0904c9;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f1592a.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f1592a.a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f1592a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new Y8(this.f1592a, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        C0904c9 c0904c9 = this.f1592a;
        int iA = c0904c9.a(obj);
        if (iA < 0) {
            return false;
        }
        c0904c9.g(iA);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        C0904c9 c0904c9 = this.f1592a;
        int i = c0904c9.c;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (collection.contains(c0904c9.j(i2))) {
                c0904c9.g(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        C0904c9 c0904c9 = this.f1592a;
        int i = c0904c9.c;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (!collection.contains(c0904c9.j(i2))) {
                c0904c9.g(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f1592a.c;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        C0904c9 c0904c9 = this.f1592a;
        int i = c0904c9.c;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = c0904c9.j(i2);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C0904c9 c0904c9 = this.f1592a;
        int i = c0904c9.c;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = c0904c9.j(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }
}
