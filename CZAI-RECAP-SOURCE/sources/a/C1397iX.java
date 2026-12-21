package a;

/* JADX INFO: renamed from: a.iX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1397iX {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1963a;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1397iX) {
            return this.f1963a == ((C1397iX) obj).f1963a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1963a);
    }

    public final String toString() {
        int i = this.f1963a;
        if (a(i, 0)) {
            return "Button";
        }
        if (a(i, 1)) {
            return "Checkbox";
        }
        if (a(i, 2)) {
            return "Switch";
        }
        if (a(i, 3)) {
            return "RadioButton";
        }
        if (a(i, 4)) {
            return "Tab";
        }
        if (a(i, 5)) {
            return "Image";
        }
        return a(i, 6) ? "DropdownList" : "Unknown";
    }
}
