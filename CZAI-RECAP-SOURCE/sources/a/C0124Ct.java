package a;

/* JADX INFO: renamed from: a.Ct, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0124Ct {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f268a;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public static String b(int i) {
        if (a(i, 0)) {
            return "None";
        }
        if (a(i, 1)) {
            return "All";
        }
        if (a(i, 2)) {
            return "Weight";
        }
        return a(i, 3) ? "Style" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0124Ct) {
            return this.f268a == ((C0124Ct) obj).f268a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f268a);
    }

    public final String toString() {
        return b(this.f268a);
    }
}
