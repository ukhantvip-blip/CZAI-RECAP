package a;

/* JADX INFO: renamed from: a.ay, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0805ay implements Iterable, InterfaceC0156Dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1575a;
    public final int b;
    public final int c;

    public C0805ay(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i3 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f1575a = i;
        this.b = AbstractC1194fx.D(i, i2, i3);
        this.c = i3;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final C0962cy iterator() {
        return new C0962cy(this.f1575a, this.b, this.c);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C0805ay) {
            if (!isEmpty() || !((C0805ay) obj).isEmpty()) {
                C0805ay c0805ay = (C0805ay) obj;
                if (this.f1575a != c0805ay.f1575a || this.b != c0805ay.b || this.c != c0805ay.c) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f1575a * 31) + this.b) * 31) + this.c;
    }

    public boolean isEmpty() {
        int i = this.c;
        int i2 = this.b;
        int i3 = this.f1575a;
        if (i > 0) {
            if (i3 <= i2) {
                return false;
            }
        } else if (i3 >= i2) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb;
        int i = this.b;
        int i2 = this.f1575a;
        int i3 = this.c;
        if (i3 > 0) {
            sb = new StringBuilder();
            sb.append(i2);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i3);
        } else {
            sb = new StringBuilder();
            sb.append(i2);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i3);
        }
        return sb.toString();
    }
}
