package a;

/* JADX INFO: loaded from: classes.dex */
public final class S90 {
    public static final long b = AbstractC1194fx.c(0.5f, 0.5f);
    public static final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1093a;

    public /* synthetic */ S90(long j) {
        this.f1093a = j;
    }

    public static String a(long j) {
        return "TransformOrigin(packedValue=" + j + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof S90) {
            return this.f1093a == ((S90) obj).f1093a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1093a);
    }

    public final String toString() {
        return a(this.f1093a);
    }
}
