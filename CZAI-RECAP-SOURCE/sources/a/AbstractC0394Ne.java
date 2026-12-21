package a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: a.Ne, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0394Ne extends Ua0 {
    public static ArrayList h0(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new T8(objArr, true));
    }

    public static int i0(ArrayList arrayList, Comparable comparable) {
        int size = arrayList.size();
        AbstractC0155Dy.u(arrayList, "<this>");
        int size2 = arrayList.size();
        int i = 0;
        if (size < 0) {
            throw new IllegalArgumentException(AbstractC0329Kq.g("fromIndex (", 0, ") is greater than toIndex (", size, ")."));
        }
        if (size > size2) {
            throw new IndexOutOfBoundsException(AbstractC0329Kq.g("toIndex (", size, ") is greater than size (", size2, ")."));
        }
        int i2 = size - 1;
        while (i <= i2) {
            int i3 = (i + i2) >>> 1;
            int iQ = AbstractC1768nG.q((Comparable) arrayList.get(i3), comparable);
            if (iQ < 0) {
                i = i3 + 1;
            } else {
                if (iQ <= 0) {
                    return i3;
                }
                i2 = i3 - 1;
            }
        }
        return -(i + 1);
    }

    public static C1039dy j0(Collection collection) {
        AbstractC0155Dy.u(collection, "<this>");
        return new C1039dy(0, collection.size() - 1, 1);
    }

    public static int k0(List list) {
        AbstractC0155Dy.u(list, "<this>");
        return list.size() - 1;
    }

    public static List l0(Object... objArr) {
        AbstractC0155Dy.u(objArr, "elements");
        return objArr.length > 0 ? AbstractC1060e9.o0(objArr) : C1186fp.f1835a;
    }

    public static ArrayList m0(Object... objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static ArrayList n0(Object... objArr) {
        AbstractC0155Dy.u(objArr, "elements");
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new T8(objArr, true));
    }

    public static final List o0(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : Ua0.P(list.get(0));
        }
        return C1186fp.f1835a;
    }

    public static void p0() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void q0() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
