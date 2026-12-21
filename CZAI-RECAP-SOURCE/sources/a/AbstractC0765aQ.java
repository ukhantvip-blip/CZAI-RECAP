package a;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: a.aQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0765aQ implements Iterator, InterfaceC0156Dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final La0[] f1552a;
    public int b;
    public boolean c = true;

    public AbstractC0765aQ(Ka0 ka0, La0[] la0Arr) {
        this.f1552a = la0Arr;
        la0Arr[0].a(ka0.d, Integer.bitCount(ka0.f669a) * 2, 0);
        this.b = 0;
        a();
    }

    public final void a() {
        int i = this.b;
        La0[] la0Arr = this.f1552a;
        La0 la0 = la0Arr[i];
        if (la0.c < la0.b) {
            return;
        }
        while (-1 < i) {
            int iB = b(i);
            if (iB == -1) {
                La0 la1 = la0Arr[i];
                int i2 = la1.c;
                Object[] objArr = la1.f718a;
                if (i2 < objArr.length) {
                    int length = objArr.length;
                    la1.c = i2 + 1;
                    iB = b(i);
                }
            }
            if (iB != -1) {
                this.b = iB;
                return;
            }
            if (i > 0) {
                La0 la2 = la0Arr[i - 1];
                int i3 = la2.c;
                int length2 = la2.f718a.length;
                la2.c = i3 + 1;
            }
            la0Arr[i].a(Ka0.e.d, 0, 0);
            i--;
        }
        this.c = false;
    }

    public final int b(int i) {
        La0[] la0Arr = this.f1552a;
        La0 la0 = la0Arr[i];
        int i2 = la0.c;
        if (i2 < la0.b) {
            return i;
        }
        Object[] objArr = la0.f718a;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i2];
        AbstractC0155Dy.s(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        Ka0 ka0 = (Ka0) obj;
        if (i == 6) {
            La0 la1 = la0Arr[i + 1];
            Object[] objArr2 = ka0.d;
            la1.a(objArr2, objArr2.length, 0);
        } else {
            la0Arr[i + 1].a(ka0.d, Integer.bitCount(ka0.f669a) * 2, 0);
        }
        return b(i + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.c) {
            throw new NoSuchElementException();
        }
        Object next = this.f1552a[this.b].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
