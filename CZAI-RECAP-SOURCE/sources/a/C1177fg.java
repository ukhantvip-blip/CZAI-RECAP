package a;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: renamed from: a.fg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1177fg extends AbstractC2164sN implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparator f1827a;

    public C1177fg(U4 u4) {
        this.f1827a = u4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f1827a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1177fg) {
            return this.f1827a.equals(((C1177fg) obj).f1827a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1827a.hashCode();
    }

    public final String toString() {
        return this.f1827a.toString();
    }
}
