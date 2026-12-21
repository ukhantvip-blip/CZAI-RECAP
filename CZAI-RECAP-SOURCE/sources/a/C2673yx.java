package a;

/* JADX INFO: renamed from: a.yx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2673yx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2866a;

    public final boolean equals(Object obj) {
        if (obj instanceof C2673yx) {
            return this.f2866a == ((C2673yx) obj).f2866a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2866a);
    }

    public final String toString() {
        int i = this.f2866a;
        if (i == 1) {
            return "Touch";
        }
        return i == 2 ? "Keyboard" : "Error";
    }
}
