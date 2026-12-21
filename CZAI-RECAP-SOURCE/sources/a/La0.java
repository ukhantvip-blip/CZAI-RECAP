package a;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class La0 implements Iterator, InterfaceC0156Dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f718a = Ka0.e.d;
    public int b;
    public int c;

    public final void a(Object[] objArr, int i, int i2) {
        this.f718a = objArr;
        this.b = i;
        this.c = i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c < this.b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
