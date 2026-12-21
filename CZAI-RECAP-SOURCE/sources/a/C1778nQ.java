package a;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: renamed from: a.nQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1778nQ extends AbstractC2053r0 implements Collection, InterfaceC0182Ez {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC2287u0 f2234a;
    public Object[] b;
    public Object[] c;
    public int d;
    public C2119rp e = new C2119rp(18);
    public Object[] f;
    public Object[] g;
    public int h;

    public C1778nQ(AbstractC2287u0 abstractC2287u0, Object[] objArr, Object[] objArr2, int i) {
        this.f2234a = abstractC2287u0;
        this.b = objArr;
        this.c = objArr2;
        this.d = i;
        this.f = objArr;
        this.g = objArr2;
        this.h = abstractC2287u0.size();
    }

    public static void j(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    public final Object[] A(Object[] objArr, int i, Object[][] objArr2) {
        S sC = AbstractC0925cT.C(objArr2);
        int i2 = i >> 5;
        int i3 = this.d;
        Object[] objArrZ = i2 < (1 << i3) ? z(objArr, i, i3, sC) : s(objArr);
        while (sC.hasNext()) {
            this.d += 5;
            objArrZ = v(objArrZ);
            int i4 = this.d;
            z(objArrZ, 1 << i4, i4, sC);
        }
        return objArrZ;
    }

    public final void B(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.h;
        int i2 = i >> 5;
        int i3 = this.d;
        if (i2 > (1 << i3)) {
            this.f = C(this.d + 5, v(objArr), objArr2);
            this.g = objArr3;
            this.d += 5;
            this.h++;
            return;
        }
        if (objArr == null) {
            this.f = objArr2;
            this.g = objArr3;
            this.h = i + 1;
        } else {
            this.f = C(i3, objArr, objArr2);
            this.g = objArr3;
            this.h++;
        }
    }

    public final Object[] C(int i, Object[] objArr, Object[] objArr2) {
        int iC = AbstractC1405ic0.c(e() - 1, i);
        Object[] objArrS = s(objArr);
        if (i == 5) {
            objArrS[iC] = objArr2;
        } else {
            objArrS[iC] = C(i - 5, (Object[]) objArrS[iC], objArr2);
        }
        return objArrS;
    }

    public final int D(InterfaceC0721Zt interfaceC0721Zt, Object[] objArr, int i, int i2, C1044e1 c1044e1, ArrayList arrayList, ArrayList arrayList2) {
        if (q(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = c1044e1.f1738a;
        AbstractC0155Dy.s(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrU = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj2 = objArr[i3];
            if (!((Boolean) interfaceC0721Zt.invoke(obj2)).booleanValue()) {
                if (i2 == 32) {
                    objArrU = arrayList.isEmpty() ^ true ? (Object[]) arrayList.remove(arrayList.size() - 1) : u();
                    i2 = 0;
                }
                objArrU[i2] = obj2;
                i2++;
            }
        }
        c1044e1.f1738a = objArrU;
        if (objArr2 != objArrU) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    public final int E(InterfaceC0721Zt interfaceC0721Zt, Object[] objArr, int i, C1044e1 c1044e1) {
        Object[] objArrS = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) interfaceC0721Zt.invoke(obj)).booleanValue()) {
                if (!z) {
                    objArrS = s(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArrS[i2] = obj;
                i2++;
            }
        }
        c1044e1.f1738a = objArrS;
        return i2;
    }

    public final int F(InterfaceC0721Zt interfaceC0721Zt, int i, C1044e1 c1044e1) {
        int iE = E(interfaceC0721Zt, this.g, i, c1044e1);
        if (iE == i) {
            return i;
        }
        Object obj = c1044e1.f1738a;
        AbstractC0155Dy.s(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iE, i, (Object) null);
        this.g = objArr;
        this.h -= i - iE;
        return iE;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001a  */
    public final boolean G(InterfaceC0721Zt interfaceC0721Zt) {
        Object[] objArrZ;
        int i;
        int iM = M();
        Object[] objArrW = null;
        C1044e1 c1044e1 = new C1044e1(null);
        boolean z = false;
        if (this.f != null) {
            W wR = r(0);
            int i2 = 32;
            int iE = 32;
            while (iE == 32 && wR.hasNext()) {
                iE = E(interfaceC0721Zt, (Object[]) wR.next(), 32, c1044e1);
            }
            if (iE == 32) {
                int iF = F(interfaceC0721Zt, iM, c1044e1);
                if (iF == 0) {
                    y(this.f, this.h, this.d);
                }
                if (iF != iM) {
                    z = true;
                }
            } else {
                int i3 = (wR.f1310a - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iD = iE;
                while (wR.hasNext()) {
                    iD = D(interfaceC0721Zt, (Object[]) wR.next(), 32, iD, c1044e1, arrayList2, arrayList);
                    i3 = i3;
                    i2 = i2;
                }
                int i4 = i3;
                int iD2 = D(interfaceC0721Zt, this.g, iM, iD, c1044e1, arrayList2, arrayList);
                Object obj = c1044e1.f1738a;
                AbstractC0155Dy.s(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iD2, i2, (Object) null);
                if (arrayList.isEmpty()) {
                    objArrZ = this.f;
                    AbstractC0155Dy.r(objArrZ);
                } else {
                    objArrZ = z(this.f, i4, this.d, arrayList.iterator());
                }
                int size = i4 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    throw new IllegalArgumentException("invalid size".toString());
                }
                if (size == 0) {
                    this.d = 0;
                } else {
                    int i5 = size - 1;
                    while (true) {
                        i = this.d;
                        if ((i5 >> i) != 0) {
                            break;
                        }
                        this.d = i - 5;
                        Object[] objArr2 = objArrZ[0];
                        AbstractC0155Dy.s(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                        objArrZ = objArr2;
                    }
                    objArrW = w(objArrZ, i5, i);
                }
                this.f = objArrW;
                this.g = objArr;
                this.h = size + iD2;
                z = true;
            }
        } else if (F(interfaceC0721Zt, iM, c1044e1) != iM) {
            z = true;
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    public final Object[] H(Object[] objArr, int i, int i2, C1044e1 c1044e1) {
        int iC = AbstractC1405ic0.c(i2, i);
        if (i == 0) {
            Object obj = objArr[iC];
            Object[] objArrS = s(objArr);
            AbstractC1060e9.r0(iC, iC + 1, 32, objArr, objArrS);
            objArrS[31] = c1044e1.f1738a;
            c1044e1.f1738a = obj;
            return objArrS;
        }
        int iC2 = objArr[31] == null ? AbstractC1405ic0.c(J() - 1, i) : 31;
        Object[] objArrS2 = s(objArr);
        int i3 = i - 5;
        int i4 = iC + 1;
        if (i4 <= iC2) {
            while (true) {
                Object obj2 = objArrS2[iC2];
                AbstractC0155Dy.s(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrS2[iC2] = H((Object[]) obj2, i3, 0, c1044e1);
                if (iC2 == i4) {
                    break;
                }
                iC2--;
            }
        }
        Object obj3 = objArrS2[iC];
        AbstractC0155Dy.s(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrS2[iC] = H((Object[]) obj3, i3, i2, c1044e1);
        return objArrS2;
    }

    public final Object I(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.h - i;
        if (i4 == 1) {
            Object obj = this.g[0];
            y(objArr, i, i2);
            return obj;
        }
        Object[] objArr2 = this.g;
        Object obj2 = objArr2[i3];
        Object[] objArrS = s(objArr2);
        AbstractC1060e9.r0(i3, i3 + 1, i4, objArr2, objArrS);
        objArrS[i4 - 1] = null;
        this.f = objArr;
        this.g = objArrS;
        this.h = (i + i4) - 1;
        this.d = i2;
        return obj2;
    }

    public final int J() {
        int i = this.h;
        if (i <= 32) {
            return 0;
        }
        return (i - 1) & (-32);
    }

    public final Object[] K(Object[] objArr, int i, int i2, Object obj, C1044e1 c1044e1) {
        int iC = AbstractC1405ic0.c(i2, i);
        Object[] objArrS = s(objArr);
        if (i != 0) {
            Object obj2 = objArrS[iC];
            AbstractC0155Dy.s(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrS[iC] = K((Object[]) obj2, i - 5, i2, obj, c1044e1);
            return objArrS;
        }
        if (objArrS != objArr) {
            ((AbstractList) this).modCount++;
        }
        c1044e1.f1738a = objArrS[iC];
        objArrS[iC] = obj;
        return objArrS;
    }

    public final void L(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] objArrU;
        if (i3 < 1) {
            throw new IllegalArgumentException("requires at least one nullBuffer".toString());
        }
        Object[] objArrS = s(objArr);
        objArr2[0] = objArrS;
        int i4 = i & 31;
        int size = ((collection.size() + i) - 1) & 31;
        int i5 = (i2 - i4) + size;
        if (i5 < 32) {
            AbstractC1060e9.r0(size + 1, i4, i2, objArrS, objArr3);
        } else {
            int i6 = i5 - 31;
            if (i3 == 1) {
                objArrU = objArrS;
            } else {
                objArrU = u();
                i3--;
                objArr2[i3] = objArrU;
            }
            int i7 = i2 - i6;
            AbstractC1060e9.r0(0, i7, i2, objArrS, objArr3);
            AbstractC1060e9.r0(size + 1, i4, i7, objArrS, objArrU);
            objArr3 = objArrU;
        }
        Iterator it = collection.iterator();
        j(objArrS, i4, it);
        for (int i8 = 1; i8 < i3; i8++) {
            Object[] objArrU2 = u();
            j(objArrU2, 0, it);
            objArr2[i8] = objArrU2;
        }
        j(objArr3, 0, it);
    }

    public final int M() {
        int i = this.h;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        AbstractC1194fx.j(i, e());
        if (i == e()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iJ = J();
        if (i >= iJ) {
            p(i - iJ, obj, this.f);
            return;
        }
        C1044e1 c1044e1 = new C1044e1(null);
        Object[] objArr = this.f;
        AbstractC0155Dy.r(objArr);
        p(0, c1044e1.f1738a, o(objArr, this.d, i, obj, c1044e1));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Object[] objArrU;
        AbstractC1194fx.j(i, this.h);
        if (i == this.h) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.h - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.g;
            Object[] objArrS = s(objArr);
            AbstractC1060e9.r0(size2 + 1, i3, M(), objArr, objArrS);
            j(objArrS, i3, collection.iterator());
            this.g = objArrS;
            this.h = collection.size() + this.h;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iM = M();
        int size3 = collection.size() + this.h;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= J()) {
            objArrU = u();
            L(collection, i, this.g, iM, objArr2, size, objArrU);
        } else if (size3 > iM) {
            int i4 = size3 - iM;
            objArrU = t(this.g, i4);
            m(collection, i, i4, objArr2, size, objArrU);
        } else {
            Object[] objArr3 = this.g;
            objArrU = u();
            int i5 = iM - size3;
            AbstractC1060e9.r0(0, i5, iM, objArr3, objArrU);
            int i6 = 32 - i5;
            Object[] objArrT = t(this.g, i6);
            int i7 = size - 1;
            objArr2[i7] = objArrT;
            m(collection, i, i6, objArr2, i7, objArrT);
        }
        this.f = A(this.f, i2, objArr2);
        this.g = objArrU;
        this.h = collection.size() + this.h;
        return true;
    }

    @Override // a.AbstractC2053r0
    public final int e() {
        return this.h;
    }

    @Override // a.AbstractC2053r0
    public final Object g(int i) {
        AbstractC1194fx.i(i, e());
        ((AbstractList) this).modCount++;
        int iJ = J();
        if (i >= iJ) {
            return I(this.f, iJ, this.d, i - iJ);
        }
        C1044e1 c1044e1 = new C1044e1(this.g[0]);
        Object[] objArr = this.f;
        AbstractC0155Dy.r(objArr);
        I(H(objArr, this.d, i, c1044e1), iJ, this.d, 0);
        return c1044e1.f1738a;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        AbstractC1194fx.i(i, e());
        if (J() <= i) {
            objArr = this.g;
        } else {
            objArr = this.f;
            AbstractC0155Dy.r(objArr);
            for (int i2 = this.d; i2 > 0; i2 -= 5) {
                Object obj = objArr[AbstractC1405ic0.c(i, i2)];
                AbstractC0155Dy.s(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i & 31];
    }

    public final AbstractC2287u0 i() {
        AbstractC2287u0 c1700mQ;
        Object[] objArr = this.f;
        if (objArr == this.b && this.g == this.c) {
            c1700mQ = this.f2234a;
        } else {
            this.e = new C2119rp(18);
            this.b = objArr;
            Object[] objArr2 = this.g;
            this.c = objArr2;
            if (objArr != null) {
                AbstractC0155Dy.r(objArr);
                c1700mQ = new C1700mQ(objArr, this.g, e(), this.d);
            } else if (objArr2.length == 0) {
                c1700mQ = L20.b;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(this.g, e());
                AbstractC0155Dy.t(objArrCopyOf, "copyOf(this, newSize)");
                c1700mQ = new L20(objArrCopyOf);
            }
        }
        this.f2234a = c1700mQ;
        return c1700mQ;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final int l() {
        return ((AbstractList) this).modCount;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        AbstractC1194fx.j(i, e());
        return new C1934pQ(this, i);
    }

    public final void m(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.f == null) {
            throw new IllegalStateException("root is null".toString());
        }
        int i4 = i >> 5;
        W wR = r(J() >> 5);
        int i5 = i3;
        Object[] objArrT = objArr2;
        while (wR.f1310a - 1 != i4) {
            Object[] objArr3 = (Object[]) wR.previous();
            AbstractC1060e9.r0(0, 32 - i2, 32, objArr3, objArrT);
            objArrT = t(objArr3, i2);
            i5--;
            objArr[i5] = objArrT;
        }
        Object[] objArr4 = (Object[]) wR.previous();
        int iJ = i3 - (((J() >> 5) - 1) - i4);
        if (iJ < i3) {
            objArr2 = objArr[iJ];
            AbstractC0155Dy.r(objArr2);
        }
        L(collection, i, objArr4, 32, objArr, iJ, objArr2);
    }

    public final Object[] o(Object[] objArr, int i, int i2, Object obj, C1044e1 c1044e1) {
        Object obj2;
        int iC = AbstractC1405ic0.c(i2, i);
        if (i == 0) {
            c1044e1.f1738a = objArr[31];
            Object[] objArrS = s(objArr);
            AbstractC1060e9.r0(iC + 1, iC, 31, objArr, objArrS);
            objArrS[iC] = obj;
            return objArrS;
        }
        Object[] objArrS2 = s(objArr);
        int i3 = i - 5;
        Object obj3 = objArrS2[iC];
        AbstractC0155Dy.s(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrS2[iC] = o((Object[]) obj3, i3, i2, obj, c1044e1);
        while (true) {
            iC++;
            if (iC >= 32 || (obj2 = objArrS2[iC]) == null) {
                break;
            }
            objArrS2[iC] = o((Object[]) obj2, i3, 0, c1044e1.f1738a, c1044e1);
        }
        return objArrS2;
    }

    public final void p(int i, Object obj, Object[] objArr) {
        int iM = M();
        Object[] objArrS = s(this.g);
        if (iM >= 32) {
            Object[] objArr2 = this.g;
            Object obj2 = objArr2[31];
            AbstractC1060e9.r0(i + 1, i, 31, objArr2, objArrS);
            objArrS[i] = obj;
            B(objArr, objArrS, v(obj2));
            return;
        }
        AbstractC1060e9.r0(i + 1, i, iM, this.g, objArrS);
        objArrS[i] = obj;
        this.f = objArr;
        this.g = objArrS;
        this.h++;
    }

    public final boolean q(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.e;
    }

    public final W r(int i) {
        Object[] objArr = this.f;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root".toString());
        }
        int iJ = J() >> 5;
        AbstractC1194fx.j(i, iJ);
        int i2 = this.d;
        return i2 == 0 ? new C1248gc(objArr, i) : new Ja0(objArr, i, iJ, i2 / 5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return G(new C2209t0(1, collection));
    }

    public final Object[] s(Object[] objArr) {
        if (objArr == null) {
            return u();
        }
        if (q(objArr)) {
            return objArr;
        }
        Object[] objArrU = u();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        AbstractC1060e9.w0(0, length, 6, objArr, objArrU);
        return objArrU;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        AbstractC1194fx.i(i, e());
        if (J() > i) {
            C1044e1 c1044e1 = new C1044e1(null);
            Object[] objArr = this.f;
            AbstractC0155Dy.r(objArr);
            this.f = K(objArr, this.d, i, obj, c1044e1);
            return c1044e1.f1738a;
        }
        Object[] objArrS = s(this.g);
        if (objArrS != this.g) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = objArrS[i2];
        objArrS[i2] = obj;
        this.g = objArrS;
        return obj2;
    }

    public final Object[] t(Object[] objArr, int i) {
        if (q(objArr)) {
            AbstractC1060e9.r0(i, 0, 32 - i, objArr, objArr);
            return objArr;
        }
        Object[] objArrU = u();
        AbstractC1060e9.r0(i, 0, 32 - i, objArr, objArrU);
        return objArrU;
    }

    public final Object[] u() {
        Object[] objArr = new Object[33];
        objArr[32] = this.e;
        return objArr;
    }

    public final Object[] v(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.e;
        return objArr;
    }

    public final Object[] w(Object[] objArr, int i, int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("shift should be positive".toString());
        }
        if (i2 == 0) {
            return objArr;
        }
        int iC = AbstractC1405ic0.c(i, i2);
        Object obj = objArr[iC];
        AbstractC0155Dy.s(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objW = w((Object[]) obj, i, i2 - 5);
        if (iC < 31) {
            int i3 = iC + 1;
            if (objArr[i3] != null) {
                if (q(objArr)) {
                    Arrays.fill(objArr, i3, 32, (Object) null);
                }
                Object[] objArrU = u();
                AbstractC1060e9.r0(0, 0, i3, objArr, objArrU);
                objArr = objArrU;
            }
        }
        if (objW == objArr[iC]) {
            return objArr;
        }
        Object[] objArrS = s(objArr);
        objArrS[iC] = objW;
        return objArrS;
    }

    public final Object[] x(Object[] objArr, int i, int i2, C1044e1 c1044e1) {
        Object[] objArrX;
        int iC = AbstractC1405ic0.c(i2 - 1, i);
        if (i == 5) {
            c1044e1.f1738a = objArr[iC];
            objArrX = null;
        } else {
            Object obj = objArr[iC];
            AbstractC0155Dy.s(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrX = x((Object[]) obj, i - 5, i2, c1044e1);
        }
        if (objArrX == null && iC == 0) {
            return null;
        }
        Object[] objArrS = s(objArr);
        objArrS[iC] = objArrX;
        return objArrS;
    }

    public final void y(Object[] objArr, int i, int i2) {
        if (i2 == 0) {
            this.f = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.g = objArr;
            this.h = i;
            this.d = i2;
            return;
        }
        C1044e1 c1044e1 = new C1044e1(null);
        AbstractC0155Dy.r(objArr);
        Object[] objArrX = x(objArr, i2, i, c1044e1);
        AbstractC0155Dy.r(objArrX);
        Object obj = c1044e1.f1738a;
        AbstractC0155Dy.s(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.g = (Object[]) obj;
        this.h = i;
        if (objArrX[1] == null) {
            this.f = (Object[]) objArrX[0];
            this.d = i2 - 5;
        } else {
            this.f = objArrX;
            this.d = i2;
        }
    }

    public final Object[] z(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            throw new IllegalArgumentException("invalid buffersIterator".toString());
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("negative shift".toString());
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrS = s(objArr);
        int iC = AbstractC1405ic0.c(i, i2);
        int i3 = i2 - 5;
        objArrS[iC] = z((Object[]) objArrS[iC], i, i3, it);
        while (true) {
            iC++;
            if (iC >= 32 || !it.hasNext()) {
                break;
            }
            objArrS[iC] = z((Object[]) objArrS[iC], 0, i3, it);
        }
        return objArrS;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iM = M();
        if (iM < 32) {
            Object[] objArrS = s(this.g);
            objArrS[iM] = obj;
            this.g = objArrS;
            this.h = e() + 1;
        } else {
            B(this.f, this.g, v(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iM = M();
        Iterator it = collection.iterator();
        if (32 - iM >= collection.size()) {
            Object[] objArrS = s(this.g);
            j(objArrS, iM, it);
            this.g = objArrS;
            this.h = collection.size() + this.h;
        } else {
            int size = ((collection.size() + iM) - 1) / 32;
            Object[][] objArr = new Object[size][];
            Object[] objArrS2 = s(this.g);
            j(objArrS2, iM, it);
            objArr[0] = objArrS2;
            for (int i = 1; i < size; i++) {
                Object[] objArrU = u();
                j(objArrU, 0, it);
                objArr[i] = objArrU;
            }
            this.f = A(this.f, J(), objArr);
            Object[] objArrU2 = u();
            j(objArrU2, 0, it);
            this.g = objArrU2;
            this.h = collection.size() + this.h;
        }
        return true;
    }
}
