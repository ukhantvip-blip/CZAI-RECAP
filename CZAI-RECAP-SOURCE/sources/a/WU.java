package a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class WU extends AbstractC0386Mw {
    public static final WU e = new WU(new Object[0], 0);
    public final transient Object[] c;
    public final transient int d;

    public WU(Object[] objArr, int i) {
        this.c = objArr;
        this.d = i;
    }

    @Override // a.AbstractC0386Mw, a.AbstractC0231Gw
    public final int f(Object[] objArr, int i) {
        Object[] objArr2 = this.c;
        int i2 = this.d;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // a.AbstractC0231Gw
    public final Object[] g() {
        return this.c;
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC2127rx.q(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // a.AbstractC0231Gw
    public final int h() {
        return this.d;
    }

    @Override // a.AbstractC0231Gw
    public final int i() {
        return 0;
    }

    @Override // a.AbstractC0231Gw
    public final boolean j() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
