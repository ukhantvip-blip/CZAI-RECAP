package a;

/* JADX INFO: loaded from: classes.dex */
public final class QP extends SP {
    public final float c;

    public QP(float f) {
        super(3, false, false);
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QP) && Float.compare(this.c, ((QP) obj).c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c);
    }

    public final String toString() {
        return J7.l(new StringBuilder("RelativeVerticalTo(dy="), this.c, ')');
    }
}
