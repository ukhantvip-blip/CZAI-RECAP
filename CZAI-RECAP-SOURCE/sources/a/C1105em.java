package a;

/* JADX INFO: renamed from: a.em, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1105em implements InterfaceC1028dm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1785a;
    public final float b;

    public C1105em(float f, float f2) {
        this.f1785a = f;
        this.b = f2;
    }

    @Override // a.InterfaceC1028dm
    public final float a() {
        return this.f1785a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1105em)) {
            return false;
        }
        C1105em c1105em = (C1105em) obj;
        return Float.compare(this.f1785a, c1105em.f1785a) == 0 && Float.compare(this.b, c1105em.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f1785a) * 31);
    }

    @Override // a.InterfaceC1028dm
    public final float i() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DensityImpl(density=");
        sb.append(this.f1785a);
        sb.append(", fontScale=");
        return J7.l(sb, this.b, ')');
    }
}
