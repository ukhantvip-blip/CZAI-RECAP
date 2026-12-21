package a;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class HJ extends AbstractC2164sN implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HJ f503a = new HJ();

    @Override // a.AbstractC2164sN
    public final AbstractC2164sN a() {
        return IW.f565a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }

    public final String toString() {
        return "Ordering.natural()";
    }
}
