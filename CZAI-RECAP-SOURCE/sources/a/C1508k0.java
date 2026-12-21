package a;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: a.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1508k0 extends C0808b0 implements ListIterator {
    public final /* synthetic */ C1586l0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1508k0(C1586l0 c1586l0) {
        super(c1586l0);
        this.e = c1586l0;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        C1586l0 c1586l0 = this.e;
        boolean zIsEmpty = c1586l0.isEmpty();
        b().add(obj);
        c1586l0.f.f++;
        if (zIsEmpty) {
            c1586l0.e();
        }
    }

    public final ListIterator b() {
        a();
        return (ListIterator) this.b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return b().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return b().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1508k0(C1586l0 c1586l0, int i) {
        super(c1586l0, ((List) c1586l0.b).listIterator(i));
        this.e = c1586l0;
    }
}
