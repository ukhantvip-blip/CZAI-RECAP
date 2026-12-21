package a;

/* JADX INFO: loaded from: classes.dex */
public final class ZA {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1487a;
    public final int b;
    public final boolean c;

    public ZA(int i, int i2, boolean z) {
        this.f1487a = i;
        this.b = i2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZA)) {
            return false;
        }
        ZA za = (ZA) obj;
        return this.f1487a == za.f1487a && this.b == za.b && this.c == za.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC0329Kq.b(this.b, Integer.hashCode(this.f1487a) * 31, 31);
    }

    public final String toString() {
        return "BidiRun(start=" + this.f1487a + ", end=" + this.b + ", isRtl=" + this.c + ')';
    }
}
