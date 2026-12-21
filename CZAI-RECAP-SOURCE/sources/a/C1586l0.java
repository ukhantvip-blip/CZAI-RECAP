package a;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: a.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1586l0 extends AbstractC1430j0 implements List {
    public final /* synthetic */ X f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1586l0(X x, Object obj, List list, AbstractC1430j0 abstractC1430j0) {
        super(x, obj, list, abstractC1430j0);
        this.f = x;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        f();
        boolean zIsEmpty = this.b.isEmpty();
        ((List) this.b).add(i, obj);
        this.f.f++;
        if (zIsEmpty) {
            e();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.b).addAll(i, collection);
        if (zAddAll) {
            this.f.f += this.b.size() - size;
            if (size == 0) {
                e();
            }
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object get(int i) {
        f();
        return ((List) this.b).get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        f();
        return ((List) this.b).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        f();
        return ((List) this.b).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        f();
        return new C1508k0(this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        f();
        Object objRemove = ((List) this.b).remove(i);
        this.f.f--;
        g();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        f();
        return ((List) this.b).set(i, obj);
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        f();
        List listSubList = ((List) this.b).subList(i, i2);
        AbstractC1430j0 abstractC1430j0 = this.c;
        if (abstractC1430j0 == null) {
            abstractC1430j0 = this;
        }
        X x = this.f;
        x.getClass();
        boolean z = listSubList instanceof RandomAccess;
        Object obj = this.f1985a;
        return z ? new C1198g0(x, obj, listSubList, abstractC1430j0) : new C1586l0(x, obj, listSubList, abstractC1430j0);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        f();
        return new C1508k0(this, i);
    }
}
