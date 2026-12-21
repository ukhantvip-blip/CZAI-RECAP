package a;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: a.nr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1810nr implements Iterator, InterfaceC0156Dz {
    public final Iterator b;
    public Object d;
    public final /* synthetic */ InterfaceC2132s00 e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2255a = 1;
    public int c = -1;

    public C1810nr(C1888or c1888or) {
        this.e = c1888or;
        this.b = c1888or.f2308a.iterator();
    }

    public void a() {
        Object next;
        C1888or c1888or;
        do {
            Iterator it = this.b;
            if (!it.hasNext()) {
                this.c = 0;
                return;
            } else {
                next = it.next();
                c1888or = (C1888or) this.e;
            }
        } while (((Boolean) c1888or.c.invoke(next)).booleanValue() != c1888or.b);
        this.d = next;
        this.c = 1;
    }

    public void b() {
        Iterator it = this.b;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((M60) this.e).c.invoke(next)).booleanValue()) {
                this.c = 1;
                this.d = next;
                return;
            }
        }
        this.c = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2255a) {
            case 0:
                if (this.c == -1) {
                    a();
                }
                return this.c == 1;
            default:
                if (this.c == -1) {
                    b();
                }
                return this.c == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2255a) {
            case 0:
                if (this.c == -1) {
                    a();
                }
                if (this.c == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.d;
                this.d = null;
                this.c = -1;
                return obj;
            default:
                if (this.c == -1) {
                    b();
                }
                if (this.c == 0) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.d;
                this.d = null;
                this.c = -1;
                return obj2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f2255a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C1810nr(M60 m60) {
        this.e = m60;
        this.b = m60.b.iterator();
    }
}
