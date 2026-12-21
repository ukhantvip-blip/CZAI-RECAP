package a;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class RW extends V implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f1051a;
    public final int b;
    public int c;
    public int d;

    public RW(Object[] objArr, int i) {
        this.f1051a = objArr;
        if (i < 0) {
            throw new IllegalArgumentException(LM.h(i, "ring buffer filled size should not be negative but it is ").toString());
        }
        if (i <= objArr.length) {
            this.b = objArr.length;
            this.d = i;
        } else {
            StringBuilder sbM = AbstractC0329Kq.m(i, "ring buffer filled size: ", " cannot be larger than the buffer size: ");
            sbM.append(objArr.length);
            throw new IllegalArgumentException(sbM.toString().toString());
        }
    }

    public final void e(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(LM.h(i, "n shouldn't be negative but it is ").toString());
        }
        if (i > size()) {
            StringBuilder sbM = AbstractC0329Kq.m(i, "n shouldn't be greater than the buffer size: n = ", ", size = ");
            sbM.append(size());
            throw new IllegalArgumentException(sbM.toString().toString());
        }
        if (i > 0) {
            int i2 = this.c;
            int i3 = this.b;
            int i4 = (i2 + i) % i3;
            Object[] objArr = this.f1051a;
            if (i2 > i4) {
                AbstractC1060e9.E0(objArr, i2, i3, null);
                Arrays.fill(objArr, 0, i4, (Object) null);
            } else {
                AbstractC1060e9.E0(objArr, i2, i4, null);
            }
            this.c = i4;
            this.d = size() - i;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        Q q = V.Companion;
        int size = size();
        q.getClass();
        Q.a(i, size);
        return this.f1051a[(this.c + i) % this.b];
    }

    @Override // a.AbstractC1585l
    public final int getSize() {
        return this.d;
    }

    @Override // a.V, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new QW(this);
    }

    @Override // a.AbstractC1585l, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        AbstractC0155Dy.u(objArr, "array");
        if (objArr.length < size()) {
            objArr = Arrays.copyOf(objArr, size());
            AbstractC0155Dy.t(objArr, "copyOf(...)");
        }
        int size = size();
        int i = this.c;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            objArr2 = this.f1051a;
            if (i3 >= size || i >= this.b) {
                break;
            }
            objArr[i3] = objArr2[i];
            i3++;
            i++;
        }
        while (i3 < size) {
            objArr[i3] = objArr2[i2];
            i3++;
            i2++;
        }
        Ua0.X(objArr, size);
        return objArr;
    }

    @Override // a.AbstractC1585l, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
