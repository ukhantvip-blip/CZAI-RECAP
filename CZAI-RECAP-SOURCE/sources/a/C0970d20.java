package a;

/* JADX INFO: renamed from: a.d20, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0970d20 extends AbstractC0672Xw {
    public final transient Object d;

    public C0970d20(Object obj) {
        obj.getClass();
        this.d = obj;
    }

    @Override // a.AbstractC0231Gw, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.d.equals(obj);
    }

    @Override // a.AbstractC0672Xw, a.AbstractC0231Gw
    public final AbstractC0386Mw e() {
        return AbstractC0386Mw.t(this.d);
    }

    @Override // a.AbstractC0231Gw
    public final int f(Object[] objArr, int i) {
        objArr[i] = this.d;
        return i + 1;
    }

    @Override // a.AbstractC0672Xw, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.d.hashCode();
    }

    @Override // a.AbstractC0231Gw
    public final boolean j() {
        return false;
    }

    @Override // a.AbstractC0231Gw
    /* JADX INFO: renamed from: l */
    public final AbstractC2726zb0 iterator() {
        C0884bz c0884bz = new C0884bz();
        c0884bz.f1633a = this.d;
        return c0884bz;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.d.toString() + ']';
    }
}
