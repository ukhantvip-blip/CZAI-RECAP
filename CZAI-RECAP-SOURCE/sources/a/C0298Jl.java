package a;

/* JADX INFO: renamed from: a.Jl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0298Jl implements InterfaceC1475jZ {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0721Zt f625a;
    public final C0272Il b = new C0272Il(this);
    public final C1771nJ c = new C1771nJ();
    public final C1311hP d = AbstractC0673Xx.O(Boolean.FALSE, H3.W);

    public C0298Jl(InterfaceC0721Zt interfaceC0721Zt) {
        this.f625a = interfaceC0721Zt;
    }

    @Override // a.InterfaceC1475jZ
    public final boolean c() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    @Override // a.InterfaceC1475jZ
    public final float d(float f) {
        return ((Number) this.f625a.invoke(Float.valueOf(f))).floatValue();
    }

    @Override // a.InterfaceC1475jZ
    public final Object e(EnumC1305hJ enumC1305hJ, InterfaceC1035du interfaceC1035du, InterfaceC1567ki interfaceC1567ki) {
        Object objX = BG.x(new C0246Hl(this, enumC1305hJ, interfaceC1035du, null), interfaceC1567ki);
        return objX == EnumC0684Yi.f1459a ? objX : C2258tb0.f2566a;
    }
}
