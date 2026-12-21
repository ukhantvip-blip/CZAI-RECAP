package a;

import java.util.Objects;

/* JADX INFO: renamed from: a.j3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1436j3 extends X1 {
    public final int d;
    public final int e;
    public final int f;
    public final C1434j2 g;

    public C1436j3(int i, int i2, int i3, C1434j2 c1434j2) {
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = c1434j2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1436j3)) {
            return false;
        }
        C1436j3 c1436j3 = (C1436j3) obj;
        return c1436j3.d == this.d && c1436j3.e == this.e && c1436j3.f == this.f && c1436j3.g == this.g;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f), this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesGcm Parameters (variant: ");
        sb.append(this.g);
        sb.append(", ");
        sb.append(this.e);
        sb.append("-byte IV, ");
        sb.append(this.f);
        sb.append("-byte tag, and ");
        return J7.n(sb, this.d, "-byte key)");
    }
}
