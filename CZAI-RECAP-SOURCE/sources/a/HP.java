package a;

/* JADX INFO: loaded from: classes.dex */
public final class HP extends SP {
    public final float c;
    public final float d;

    public HP(float f, float f2) {
        super(1, false, true);
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HP)) {
            return false;
        }
        HP hp = (HP) obj;
        return Float.compare(this.c, hp.c) == 0 && Float.compare(this.d, hp.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveQuadTo(x=");
        sb.append(this.c);
        sb.append(", y=");
        return J7.l(sb, this.d, ')');
    }
}
