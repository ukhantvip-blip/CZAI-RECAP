package a;

import java.util.Objects;

/* JADX INFO: renamed from: a.r3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2059r3 extends X1 {
    public final int d;
    public final C1434j2 e;

    public C2059r3(int i, C1434j2 c1434j2) {
        this.d = i;
        this.e = c1434j2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2059r3)) {
            return false;
        }
        C2059r3 c2059r3 = (C2059r3) obj;
        return c2059r3.d == this.d && c2059r3.e == this.e;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.d), this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesGcmSiv Parameters (variant: ");
        sb.append(this.e);
        sb.append(", ");
        return J7.n(sb, this.d, "-byte key)");
    }
}
