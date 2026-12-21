package a;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: a.cQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0922cQ extends AbstractC0765aQ {
    public final C0844bQ d;
    public Object e;
    public boolean f;
    public int g;

    public C0922cQ(C0844bQ c0844bQ, La0[] la0Arr) {
        super(c0844bQ.c, la0Arr);
        this.d = c0844bQ;
        this.g = c0844bQ.e;
    }

    public final void c(int i, Ka0 ka0, Object obj, int i2) {
        int i3 = i2 * 5;
        La0[] la0Arr = this.f1552a;
        if (i3 <= 30) {
            int iY = 1 << AbstractC0128Cx.y(i, i3);
            if (ka0.h(iY)) {
                la0Arr[i2].a(ka0.d, Integer.bitCount(ka0.f669a) * 2, ka0.f(iY));
                this.b = i2;
                return;
            } else {
                int iT = ka0.t(iY);
                Ka0 ka0S = ka0.s(iT);
                la0Arr[i2].a(ka0.d, Integer.bitCount(ka0.f669a) * 2, iT);
                c(i, ka0S, obj, i2 + 1);
                return;
            }
        }
        La0 la0 = la0Arr[i2];
        Object[] objArr = ka0.d;
        la0.a(objArr, objArr.length, 0);
        while (true) {
            La0 la1 = la0Arr[i2];
            if (AbstractC0155Dy.n(la1.f718a[la1.c], obj)) {
                this.b = i2;
                return;
            } else {
                la0Arr[i2].c += 2;
            }
        }
    }

    @Override // a.AbstractC0765aQ, java.util.Iterator
    public final Object next() {
        if (this.d.e != this.g) {
            throw new ConcurrentModificationException();
        }
        if (!this.c) {
            throw new NoSuchElementException();
        }
        La0 la0 = this.f1552a[this.b];
        this.e = la0.f718a[la0.c];
        this.f = true;
        return super.next();
    }

    @Override // a.AbstractC0765aQ, java.util.Iterator
    public final void remove() {
        if (!this.f) {
            throw new IllegalStateException();
        }
        boolean z = this.c;
        C0844bQ c0844bQ = this.d;
        if (!z) {
            Ua0.k(c0844bQ).remove(this.e);
        } else {
            if (!z) {
                throw new NoSuchElementException();
            }
            La0 la0 = this.f1552a[this.b];
            Object obj = la0.f718a[la0.c];
            Ua0.k(c0844bQ).remove(this.e);
            c(obj != null ? obj.hashCode() : 0, c0844bQ.c, obj, 0);
        }
        this.e = null;
        this.f = false;
        this.g = c0844bQ.e;
    }
}
