package a;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class T90 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f1156a;

    public T90(Iterator it) {
        it.getClass();
        this.f1156a = it;
    }

    public abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1156a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f1156a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f1156a.remove();
    }
}
