package a;

/* JADX INFO: renamed from: a.t70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2224t70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2540a;

    public /* synthetic */ C2224t70(int i) {
        this.f2540a = i;
    }

    public static final /* synthetic */ C2224t70 a(int i) {
        return new C2224t70(i);
    }

    public static final boolean b(int i, int i2) {
        return i == i2;
    }

    public static String c(int i) {
        if (b(i, 1)) {
            return "Left";
        }
        if (b(i, 2)) {
            return "Right";
        }
        if (b(i, 3)) {
            return "Center";
        }
        if (b(i, 4)) {
            return "Justify";
        }
        if (b(i, 5)) {
            return "Start";
        }
        if (b(i, 6)) {
            return "End";
        }
        return b(i, Integer.MIN_VALUE) ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2224t70) {
            return this.f2540a == ((C2224t70) obj).f2540a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2540a);
    }

    public final String toString() {
        return c(this.f2540a);
    }
}
