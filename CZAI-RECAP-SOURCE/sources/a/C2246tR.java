package a;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: renamed from: a.tR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2246tR implements InterfaceC2168sR, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f2557a;

    public C2246tR(List list) {
        this.f2557a = list;
    }

    @Override // a.InterfaceC2168sR
    public final boolean apply(Object obj) {
        int i = 0;
        while (true) {
            List list = this.f2557a;
            if (i >= list.size()) {
                return true;
            }
            if (!((InterfaceC2168sR) list.get(i)).apply(obj)) {
                return false;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2246tR) {
            return this.f2557a.equals(((C2246tR) obj).f2557a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2557a.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z = true;
        for (Object obj : this.f2557a) {
            if (!z) {
                sb.append(',');
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
