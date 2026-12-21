package a;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Y7 implements CharSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1428a;
    public final List b;
    public final List c;
    public final List d;

    public Y7(String str, List list, List list2, List list3) {
        this.f1428a = str;
        this.b = list;
        this.c = list2;
        this.d = list3;
        if (list2 != null) {
            List listG1 = AbstractC0368Me.g1(list2, new Z4(5));
            int size = listG1.size();
            int i = -1;
            int i2 = 0;
            while (i2 < size) {
                X7 x7 = (X7) listG1.get(i2);
                if (x7.b < i) {
                    throw new IllegalArgumentException("ParagraphStyle should not overlap".toString());
                }
                int length = this.f1428a.length();
                int i3 = x7.c;
                if (i3 > length) {
                    throw new IllegalArgumentException(("ParagraphStyle range [" + x7.b + ", " + i3 + ") is out of boundary").toString());
                }
                i2++;
                i = i3;
            }
        }
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Y7 subSequence(int i, int i2) {
        if (i > i2) {
            throw new IllegalArgumentException(("start (" + i + ") should be less or equal to end (" + i2 + ')').toString());
        }
        String str = this.f1428a;
        if (i == 0 && i2 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i, i2);
        AbstractC0155Dy.t(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return new Y7(strSubstring, Z7.a(this.b, i, i2), Z7.a(this.c, i, i2), Z7.a(this.d, i, i2));
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.f1428a.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y7)) {
            return false;
        }
        Y7 y7 = (Y7) obj;
        return AbstractC0155Dy.n(this.f1428a, y7.f1428a) && AbstractC0155Dy.n(this.b, y7.b) && AbstractC0155Dy.n(this.c, y7.c) && AbstractC0155Dy.n(this.d, y7.d);
    }

    public final int hashCode() {
        int iHashCode = this.f1428a.hashCode() * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.c;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.d;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f1428a.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f1428a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Y7(ArrayList arrayList, String str, int i) {
        List list = (i & 2) != 0 ? C1186fp.f1835a : arrayList;
        this(str, list.isEmpty() ? null : list, null, null);
    }
}
