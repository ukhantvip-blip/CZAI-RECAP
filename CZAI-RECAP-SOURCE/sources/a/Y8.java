package a;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class Y8 implements Iterator, InterfaceC0156Dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1430a;
    public int b;
    public boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public Y8(int i) {
        this.f1430a = i;
    }

    public final Object a(int i) {
        switch (this.d) {
            case 0:
                return ((C0904c9) this.e).e(i);
            case 1:
                return ((C0904c9) this.e).j(i);
            default:
                return ((C0983d9) this.e).b[i];
        }
    }

    public final void b(int i) {
        switch (this.d) {
            case 0:
                ((C0904c9) this.e).g(i);
                break;
            case 1:
                ((C0904c9) this.e).g(i);
                break;
            default:
                ((C0983d9) this.e).e(i);
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.f1430a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objA = a(this.b);
        this.b++;
        this.c = true;
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.c) {
            throw new IllegalStateException("Call next() before removing an element.".toString());
        }
        int i = this.b - 1;
        this.b = i;
        b(i);
        this.f1430a--;
        this.c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Y8(C0983d9 c0983d9) {
        this(c0983d9.c);
        this.d = 2;
        this.e = c0983d9;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Y8(C0904c9 c0904c9, int i) {
        this(c0904c9.c);
        this.d = i;
        switch (i) {
            case 1:
                this.e = c0904c9;
                this(c0904c9.c);
                break;
            default:
                this.e = c0904c9;
                break;
        }
    }
}
