package a;

/* JADX INFO: renamed from: a.pe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1952pe extends PA implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2348a;
    public final /* synthetic */ C2030qe b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1952pe(C2030qe c2030qe, int i) {
        super(0);
        this.f2348a = i;
        this.b = c2030qe;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f2348a) {
            case 0:
                this.b.s.invoke();
                break;
            default:
                InterfaceC0695Yt interfaceC0695Yt = this.b.v;
                if (interfaceC0695Yt != null) {
                    interfaceC0695Yt.invoke();
                }
                break;
        }
        return Boolean.TRUE;
    }
}
