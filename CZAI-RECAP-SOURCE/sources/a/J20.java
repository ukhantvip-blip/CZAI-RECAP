package a;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class J20 implements Iterator, InterfaceC0156Dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f588a = 0;
    public int b;
    public int c;
    public final Object d;

    public J20(int i, int i2, K20 k20) {
        this.c = i2;
        this.d = k20;
        this.b = i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f588a) {
            case 0:
                return this.b < this.c;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f588a) {
            case 0:
                if (!hasNext()) {
                    return null;
                }
                K20 k20 = (K20) this.d;
                Object[] objArr = k20.c;
                int i = this.b;
                this.b = i + 1;
                return objArr[k20.g(i)];
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f588a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public J20(H20 h20, AbstractC0566Tu abstractC0566Tu) {
        this.d = h20;
        this.b = h20.g;
    }
}
