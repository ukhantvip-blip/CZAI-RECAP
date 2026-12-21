package a;

/* JADX INFO: renamed from: a.Da, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0131Da {
    public static final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f303a;
    public final float b;

    public C0131Da(float f, float f2) {
        this.f303a = f;
        this.b = f2;
    }

    public final long a(long j, long j2, YA ya) {
        float f = (((int) (j2 >> 32)) - ((int) (j >> 32))) / 2.0f;
        float f2 = (((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        YA ya2 = YA.f1432a;
        float f3 = this.f303a;
        if (ya != ya2) {
            f3 *= -1;
        }
        float f4 = 1;
        return AbstractC2438vw.d(AbstractC1768nG.S((f3 + f4) * f), AbstractC1768nG.S((f4 + this.b) * f2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0131Da)) {
            return false;
        }
        C0131Da c0131Da = (C0131Da) obj;
        return Float.compare(this.f303a, c0131Da.f303a) == 0 && Float.compare(this.b, c0131Da.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f303a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BiasAlignment(horizontalBias=");
        sb.append(this.f303a);
        sb.append(", verticalBias=");
        return J7.l(sb, this.b, ')');
    }
}
