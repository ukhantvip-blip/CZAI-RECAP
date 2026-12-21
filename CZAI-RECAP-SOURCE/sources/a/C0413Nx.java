package a;

/* JADX INFO: renamed from: a.Nx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0413Nx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f845a;
    public final int b;
    public final int c;
    public final int d;

    public C0413Nx(int i, int i2, int i3, int i4) {
        this.f845a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0413Nx)) {
            return false;
        }
        C0413Nx c0413Nx = (C0413Nx) obj;
        return this.f845a == c0413Nx.f845a && this.b == c0413Nx.b && this.c == c0413Nx.c && this.d == c0413Nx.d;
    }

    public final int hashCode() {
        return (((((this.f845a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InsetsValues(left=");
        sb.append(this.f845a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return J7.m(sb, this.d, ')');
    }
}
