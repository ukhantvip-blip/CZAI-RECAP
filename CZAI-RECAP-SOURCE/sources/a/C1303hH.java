package a;

/* JADX INFO: renamed from: a.hH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1303hH {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC2254tZ f1902a;
    public final boolean b;
    public final boolean c;

    public C1303hH(EnumC2254tZ enumC2254tZ, boolean z, boolean z2) {
        this.f1902a = enumC2254tZ;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1303hH)) {
            return false;
        }
        C1303hH c1303hH = (C1303hH) obj;
        return this.f1902a == c1303hH.f1902a && this.b == c1303hH.b && this.c == c1303hH.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2146s70.e(this.f1902a.hashCode() * 31, 31, this.b);
    }
}
