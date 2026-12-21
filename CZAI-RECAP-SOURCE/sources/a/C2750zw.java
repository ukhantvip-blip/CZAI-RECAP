package a;

/* JADX INFO: renamed from: a.zw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2750zw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2672yw f2921a;
    public final int b;

    public C2750zw(C2672yw c2672yw, int i) {
        this.f2921a = c2672yw;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2750zw)) {
            return false;
        }
        C2750zw c2750zw = (C2750zw) obj;
        return AbstractC0155Dy.n(this.f2921a, c2750zw.f2921a) && this.b == c2750zw.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f2921a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageVectorEntry(imageVector=");
        sb.append(this.f2921a);
        sb.append(", configFlags=");
        return J7.m(sb, this.b, ')');
    }
}
