package a;

/* JADX INFO: loaded from: classes.dex */
public final class AZ {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC2407vW f141a;
    public final int b;
    public final long c;

    public AZ(EnumC2407vW enumC2407vW, int i, long j) {
        this.f141a = enumC2407vW;
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AZ)) {
            return false;
        }
        AZ az = (AZ) obj;
        return this.f141a == az.f141a && this.b == az.b && this.c == az.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC0329Kq.b(this.b, this.f141a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "AnchorInfo(direction=" + this.f141a + ", offset=" + this.b + ", selectableId=" + this.c + ')';
    }
}
