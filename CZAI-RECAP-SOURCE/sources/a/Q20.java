package a;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class Q20 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f964a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ M20 d;

    public Q20(M20 m20) {
        this.d = m20;
    }

    public final Iterator a() {
        if (this.c == null) {
            this.c = this.d.c.entrySet().iterator();
        }
        return this.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f964a + 1;
        M20 m20 = this.d;
        if (i >= m20.b.size()) {
            return !m20.c.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.b = true;
        int i = this.f964a + 1;
        this.f964a = i;
        M20 m20 = this.d;
        return i < m20.b.size() ? (Map.Entry) m20.b.get(this.f964a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.b = false;
        int i = M20.g;
        M20 m20 = this.d;
        m20.b();
        if (this.f964a >= m20.b.size()) {
            a().remove();
            return;
        }
        int i2 = this.f964a;
        this.f964a = i2 - 1;
        m20.i(i2);
    }
}
