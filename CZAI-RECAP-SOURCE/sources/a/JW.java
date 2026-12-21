package a;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class JW extends AbstractC2164sN implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2164sN f615a;

    public JW(AbstractC2164sN abstractC2164sN) {
        abstractC2164sN.getClass();
        this.f615a = abstractC2164sN;
    }

    @Override // a.AbstractC2164sN
    public final AbstractC2164sN a() {
        return this.f615a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f615a.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof JW) {
            return this.f615a.equals(((JW) obj).f615a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f615a.hashCode();
    }

    public final String toString() {
        return this.f615a + ".reverse()";
    }
}
