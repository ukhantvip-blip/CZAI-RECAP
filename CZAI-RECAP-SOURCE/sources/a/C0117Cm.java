package a;

/* JADX INFO: renamed from: a.Cm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0117Cm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f265a;
    public final boolean b;
    public final EnumC2254tZ c;
    public final boolean d;
    public final boolean e;

    public C0117Cm(boolean z, boolean z2, EnumC2254tZ enumC2254tZ, boolean z3, boolean z4) {
        this.f265a = z;
        this.b = z2;
        this.c = enumC2254tZ;
        this.d = z3;
        this.e = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0117Cm)) {
            return false;
        }
        C0117Cm c0117Cm = (C0117Cm) obj;
        return this.f265a == c0117Cm.f265a && this.b == c0117Cm.b && this.c == c0117Cm.c && this.d == c0117Cm.d && this.e == c0117Cm.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC2146s70.e((this.c.hashCode() + AbstractC2146s70.e(Boolean.hashCode(this.f265a) * 31, 31, this.b)) * 31, 31, this.d);
    }

    public /* synthetic */ C0117Cm() {
        this(true, true, EnumC2254tZ.f2562a, false, true);
    }

    public C0117Cm(int i, boolean z, boolean z2) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, EnumC2254tZ.f2562a, true, true);
    }
}
