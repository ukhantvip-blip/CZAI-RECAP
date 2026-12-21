package a;

/* JADX INFO: loaded from: classes.dex */
public final class PP extends SP {
    public final float c;
    public final float d;

    public PP(float f, float f2) {
        super(1, false, true);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PP)) {
            return false;
        }
        PP pp = (PP) obj;
        return Float.compare(this.c, pp.c) == 0 && Float.compare(this.d, pp.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveQuadTo(dx=");
        sb.append(this.c);
        sb.append(", dy=");
        return J7.l(sb, this.d, ')');
    }
}
