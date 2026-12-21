package a;

/* JADX INFO: renamed from: a.jR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1467jR {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2008a;

    public final boolean equals(Object obj) {
        if (obj instanceof C1467jR) {
            return this.f2008a == ((C1467jR) obj).f2008a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2008a);
    }

    public final String toString() {
        return "PointerKeyboardModifiers(packedValue=" + this.f2008a + ')';
    }
}
