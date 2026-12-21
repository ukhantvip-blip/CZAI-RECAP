package a;

/* JADX INFO: renamed from: a.qj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2036qj extends PA implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2409a;
    public final /* synthetic */ InterfaceC2608y40 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2036qj(InterfaceC2608y40 interfaceC2608y40, int i) {
        super(1);
        this.f2409a = i;
        this.b = interfaceC2608y40;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f2409a) {
            case 0:
                ((HW) ((InterfaceC0333Ku) obj)).c(((Number) this.b.getValue()).floatValue());
                return C2258tb0.f2566a;
            case 1:
                return (Float) ((InterfaceC0721Zt) this.b.getValue()).invoke(Float.valueOf(((Number) obj).floatValue()));
            default:
                ((InterfaceC0721Zt) this.b.getValue()).invoke(new C0761aM(((C0761aM) obj).f1549a));
                return C2258tb0.f2566a;
        }
    }
}
