package a;

/* JADX INFO: loaded from: classes.dex */
public final class LP extends SP {
    public final float c;
    public final float d;

    public LP(float f, float f2) {
        super(3, false, false);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LP)) {
            return false;
        }
        LP lp = (LP) obj;
        return Float.compare(this.c, lp.c) == 0 && Float.compare(this.d, lp.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeLineTo(dx=");
        sb.append(this.c);
        sb.append(", dy=");
        return J7.l(sb, this.d, ')');
    }
}
