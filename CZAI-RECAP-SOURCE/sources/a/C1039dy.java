package a;

/* JADX INFO: renamed from: a.dy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1039dy extends C0805ay {
    public static final C1039dy d = new C1039dy(1, 0, 1);

    @Override // a.C0805ay
    public final boolean equals(Object obj) {
        if (obj instanceof C1039dy) {
            if (!isEmpty() || !((C1039dy) obj).isEmpty()) {
                C1039dy c1039dy = (C1039dy) obj;
                if (this.f1575a == c1039dy.f1575a) {
                    if (this.b == c1039dy.b) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // a.C0805ay
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f1575a * 31) + this.b;
    }

    @Override // a.C0805ay
    public final boolean isEmpty() {
        return this.f1575a > this.b;
    }

    @Override // a.C0805ay
    public final String toString() {
        return this.f1575a + ".." + this.b;
    }
}
