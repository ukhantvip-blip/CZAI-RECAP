package a;

/* JADX INFO: renamed from: a.mZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1709mZ implements XY {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2021qZ f2187a;
    public final /* synthetic */ InterfaceC0721Zt b;

    public C1709mZ(C2021qZ c2021qZ, C2253tY c2253tY) {
        this.f2187a = c2021qZ;
        this.b = c2253tY;
    }

    @Override // a.XY
    public final float a(float f) {
        C2021qZ c2021qZ = this.f2187a;
        long j = ((C0761aM) this.b.invoke(new C0761aM(c2021qZ.d(f)))).f1549a;
        return c2021qZ.b == EnumC2242tN.b ? C0761aM.d(j) : C0761aM.e(j);
    }
}
