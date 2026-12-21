package a;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: renamed from: a.Xw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0672Xw extends AbstractC0231Gw implements Set {
    public static final /* synthetic */ int c = 0;
    public transient AbstractC0386Mw b;

    public static int m(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            if (iMax < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static AbstractC0672Xw o(Object[] objArr, int i) {
        if (i == 0) {
            return C0927cV.k;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new C0970d20(obj);
        }
        int iM = m(i);
        Object[] objArr2 = new Object[iM];
        int i2 = iM - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                throw new NullPointerException(LM.h(i5, "at index "));
            }
            int iHashCode = obj2.hashCode();
            int iG0 = Cf0.g0(iHashCode);
            while (true) {
                int i6 = iG0 & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iG0++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new C0970d20(obj4);
        }
        if (m(i4) < iM / 2) {
            return o(objArr, i4);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new C0927cV(i3, i2, i4, objArr, objArr2);
    }

    public static AbstractC0672Xw p(Collection collection) {
        if ((collection instanceof AbstractC0672Xw) && !(collection instanceof SortedSet)) {
            AbstractC0672Xw abstractC0672Xw = (AbstractC0672Xw) collection;
            if (!abstractC0672Xw.j()) {
                return abstractC0672Xw;
            }
        }
        Object[] array = collection.toArray();
        return o(array, array.length);
    }

    @Override // a.AbstractC0231Gw
    public AbstractC0386Mw e() {
        AbstractC0386Mw abstractC0386Mw = this.b;
        if (abstractC0386Mw != null) {
            return abstractC0386Mw;
        }
        AbstractC0386Mw abstractC0386MwQ = q();
        this.b = abstractC0386MwQ;
        return abstractC0386MwQ;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC0672Xw) && (this instanceof C0927cV)) {
            AbstractC0672Xw abstractC0672Xw = (AbstractC0672Xw) obj;
            abstractC0672Xw.getClass();
            if ((abstractC0672Xw instanceof C0927cV) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        return AbstractC2127rx.D(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return AbstractC2127rx.V(this);
    }

    public AbstractC0386Mw q() {
        Object[] array = toArray(AbstractC0231Gw.f484a);
        C2746zs c2746zs = AbstractC0386Mw.b;
        return AbstractC0386Mw.m(array, array.length);
    }
}
