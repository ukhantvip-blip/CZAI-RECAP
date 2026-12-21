package a;

/* JADX INFO: renamed from: a.sP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2166sP {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2497a;
    public final int b;
    public final int c;

    public C2166sP(int i, int i2, int i3) {
        this.f2497a = i;
        this.b = i2;
        this.c = i3;
    }

    public final int a() {
        return this.f2497a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2166sP)) {
            return false;
        }
        C2166sP c2166sP = (C2166sP) obj;
        return this.f2497a == c2166sP.f2497a && this.b == c2166sP.b && this.c == c2166sP.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC0329Kq.b(this.b, Integer.hashCode(this.f2497a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PartRange(index=");
        sb.append(this.f2497a);
        sb.append(", firstPos=");
        sb.append(this.b);
        sb.append(", lastPos=");
        return J7.n(sb, this.c, ")");
    }
}
