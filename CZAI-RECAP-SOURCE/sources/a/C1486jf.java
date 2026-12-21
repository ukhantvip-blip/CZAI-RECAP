package a;

/* JADX INFO: renamed from: a.jf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1486jf implements InterfaceC2382v80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2024a;

    public C1486jf(long j) {
        this.f2024a = j;
        if (j == C0576Ue.g) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.".toString());
        }
    }

    @Override // a.InterfaceC2382v80
    public final long a() {
        return this.f2024a;
    }

    @Override // a.InterfaceC2382v80
    public final float b() {
        return C0576Ue.e(this.f2024a);
    }

    @Override // a.InterfaceC2382v80
    public final AbstractC1015dc c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1486jf) && C0576Ue.d(this.f2024a, ((C1486jf) obj).f2024a);
    }

    public final int hashCode() {
        int i = C0576Ue.h;
        return Long.hashCode(this.f2024a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) C0576Ue.j(this.f2024a)) + ')';
    }
}
