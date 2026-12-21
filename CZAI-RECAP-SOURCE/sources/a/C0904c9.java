package a;

import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: a.c9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0904c9 extends G10 implements Map {
    public X8 d;
    public Z8 e;
    public C0826b9 f;

    @Override // java.util.Map
    public final Set entrySet() {
        X8 x8 = this.d;
        if (x8 != null) {
            return x8;
        }
        X8 x9 = new X8(this, 0);
        this.d = x9;
        return x9;
    }

    public final boolean k(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Map
    public final Set keySet() {
        Z8 z8 = this.e;
        if (z8 != null) {
            return z8;
        }
        Z8 z9 = new Z8(this);
        this.e = z9;
        return z9;
    }

    public final boolean l(Collection collection) {
        int i = this.c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.c;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.c;
        int i = this.c;
        int[] iArr = this.f436a;
        if (iArr.length < size) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, size);
            AbstractC0155Dy.t(iArrCopyOf, "copyOf(this, newSize)");
            this.f436a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.b, size * 2);
            AbstractC0155Dy.t(objArrCopyOf, "copyOf(this, newSize)");
            this.b = objArrCopyOf;
        }
        if (this.c != i) {
            throw new ConcurrentModificationException();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C0826b9 c0826b9 = this.f;
        if (c0826b9 != null) {
            return c0826b9;
        }
        C0826b9 c0826b10 = new C0826b9(this);
        this.f = c0826b10;
        return c0826b10;
    }
}
