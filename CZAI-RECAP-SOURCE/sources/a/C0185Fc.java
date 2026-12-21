package a;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: a.Fc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0185Fc implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f413a = 1;
    public int b = 0;
    public final int c;
    public final /* synthetic */ Object d;

    public C0185Fc(C0341Lc c0341Lc) {
        this.d = c0341Lc;
        this.c = c0341Lc.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f413a) {
            case 0:
                return this.b < this.c;
            default:
                return this.b < this.c;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f413a) {
            case 0:
                int i = this.b;
                if (i >= this.c) {
                    throw new NoSuchElementException();
                }
                this.b = i + 1;
                return Byte.valueOf(((AbstractC0366Mc) this.d).i(i));
            default:
                int i2 = this.b;
                if (i2 >= this.c) {
                    throw new NoSuchElementException();
                }
                this.b = i2 + 1;
                return Byte.valueOf(((C0341Lc) this.d).j(i2));
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f413a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public C0185Fc(AbstractC0366Mc abstractC0366Mc) {
        this.d = abstractC0366Mc;
        this.c = abstractC0366Mc.size();
    }
}
