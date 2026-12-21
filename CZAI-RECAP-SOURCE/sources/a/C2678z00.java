package a;

import java.util.Objects;

/* JADX INFO: renamed from: a.z00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2678z00 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f2869a;
    public final Class b;

    public C2678z00(Class cls, Class cls2) {
        this.f2869a = cls;
        this.b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2678z00)) {
            return false;
        }
        C2678z00 c2678z00 = (C2678z00) obj;
        return c2678z00.f2869a.equals(this.f2869a) && c2678z00.b.equals(this.b);
    }

    public final int hashCode() {
        return Objects.hash(this.f2869a, this.b);
    }

    public final String toString() {
        return this.f2869a.getSimpleName() + " with serialization type: " + this.b.getSimpleName();
    }
}
