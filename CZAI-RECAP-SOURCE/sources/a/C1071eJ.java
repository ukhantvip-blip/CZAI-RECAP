package a;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: a.eJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1071eJ implements ListIterator, InterfaceC0156Dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f1760a;
    public int b;

    public C1071eJ(List list, int i) {
        this.f1760a = list;
        this.b = i;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.f1760a.add(this.b, obj);
        this.b++;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.f1760a.size();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.b > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.b;
        this.b = i + 1;
        return this.f1760a.get(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.b - 1;
        this.b = i;
        return this.f1760a.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.b - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i = this.b - 1;
        this.b = i;
        this.f1760a.remove(i);
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.f1760a.set(this.b, obj);
    }
}
