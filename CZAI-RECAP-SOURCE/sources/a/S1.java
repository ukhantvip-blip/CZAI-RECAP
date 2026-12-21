package a;

/* JADX INFO: loaded from: classes.dex */
public final class S1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1078a;
    public int b;
    public Object c;
    public int d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S1)) {
            return false;
        }
        S1 s1 = (S1) obj;
        int i = this.f1078a;
        if (i != s1.f1078a) {
            return false;
        }
        if (i == 8 && Math.abs(this.d - this.b) == 1 && this.d == s1.b && this.b == s1.d) {
            return true;
        }
        if (this.d != s1.d || this.b != s1.b) {
            return false;
        }
        Object obj2 = this.c;
        if (obj2 != null) {
            if (!obj2.equals(s1.c)) {
                return false;
            }
        } else if (s1.c != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f1078a * 31) + this.b) * 31) + this.d;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        int i = this.f1078a;
        if (i == 1) {
            str = "add";
        } else if (i == 2) {
            str = "rm";
        } else if (i != 4) {
            str = i != 8 ? "??" : "mv";
        } else {
            str = "up";
        }
        sb.append(str);
        sb.append(",s:");
        sb.append(this.b);
        sb.append("c:");
        sb.append(this.d);
        sb.append(",p:");
        sb.append(this.c);
        sb.append("]");
        return sb.toString();
    }
}
