package a;

/* JADX INFO: loaded from: classes.dex */
public final class EP extends SP {
    public final float c;
    public final float d;

    public EP(float f, float f2) {
        super(3, false, false);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EP)) {
            return false;
        }
        EP ep = (EP) obj;
        return Float.compare(this.c, ep.c) == 0 && Float.compare(this.d, ep.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MoveTo(x=");
        sb.append(this.c);
        sb.append(", y=");
        return J7.l(sb, this.d, ')');
    }
}
