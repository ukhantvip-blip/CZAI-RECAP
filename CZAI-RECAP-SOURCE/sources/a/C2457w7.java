package a;

/* JADX INFO: renamed from: a.w7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2457w7 implements EH {
    public boolean b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2457w7) && this.b == ((C2457w7) obj).b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b);
    }

    public final String toString() {
        return "ChildData(isTarget=" + this.b + ')';
    }
}
