package a;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: a.bg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0866bg implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1622a;
    public int b;
    public int c;
    public final /* synthetic */ C1099eg d;

    public AbstractC0866bg(C1099eg c1099eg) {
        this.d = c1099eg;
        this.f1622a = c1099eg.e;
        this.b = c1099eg.isEmpty() ? -1 : 0;
        this.c = -1;
    }

    public abstract Object a(int i);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C1099eg c1099eg = this.d;
        if (c1099eg.e != this.f1622a) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.b;
        this.c = i;
        Object objA = a(i);
        int i2 = this.b + 1;
        if (i2 >= c1099eg.f) {
            i2 = -1;
        }
        this.b = i2;
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        C1099eg c1099eg = this.d;
        int i = c1099eg.e;
        int i2 = this.f1622a;
        if (i != i2) {
            throw new ConcurrentModificationException();
        }
        int i3 = this.c;
        if (i3 < 0) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        this.f1622a = i2 + 32;
        c1099eg.remove(c1099eg.k()[i3]);
        this.b--;
        this.c = -1;
    }
}
