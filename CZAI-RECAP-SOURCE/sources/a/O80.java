package a;

/* JADX INFO: loaded from: classes.dex */
public final class O80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f859a;
    public final long b;

    public O80(long j, long j2) {
        this.f859a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O80)) {
            return false;
        }
        O80 o80 = (O80) obj;
        return C0576Ue.d(this.f859a, o80.f859a) && C0576Ue.d(this.b, o80.b);
    }

    public final int hashCode() {
        int i = C0576Ue.h;
        return Long.hashCode(this.b) + (Long.hashCode(this.f859a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionColors(selectionHandleColor=");
        LM.y(this.f859a, ", selectionBackgroundColor=", sb);
        sb.append((Object) C0576Ue.j(this.b));
        sb.append(')');
        return sb.toString();
    }
}
