package a;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class TO implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1166a;
    public final Object b;

    public TO(Object obj, Object obj2) {
        this.f1166a = obj;
        this.b = obj2;
    }

    public final Object a() {
        return this.f1166a;
    }

    public final Object b() {
        return this.b;
    }

    public final Object c() {
        return this.f1166a;
    }

    public final Object d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TO)) {
            return false;
        }
        TO to = (TO) obj;
        return AbstractC0155Dy.n(this.f1166a, to.f1166a) && AbstractC0155Dy.n(this.b, to.b);
    }

    public final int hashCode() {
        Object obj = this.f1166a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f1166a + ", " + this.b + ')';
    }
}
