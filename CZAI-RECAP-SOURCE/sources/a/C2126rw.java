package a;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: a.rw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2126rw implements Set, InterfaceC0156Dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2468a;
    public Object[] b = new Object[16];

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        int iG;
        int i = this.f2468a;
        Object[] objArr = this.b;
        if (i > 0) {
            iG = g(obj);
            if (iG >= 0) {
                return false;
            }
        } else {
            iG = -1;
        }
        int i2 = -(iG + 1);
        if (i == objArr.length) {
            Object[] objArr2 = new Object[objArr.length * 2];
            AbstractC1060e9.r0(i2 + 1, i2, i, objArr, objArr2);
            AbstractC1060e9.w0(0, i2, 6, objArr, objArr2);
            this.b = objArr2;
        } else {
            AbstractC1060e9.r0(i2 + 1, i2, i, objArr, objArr);
        }
        this.b[i2] = obj;
        this.f2468a++;
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        Object[] objArr = this.b;
        AbstractC1060e9.E0(objArr, 0, objArr.length, null);
        this.f2468a = 0;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return obj != null && g(obj) >= 0;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void e(Collection collection) {
        Object[] objArr;
        int i;
        Object obj;
        if (collection.isEmpty()) {
            return;
        }
        if (!(collection instanceof C2126rw)) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                add(it.next());
            }
            return;
        }
        Object[] objArr2 = this.b;
        C2126rw c2126rw = (C2126rw) collection;
        Object[] objArr3 = c2126rw.b;
        int i2 = this.f2468a;
        int i3 = c2126rw.f2468a;
        int i4 = i2 + i3;
        boolean z = objArr2.length < i4;
        boolean z2 = i2 == 0 || System.identityHashCode(objArr2[i2 + (-1)]) < System.identityHashCode(objArr3[0]);
        if (!z && z2) {
            AbstractC1060e9.r0(i2, 0, i3, objArr3, objArr2);
            this.f2468a += i3;
            return;
        }
        if (z) {
            objArr = new Object[i2 > i3 ? i2 * 2 : i3 * 2];
        } else {
            objArr = objArr2;
        }
        int i5 = i2 - 1;
        int i6 = i3 - 1;
        int i7 = i4 - 1;
        while (true) {
            if (i5 < 0 && i6 < 0) {
                break;
            }
            if (i5 < 0) {
                i = i6 - 1;
                obj = objArr3[i6];
            } else if (i6 < 0) {
                i = i6;
                obj = objArr2[i5];
                i5--;
            } else {
                Object obj2 = objArr2[i5];
                Object obj3 = objArr3[i6];
                int iIdentityHashCode = System.identityHashCode(obj2);
                int iIdentityHashCode2 = System.identityHashCode(obj3);
                if (iIdentityHashCode > iIdentityHashCode2) {
                    i5--;
                } else {
                    if (iIdentityHashCode >= iIdentityHashCode2) {
                        if (obj2 == obj3) {
                            i5--;
                            i6--;
                        } else {
                            int i8 = i5 - 1;
                            while (true) {
                                if (i8 >= 0) {
                                    int i9 = i8 - 1;
                                    Object obj4 = objArr2[i8];
                                    if (System.identityHashCode(obj4) == iIdentityHashCode2) {
                                        if (obj3 == obj4) {
                                            i6--;
                                        } else {
                                            i8 = i9;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i = i6 - 1;
                    obj = obj3;
                }
                i = i6;
                obj = obj2;
            }
            objArr[i7] = obj;
            i6 = i;
            i7--;
        }
        if (i7 >= 0) {
            AbstractC1060e9.r0(0, i7 + 1, i4, objArr, objArr);
        }
        int i10 = i4 - (i7 + 1);
        Arrays.fill(objArr, i10, i4, (Object) null);
        this.b = objArr;
        this.f2468a = i10;
    }

    public final int g(Object obj) {
        int i = this.f2468a - 1;
        int iIdentityHashCode = System.identityHashCode(obj);
        Object[] objArr = this.b;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = (i2 + i) >>> 1;
            Object obj2 = objArr[i3];
            int iIdentityHashCode2 = System.identityHashCode(obj2);
            if (iIdentityHashCode2 < iIdentityHashCode) {
                i2 = i3 + 1;
            } else {
                if (iIdentityHashCode2 <= iIdentityHashCode) {
                    if (obj2 == obj) {
                        return i3;
                    }
                    Object[] objArr2 = this.b;
                    int i4 = this.f2468a;
                    for (int i5 = i3 - 1; -1 < i5; i5--) {
                        Object obj3 = objArr2[i5];
                        if (obj3 == obj) {
                            return i5;
                        }
                        if (System.identityHashCode(obj3) != iIdentityHashCode) {
                            break;
                        }
                    }
                    for (int i6 = i3 + 1; i6 < i4; i6++) {
                        Object obj4 = objArr2[i6];
                        if (obj4 == obj) {
                            return i6;
                        }
                        if (System.identityHashCode(obj4) != iIdentityHashCode) {
                            return -(i6 + 1);
                        }
                    }
                    return -(i4 + 1);
                }
                i = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public final boolean i() {
        return this.f2468a > 0;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f2468a == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new S(this, 2);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        if (obj == null) {
            return false;
        }
        int iG = g(obj);
        Object[] objArr = this.b;
        int i = this.f2468a;
        if (iG < 0) {
            return false;
        }
        int i2 = i - 1;
        if (iG < i2) {
            AbstractC1060e9.r0(iG, iG + 1, i, objArr, objArr);
        }
        objArr[i2] = null;
        this.f2468a--;
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f2468a;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return AbstractC0129Cy.T(this);
    }

    public final String toString() {
        return AbstractC0368Me.P0(this, null, "[", "]", C0403Nn.r, 25);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC0129Cy.U(this, objArr);
    }
}
