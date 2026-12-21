package a;

/* JADX INFO: renamed from: a.aR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0766aR {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1553a;

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static String b(long j) {
        return "PointerId(value=" + j + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0766aR) {
            return this.f1553a == ((C0766aR) obj).f1553a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1553a);
    }

    public final String toString() {
        return b(this.f1553a);
    }
}
