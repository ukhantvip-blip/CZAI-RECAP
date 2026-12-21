package a;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class Bb0 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f200a = 0;
    public final Iterator b;

    public Bb0(Cb0 cb0) {
        this.b = cb0.f254a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f200a) {
            case 0:
                break;
        }
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f200a) {
            case 0:
                break;
        }
        return (String) this.b.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f200a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public Bb0(Db0 db0) {
        this.b = db0.f306a.iterator();
    }
}
