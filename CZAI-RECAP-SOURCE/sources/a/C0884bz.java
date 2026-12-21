package a;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: a.bz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0884bz extends AbstractC2726zb0 {
    public static final Object b = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f1633a;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1633a != b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f1633a;
        Object obj2 = b;
        if (obj == obj2) {
            throw new NoSuchElementException();
        }
        this.f1633a = obj2;
        return obj;
    }
}
