package a;

/* JADX INFO: renamed from: a.ey, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1117ey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1791a;
    public final int b;
    public final int c;
    public final int d;

    public C1117ey(int i, int i2, int i3, int i4) {
        this.f1791a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1117ey)) {
            return false;
        }
        C1117ey c1117ey = (C1117ey) obj;
        return this.f1791a == c1117ey.f1791a && this.b == c1117ey.b && this.c == c1117ey.c && this.d == c1117ey.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC0329Kq.b(this.c, AbstractC0329Kq.b(this.b, Integer.hashCode(this.f1791a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRect.fromLTRB(");
        sb.append(this.f1791a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return J7.m(sb, this.d, ')');
    }
}
