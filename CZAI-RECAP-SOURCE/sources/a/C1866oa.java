package a;

/* JADX INFO: renamed from: a.oa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1866oa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2292a;

    public final boolean equals(Object obj) {
        if (obj instanceof C1866oa) {
            return Float.compare(this.f2292a, ((C1866oa) obj).f2292a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2292a);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.f2292a + ')';
    }
}
