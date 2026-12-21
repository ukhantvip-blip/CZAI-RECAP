package a;

/* JADX INFO: renamed from: a.Nu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0410Nu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f843a;

    public final boolean equals(Object obj) {
        if (obj instanceof C0410Nu) {
            return this.f843a == ((C0410Nu) obj).f843a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f843a);
    }

    public final String toString() {
        return "GridItemSpan(packedValue=" + this.f843a + ')';
    }
}
