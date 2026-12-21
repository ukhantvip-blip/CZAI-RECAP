package a;

/* JADX INFO: loaded from: classes.dex */
public final class DP extends SP {
    public final float c;
    public final float d;

    public DP(float f, float f2) {
        super(3, false, false);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DP)) {
            return false;
        }
        DP dp = (DP) obj;
        return Float.compare(this.c, dp.c) == 0 && Float.compare(this.d, dp.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineTo(x=");
        sb.append(this.c);
        sb.append(", y=");
        return J7.l(sb, this.d, ')');
    }
}
