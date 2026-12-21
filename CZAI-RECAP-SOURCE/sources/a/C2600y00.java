package a;

import java.util.Objects;

/* JADX INFO: renamed from: a.y00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2600y00 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f2815a;
    public final C0392Nc b;

    public C2600y00(Class cls, C0392Nc c0392Nc) {
        this.f2815a = cls;
        this.b = c0392Nc;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2600y00)) {
            return false;
        }
        C2600y00 c2600y00 = (C2600y00) obj;
        return c2600y00.f2815a.equals(this.f2815a) && c2600y00.b.equals(this.b);
    }

    public final int hashCode() {
        return Objects.hash(this.f2815a, this.b);
    }

    public final String toString() {
        return this.f2815a.getSimpleName() + ", object identifier: " + this.b;
    }
}
