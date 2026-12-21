package a;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: a.eQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1078eQ implements Iterator, InterfaceC0156Dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1763a = 0;
    public final Iterator b;

    public C1078eQ(C0844bQ c0844bQ) {
        La0[] la0Arr = new La0[8];
        for (int i = 0; i < 8; i++) {
            la0Arr[i] = new Na0(this);
        }
        this.b = new C0922cQ(c0844bQ, la0Arr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1763a) {
            case 0:
                return ((C0922cQ) this.b).c;
            default:
                return this.b.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1763a) {
            case 0:
                return (Map.Entry) ((C0922cQ) this.b).next();
            default:
                return (AbstractC2260tc0) this.b.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1763a) {
            case 0:
                ((C0922cQ) this.b).remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C1078eQ(C2104rc0 c2104rc0) {
        this.b = c2104rc0.k.iterator();
    }
}
