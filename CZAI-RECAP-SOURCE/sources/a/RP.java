package a;

/* JADX INFO: loaded from: classes.dex */
public final class RP extends SP {
    public final float c;

    public RP(float f) {
        super(3, false, false);
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RP) && Float.compare(this.c, ((RP) obj).c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c);
    }

    public final String toString() {
        return J7.l(new StringBuilder("VerticalTo(y="), this.c, ')');
    }
}
