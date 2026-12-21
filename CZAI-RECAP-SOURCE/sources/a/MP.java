package a;

/* JADX INFO: loaded from: classes.dex */
public final class MP extends SP {
    public final float c;
    public final float d;

    public MP(float f, float f2) {
        super(3, false, false);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MP)) {
            return false;
        }
        MP mp = (MP) obj;
        return Float.compare(this.c, mp.c) == 0 && Float.compare(this.d, mp.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeMoveTo(dx=");
        sb.append(this.c);
        sb.append(", dy=");
        return J7.l(sb, this.d, ')');
    }
}
