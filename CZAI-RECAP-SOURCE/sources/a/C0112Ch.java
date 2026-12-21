package a;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: a.Ch, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0112Ch extends AbstractC2164sN implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparator[] f260a;

    public C0112Ch(C0081Bc c0081Bc, C0081Bc c0081Bc2) {
        this.f260a = new Comparator[]{c0081Bc, c0081Bc2};
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = 0;
        while (true) {
            Comparator[] comparatorArr = this.f260a;
            if (i >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i].compare(obj, obj2);
            if (iCompare != 0) {
                return iCompare;
            }
            i++;
        }
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0112Ch) {
            return Arrays.equals(this.f260a, ((C0112Ch) obj).f260a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f260a);
    }

    public final String toString() {
        return AbstractC2146s70.m(new StringBuilder("Ordering.compound("), Arrays.toString(this.f260a), ")");
    }
}
