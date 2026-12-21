package a;

/* JADX INFO: renamed from: a.Ba, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0079Ba implements I3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f198a;

    public C0079Ba(float f) {
        this.f198a = f;
    }

    @Override // a.I3
    public final int a(int i, int i2, YA ya) {
        float f = (i2 - i) / 2.0f;
        YA ya2 = YA.f1432a;
        float f2 = this.f198a;
        if (ya != ya2) {
            f2 *= -1;
        }
        return AbstractC1768nG.S((1 + f2) * f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0079Ba) && Float.compare(this.f198a, ((C0079Ba) obj).f198a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f198a);
    }

    public final String toString() {
        return J7.l(new StringBuilder("Horizontal(bias="), this.f198a, ')');
    }
}
