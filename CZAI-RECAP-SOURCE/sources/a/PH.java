package a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class PH {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1434j2 f925a;
    public final int b;
    public final String c;
    public final String d;

    public PH(C1434j2 c1434j2, int i, String str, String str2) {
        this.f925a = c1434j2;
        this.b = i;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof PH)) {
            return false;
        }
        PH ph = (PH) obj;
        return this.f925a == ph.f925a && this.b == ph.b && this.c.equals(ph.c) && this.d.equals(ph.d);
    }

    public final int hashCode() {
        return Objects.hash(this.f925a, Integer.valueOf(this.b), this.c, this.d);
    }

    public final String toString() {
        return "(status=" + this.f925a + ", keyId=" + this.b + ", keyType='" + this.c + "', keyPrefix='" + this.d + "')";
    }
}
