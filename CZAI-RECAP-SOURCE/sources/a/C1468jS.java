package a;

import java.util.Objects;

/* JADX INFO: renamed from: a.jS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1468jS {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f2009a;
    public final Class b;

    public C1468jS(Class cls, Class cls2) {
        this.f2009a = cls;
        this.b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1468jS)) {
            return false;
        }
        C1468jS c1468jS = (C1468jS) obj;
        return c1468jS.f2009a.equals(this.f2009a) && c1468jS.b.equals(this.b);
    }

    public final int hashCode() {
        return Objects.hash(this.f2009a, this.b);
    }

    public final String toString() {
        return this.f2009a.getSimpleName() + " with primitive type: " + this.b.getSimpleName();
    }
}
