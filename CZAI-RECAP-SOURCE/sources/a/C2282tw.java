package a;

/* JADX INFO: renamed from: a.tw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2282tw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2586a;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2282tw) {
            return this.f2586a == ((C2282tw) obj).f2586a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2586a);
    }

    public final String toString() {
        int i = this.f2586a;
        if (a(i, 0)) {
            return "Argb8888";
        }
        if (a(i, 1)) {
            return "Alpha8";
        }
        if (a(i, 2)) {
            return "Rgb565";
        }
        if (a(i, 3)) {
            return "F16";
        }
        return a(i, 4) ? "Gpu" : "Unknown";
    }
}
