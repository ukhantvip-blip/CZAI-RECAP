package a;

/* JADX INFO: renamed from: a.cV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0927cV extends AbstractC0672Xw {
    public static final Object[] j;
    public static final C0927cV k;
    public final transient Object[] d;
    public final transient int e;
    public final transient Object[] f;
    public final transient int g;
    public final transient int h;

    static {
        Object[] objArr = new Object[0];
        j = objArr;
        k = new C0927cV(0, 0, 0, objArr, objArr);
    }

    public C0927cV(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.d = objArr;
        this.e = i;
        this.f = objArr2;
        this.g = i2;
        this.h = i3;
    }

    @Override // a.AbstractC0231Gw, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f;
            if (objArr.length != 0) {
                int iH0 = Cf0.h0(obj);
                while (true) {
                    int i = iH0 & this.g;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iH0 = i + 1;
                }
            }
        }
        return false;
    }

    @Override // a.AbstractC0231Gw
    public final int f(Object[] objArr, int i) {
        Object[] objArr2 = this.d;
        int i2 = this.h;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // a.AbstractC0231Gw
    public final Object[] g() {
        return this.d;
    }

    @Override // a.AbstractC0231Gw
    public final int h() {
        return this.h;
    }

    @Override // a.AbstractC0672Xw, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.e;
    }

    @Override // a.AbstractC0231Gw
    public final int i() {
        return 0;
    }

    @Override // a.AbstractC0231Gw
    public final boolean j() {
        return false;
    }

    @Override // a.AbstractC0231Gw
    /* JADX INFO: renamed from: l */
    public final AbstractC2726zb0 iterator() {
        return e().listIterator(0);
    }

    @Override // a.AbstractC0672Xw
    public final AbstractC0386Mw q() {
        return AbstractC0386Mw.m(this.d, this.h);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
