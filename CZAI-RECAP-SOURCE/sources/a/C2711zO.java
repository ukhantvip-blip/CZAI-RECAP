package a;

/* JADX INFO: renamed from: a.zO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2711zO {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2892a = 1;

    public final boolean equals(Object obj) {
        if (obj instanceof C2711zO) {
            return this.f2892a == ((C2711zO) obj).f2892a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2892a);
    }
}
