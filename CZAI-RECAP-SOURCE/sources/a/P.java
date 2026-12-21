package a;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class P implements Iterator, InterfaceC0156Dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f902a;
    public Object b;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f902a;
        if (i == 0) {
            this.f902a = 3;
            a();
            if (this.f902a != 1) {
                return false;
            }
        } else if (i != 1) {
            if (i == 2) {
                return false;
            }
            throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f902a;
        if (i == 1) {
            this.f902a = 0;
            return this.b;
        }
        if (i != 2) {
            this.f902a = 3;
            a();
            if (this.f902a == 1) {
                this.f902a = 0;
                return this.b;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
