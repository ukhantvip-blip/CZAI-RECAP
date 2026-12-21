package a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class Q2 extends X1 {
    public final int d;
    public final int e;
    public final int f;
    public final C1434j2 g;

    public Q2(int i, int i2, int i3, C1434j2 c1434j2) {
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = c1434j2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Q2)) {
            return false;
        }
        Q2 q2 = (Q2) obj;
        return q2.d == this.d && q2.e == this.e && q2.f == this.f && q2.g == this.g;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f), this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesEax Parameters (variant: ");
        sb.append(this.g);
        sb.append(", ");
        sb.append(this.e);
        sb.append("-byte IV, ");
        sb.append(this.f);
        sb.append("-byte tag, and ");
        return J7.n(sb, this.d, "-byte key)");
    }
}
