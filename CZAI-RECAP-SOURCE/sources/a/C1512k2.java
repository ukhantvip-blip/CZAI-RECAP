package a;

import java.util.Objects;

/* JADX INFO: renamed from: a.k2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1512k2 extends X1 {
    public final int d;
    public final int e;
    public final C1434j2 f;

    public C1512k2(int i, int i2, C1434j2 c1434j2) {
        this.d = i;
        this.e = i2;
        this.f = c1434j2;
    }

    public final int U() {
        C1434j2 c1434j2 = C1434j2.f;
        int i = this.e;
        C1434j2 c1434j3 = this.f;
        if (c1434j3 == c1434j2) {
            return i;
        }
        if (c1434j3 != C1434j2.c && c1434j3 != C1434j2.d && c1434j3 != C1434j2.e) {
            throw new IllegalStateException("Unknown variant");
        }
        return i + 5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1512k2)) {
            return false;
        }
        C1512k2 c1512k2 = (C1512k2) obj;
        return c1512k2.d == this.d && c1512k2.U() == U() && c1512k2.f == this.f;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.d), Integer.valueOf(this.e), this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AES-CMAC Parameters (variant: ");
        sb.append(this.f);
        sb.append(", ");
        sb.append(this.e);
        sb.append("-byte tags, and ");
        return J7.n(sb, this.d, "-byte key)");
    }
}
