package a;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: a.pQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1934pQ extends W {
    public final C1778nQ c;
    public int d;
    public Ja0 e;
    public int f;

    public C1934pQ(C1778nQ c1778nQ, int i) {
        super(i, c1778nQ.e());
        this.c = c1778nQ;
        this.d = c1778nQ.l();
        this.f = -1;
        b();
    }

    public final void a() {
        if (this.d != this.c.l()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // a.W, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i = this.f1310a;
        C1778nQ c1778nQ = this.c;
        c1778nQ.add(i, obj);
        this.f1310a++;
        this.b = c1778nQ.e();
        this.d = c1778nQ.l();
        this.f = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void b() {
        C1778nQ c1778nQ = this.c;
        Object[] objArr = c1778nQ.f;
        if (objArr == null) {
            this.e = null;
            return;
        }
        int i = (c1778nQ.h - 1) & (-32);
        int i2 = this.f1310a;
        if (i2 > i) {
            i2 = i;
        }
        int i3 = (c1778nQ.d / 5) + 1;
        Ja0 ja0 = this.e;
        if (ja0 == null) {
            this.e = new Ja0(objArr, i2, i, i3);
            return;
        }
        ja0.f1310a = i2;
        ja0.b = i;
        ja0.c = i3;
        if (ja0.d.length < i3) {
            ja0.d = new Object[i3];
        }
        ja0.d[0] = objArr;
        ?? r6 = i2 == i ? 1 : 0;
        ja0.e = r6;
        ja0.b(i2 - r6, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f1310a;
        this.f = i;
        Ja0 ja0 = this.e;
        C1778nQ c1778nQ = this.c;
        if (ja0 == null) {
            Object[] objArr = c1778nQ.g;
            this.f1310a = i + 1;
            return objArr[i];
        }
        if (ja0.hasNext()) {
            this.f1310a++;
            return ja0.next();
        }
        Object[] objArr2 = c1778nQ.g;
        int i2 = this.f1310a;
        this.f1310a = i2 + 1;
        return objArr2[i2 - ja0.b];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f1310a;
        this.f = i - 1;
        Ja0 ja0 = this.e;
        C1778nQ c1778nQ = this.c;
        if (ja0 == null) {
            Object[] objArr = c1778nQ.g;
            int i2 = i - 1;
            this.f1310a = i2;
            return objArr[i2];
        }
        int i3 = ja0.b;
        if (i <= i3) {
            this.f1310a = i - 1;
            return ja0.previous();
        }
        Object[] objArr2 = c1778nQ.g;
        int i4 = i - 1;
        this.f1310a = i4;
        return objArr2[i4 - i3];
    }

    @Override // a.W, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i = this.f;
        if (i == -1) {
            throw new IllegalStateException();
        }
        C1778nQ c1778nQ = this.c;
        c1778nQ.g(i);
        int i2 = this.f;
        if (i2 < this.f1310a) {
            this.f1310a = i2;
        }
        this.b = c1778nQ.e();
        this.d = c1778nQ.l();
        this.f = -1;
        b();
    }

    @Override // a.W, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i = this.f;
        if (i == -1) {
            throw new IllegalStateException();
        }
        C1778nQ c1778nQ = this.c;
        c1778nQ.set(i, obj);
        this.d = c1778nQ.l();
        b();
    }
}
