package a;

/* JADX INFO: renamed from: a.j40, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1439j40 implements InterfaceC2121rr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1992a;
    public final float b;
    public final Object c;

    public C1439j40(float f, float f2, Object obj) {
        this.f1992a = f;
        this.b = f2;
        this.c = obj;
    }

    @Override // a.N7
    public final InterfaceC2572xc0 a(Ta0 ta0) {
        Object obj = this.c;
        return new C2559xS(this.f1992a, this.b, obj == null ? null : (T7) ta0.f1178a.invoke(obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1439j40)) {
            return false;
        }
        C1439j40 c1439j40 = (C1439j40) obj;
        return c1439j40.f1992a == this.f1992a && c1439j40.b == this.b && AbstractC0155Dy.n(c1439j40.c, this.c);
    }

    public final int hashCode() {
        Object obj = this.c;
        return Float.hashCode(this.b) + AbstractC0329Kq.a(this.f1992a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public /* synthetic */ C1439j40(Object obj, int i) {
        this(1.0f, 1500.0f, (i & 4) != 0 ? null : obj);
    }
}
