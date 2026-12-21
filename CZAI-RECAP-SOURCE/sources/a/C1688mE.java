package a;

/* JADX INFO: renamed from: a.mE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1688mE implements InterfaceC2591xt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2169a;

    public C1688mE(float f) {
        this.f2169a = f;
    }

    @Override // a.InterfaceC2591xt
    public final float a(float f) {
        return f / this.f2169a;
    }

    @Override // a.InterfaceC2591xt
    public final float b(float f) {
        return f * this.f2169a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1688mE) && Float.compare(this.f2169a, ((C1688mE) obj).f2169a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2169a);
    }

    public final String toString() {
        return J7.l(new StringBuilder("LinearFontScaleConverter(fontScale="), this.f2169a, ')');
    }
}
