package a;

/* JADX INFO: renamed from: a.Zv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0723Zv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1521a;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public static String b(int i) {
        if (a(i, 1)) {
            return "Hyphens.None";
        }
        if (a(i, 2)) {
            return "Hyphens.Auto";
        }
        return a(i, Integer.MIN_VALUE) ? "Hyphens.Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0723Zv) {
            return this.f1521a == ((C0723Zv) obj).f1521a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1521a);
    }

    public final String toString() {
        return b(this.f1521a);
    }
}
