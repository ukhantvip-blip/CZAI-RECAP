package a;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class Db0 extends AbstractList implements ED, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ED f306a;

    public Db0(ED ed) {
        this.f306a = ed;
    }

    @Override // a.ED
    public final ED b() {
        return this;
    }

    @Override // a.ED
    public final Object c(int i) {
        return this.f306a.c(i);
    }

    @Override // a.ED
    public final List d() {
        return this.f306a.d();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (String) this.f306a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new Bb0(this);
    }

    @Override // a.ED
    public final void k(C0341Lc c0341Lc) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new Ab0(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f306a.size();
    }
}
