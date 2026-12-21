package a;

import java.util.Objects;

/* JADX INFO: renamed from: a.sv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2203sv extends X1 {
    public final int d;
    public final int e;
    public final C1434j2 f;
    public final C1434j2 g;

    public C2203sv(int i, int i2, C1434j2 c1434j2, C1434j2 c1434j3) {
        this.d = i;
        this.e = i2;
        this.f = c1434j2;
        this.g = c1434j3;
    }

    public final int U() {
        C1434j2 c1434j2 = C1434j2.E;
        int i = this.e;
        C1434j2 c1434j3 = this.f;
        if (c1434j3 == c1434j2) {
            return i;
        }
        if (c1434j3 != C1434j2.B && c1434j3 != C1434j2.C && c1434j3 != C1434j2.D) {
            throw new IllegalStateException("Unknown variant");
        }
        return i + 5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2203sv)) {
            return false;
        }
        C2203sv c2203sv = (C2203sv) obj;
        return c2203sv.d == this.d && c2203sv.U() == U() && c2203sv.f == this.f && c2203sv.g == this.g;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.d), Integer.valueOf(this.e), this.f, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HMAC Parameters (variant: ");
        sb.append(this.f);
        sb.append(", hashType: ");
        sb.append(this.g);
        sb.append(", ");
        sb.append(this.e);
        sb.append("-byte tags, and ");
        return J7.n(sb, this.d, "-byte key)");
    }
}
