package a;

/* JADX INFO: renamed from: a.qR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2013qR {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2393a;
    public final boolean b;
    public final boolean c;
    public final EnumC2254tZ d;
    public final boolean e;
    public final boolean f;

    public C2013qR(int i, boolean z, boolean z2) {
        z = (i & 1) != 0 ? false : z;
        EnumC2254tZ enumC2254tZ = EnumC2254tZ.f2562a;
        z2 = (i & 16) != 0 ? true : z2;
        boolean z3 = (i & 32) != 0;
        this.f2393a = z;
        this.b = true;
        this.c = true;
        this.d = enumC2254tZ;
        this.e = z2;
        this.f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2013qR)) {
            return false;
        }
        C2013qR c2013qR = (C2013qR) obj;
        return this.f2393a == c2013qR.f2393a && this.b == c2013qR.b && this.c == c2013qR.c && this.d == c2013qR.d && this.e == c2013qR.e && this.f == c2013qR.f;
    }

    public final int hashCode() {
        boolean z = this.b;
        return Boolean.hashCode(false) + AbstractC2146s70.e(AbstractC2146s70.e((this.d.hashCode() + AbstractC2146s70.e(AbstractC2146s70.e(AbstractC2146s70.e(Boolean.hashCode(z) * 31, 31, this.f2393a), 31, z), 31, this.c)) * 31, 31, this.e), 31, this.f);
    }
}
