package a;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class W implements ListIterator, InterfaceC0156Dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1310a;
    public int b;

    public W(int i, int i2) {
        this.f1310a = i;
        this.b = i2;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f1310a < this.b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f1310a > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f1310a;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f1310a - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
