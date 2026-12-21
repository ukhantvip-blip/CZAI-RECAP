package a;

/* JADX INFO: renamed from: a.xe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2575xe implements InterfaceC2653ye {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2796a;
    public final float b;

    public C2575xe(float f, float f2) {
        this.f2796a = f;
        this.b = f2;
    }

    public final boolean a() {
        return this.f2796a > this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean b(Comparable comparable, Comparable comparable2) {
        return ((Number) comparable).floatValue() <= ((Number) comparable2).floatValue();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2575xe) {
            if (!a() || !((C2575xe) obj).a()) {
                C2575xe c2575xe = (C2575xe) obj;
                if (this.f2796a != c2575xe.f2796a || this.b != c2575xe.b) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (a()) {
            return -1;
        }
        return (Float.hashCode(this.f2796a) * 31) + Float.hashCode(this.b);
    }

    public final String toString() {
        return this.f2796a + ".." + this.b;
    }
}
