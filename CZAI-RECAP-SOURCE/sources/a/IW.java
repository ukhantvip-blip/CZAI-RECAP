package a;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class IW extends AbstractC2164sN implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final IW f565a = new IW();

    @Override // a.AbstractC2164sN
    public final AbstractC2164sN a() {
        return HJ.f503a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public final String toString() {
        return "Ordering.natural().reverse()";
    }
}
