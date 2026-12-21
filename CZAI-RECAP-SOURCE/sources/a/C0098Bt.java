package a;

/* JADX INFO: renamed from: a.Bt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0098Bt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f215a;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0098Bt) {
            return this.f215a == ((C0098Bt) obj).f215a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f215a);
    }

    public final String toString() {
        int i = this.f215a;
        if (a(i, 0)) {
            return "Normal";
        }
        return a(i, 1) ? "Italic" : "Invalid";
    }
}
