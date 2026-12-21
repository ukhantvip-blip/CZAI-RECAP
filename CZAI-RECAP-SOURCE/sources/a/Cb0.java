package a;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class Cb0 extends AbstractList implements DD, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DD f254a;

    public Cb0(DD dd) {
        this.f254a = dd;
    }

    @Override // a.DD
    public final DD b() {
        return this;
    }

    @Override // a.DD
    public final Object c(int i) {
        return this.f254a.c(i);
    }

    @Override // a.DD
    public final List d() {
        return this.f254a.d();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (String) this.f254a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new Bb0(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new Ab0(this, i);
    }

    @Override // a.DD
    public final void n(AbstractC0366Mc abstractC0366Mc) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f254a.size();
    }
}
