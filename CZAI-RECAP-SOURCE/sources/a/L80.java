package a;

/* JADX INFO: loaded from: classes.dex */
public final class L80 {
    public static final L80 c = new L80(2, false);
    public static final L80 d = new L80(1, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f697a;
    public final boolean b;

    public L80(int i, boolean z) {
        this.f697a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L80)) {
            return false;
        }
        L80 l80 = (L80) obj;
        return this.f697a == l80.f697a && this.b == l80.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Integer.hashCode(this.f697a) * 31);
    }

    public final String toString() {
        if (equals(c)) {
            return "TextMotion.Static";
        }
        return equals(d) ? "TextMotion.Animated" : "Invalid";
    }
}
