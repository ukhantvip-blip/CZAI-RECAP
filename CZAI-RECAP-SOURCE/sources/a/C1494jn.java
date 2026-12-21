package a;

/* JADX INFO: renamed from: a.jn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1494jn implements InterfaceC0295Ji {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2031a;

    public C1494jn(float f) {
        this.f2031a = f;
    }

    @Override // a.InterfaceC0295Ji
    public final float a(long j, InterfaceC1028dm interfaceC1028dm) {
        return interfaceC1028dm.z(this.f2031a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1494jn) && C1417in.b(this.f2031a, ((C1494jn) obj).f2031a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f2031a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f2031a + ".dp)";
    }
}
