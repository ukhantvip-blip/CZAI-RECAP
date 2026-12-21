package a;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: a.Xy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0674Xy extends AbstractC2726zb0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1415a;
    public Object b;
    public final /* synthetic */ int c;
    public final Iterator d;
    public final /* synthetic */ Object e;

    public C0674Xy() {
        this.f1415a = 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final Object a() {
        switch (this.c) {
            case 0:
                while (true) {
                    Iterator it = this.d;
                    if (!it.hasNext()) {
                        this.f1415a = 3;
                        return null;
                    }
                    Object next = it.next();
                    if (((InterfaceC2168sR) this.e).apply(next)) {
                        return next;
                    }
                }
                break;
            default:
                while (true) {
                    Iterator it2 = this.d;
                    if (!it2.hasNext()) {
                        this.f1415a = 3;
                        return null;
                    }
                    Object next2 = it2.next();
                    if (((F00) this.e).b.contains(next2)) {
                        return next2;
                    }
                }
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f1415a;
        if (i == 4) {
            throw new IllegalStateException();
        }
        int iC = J7.C(i);
        if (iC == 0) {
            return true;
        }
        if (iC == 2) {
            return false;
        }
        this.f1415a = 4;
        this.b = a();
        if (this.f1415a == 3) {
            return false;
        }
        this.f1415a = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f1415a = 2;
        Object obj = this.b;
        this.b = null;
        return obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0674Xy(Iterator it, InterfaceC2168sR interfaceC2168sR) {
        this();
        this.c = 0;
        this.d = it;
        this.e = interfaceC2168sR;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0674Xy(F00 f00) {
        this();
        this.c = 1;
        this.e = f00;
        this.d = f00.f374a.iterator();
    }
}
