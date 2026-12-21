package a;

/* JADX INFO: renamed from: a.k30, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1515k30 implements InterfaceC1885oo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2045a;

    public C1515k30(int i) {
        this.f2045a = i;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1515k30) && ((C1515k30) obj).f2045a == this.f2045a;
    }

    public final int hashCode() {
        return this.f2045a;
    }

    @Override // a.N7
    public final InterfaceC2650yc0 a(Ta0 ta0) {
        return new C1835o70(this.f2045a);
    }
}
