package a;

/* JADX INFO: renamed from: a.in, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1417in implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1978a;

    public /* synthetic */ C1417in(float f) {
        this.f1978a = f;
    }

    public static final /* synthetic */ C1417in a(float f) {
        return new C1417in(f);
    }

    public static final boolean b(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    public static String c(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        return f + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.f1978a, ((C1417in) obj).f1978a);
    }

    public final /* synthetic */ float d() {
        return this.f1978a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1417in) {
            return Float.compare(this.f1978a, ((C1417in) obj).f1978a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1978a);
    }

    public final String toString() {
        return c(this.f1978a);
    }
}
