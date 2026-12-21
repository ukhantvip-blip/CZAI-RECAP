package a;

/* JADX INFO: loaded from: classes.dex */
public final class TW {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1174a;
    public final float b;
    public final float c;
    public final float d;

    public TW(float f, float f2, float f3, float f4) {
        this.f1174a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TW)) {
            return false;
        }
        TW tw = (TW) obj;
        return this.f1174a == tw.f1174a && this.b == tw.b && this.c == tw.c && this.d == tw.d;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC0329Kq.a(this.c, AbstractC0329Kq.a(this.b, Float.hashCode(this.f1174a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleAlpha(draggedAlpha=");
        sb.append(this.f1174a);
        sb.append(", focusedAlpha=");
        sb.append(this.b);
        sb.append(", hoveredAlpha=");
        sb.append(this.c);
        sb.append(", pressedAlpha=");
        return J7.l(sb, this.d, ')');
    }
}
