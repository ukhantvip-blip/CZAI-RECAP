package a;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: a.oQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1856oQ extends W {
    public final Object[] c;
    public final Ja0 d;

    public C1856oQ(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super(i, i2);
        this.c = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.d = new Ja0(objArr, i > i4 ? i4 : i, i4, i3);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Ja0 ja0 = this.d;
        if (ja0.hasNext()) {
            this.f1310a++;
            return ja0.next();
        }
        int i = this.f1310a;
        this.f1310a = i + 1;
        return this.c[i - ja0.b];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f1310a;
        Ja0 ja0 = this.d;
        int i2 = ja0.b;
        if (i <= i2) {
            this.f1310a = i - 1;
            return ja0.previous();
        }
        int i3 = i - 1;
        this.f1310a = i3;
        return this.c[i3 - i2];
    }
}
