package a;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: a.gc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1248gc extends W {
    public final /* synthetic */ int c = 1;
    public final Object d;

    public C1248gc(Object[] objArr, int i, int i2) {
        super(i, i2);
        this.d = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.c) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i = this.f1310a;
                this.f1310a = i + 1;
                return ((Object[]) this.d)[i];
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f1310a++;
                return this.d;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.c) {
            case 0:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                int i = this.f1310a - 1;
                this.f1310a = i;
                return ((Object[]) this.d)[i];
            default:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.f1310a--;
                return this.d;
        }
    }

    public C1248gc(Object obj, int i) {
        super(i, 1);
        this.d = obj;
    }
}
