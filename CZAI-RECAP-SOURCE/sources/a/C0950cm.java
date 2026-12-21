package a;

/* JADX INFO: renamed from: a.cm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0950cm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1683a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0950cm) && this.f1683a == ((C0950cm) obj).f1683a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1683a);
    }

    public final String toString() {
        return J7.m(new StringBuilder("DeltaCounter(count="), this.f1683a, ')');
    }
}
