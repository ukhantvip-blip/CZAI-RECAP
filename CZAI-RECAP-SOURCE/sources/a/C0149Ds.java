package a;

/* JADX INFO: renamed from: a.Ds, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0149Ds {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f319a;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public static String b(int i) {
        if (a(i, 1)) {
            return "Next";
        }
        if (a(i, 2)) {
            return "Previous";
        }
        if (a(i, 3)) {
            return "Left";
        }
        if (a(i, 4)) {
            return "Right";
        }
        if (a(i, 5)) {
            return "Up";
        }
        if (a(i, 6)) {
            return "Down";
        }
        if (a(i, 7)) {
            return "Enter";
        }
        return a(i, 8) ? "Exit" : "Invalid FocusDirection";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0149Ds) {
            return this.f319a == ((C0149Ds) obj).f319a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f319a);
    }

    public final String toString() {
        return b(this.f319a);
    }
}
