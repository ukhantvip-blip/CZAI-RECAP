package a;

import java.util.Iterator;

/* JADX INFO: renamed from: a.io, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1418io implements Iterator, InterfaceC0156Dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1979a = 0;
    public final Iterator b;
    public int c;

    public C1418io(Iterator it) {
        AbstractC0155Dy.u(it, "iterator");
        this.b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        switch (this.f1979a) {
            case 0:
                break;
            default:
                return this.b.hasNext();
        }
        while (true) {
            int i = this.c;
            it = this.b;
            if (i <= 0 || !it.hasNext()) {
                break;
            }
            it.next();
            this.c--;
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it;
        switch (this.f1979a) {
            case 0:
                break;
            default:
                int i = this.c;
                this.c = i + 1;
                if (i >= 0) {
                    return new C1272gx(i, this.b.next());
                }
                AbstractC0394Ne.q0();
                throw null;
        }
        while (true) {
            int i2 = this.c;
            it = this.b;
            if (i2 <= 0 || !it.hasNext()) {
                break;
            }
            it.next();
            this.c--;
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1979a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C1418io(C1495jo c1495jo) {
        this.b = c1495jo.f2032a.iterator();
        this.c = c1495jo.b;
    }
}
