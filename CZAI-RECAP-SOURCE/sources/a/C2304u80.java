package a;

/* JADX INFO: renamed from: a.u80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2304u80 extends PA implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2599a;
    public final /* synthetic */ InterfaceC2382v80 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2304u80(InterfaceC2382v80 interfaceC2382v80, int i) {
        super(0);
        this.f2599a = i;
        this.b = interfaceC2382v80;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f2599a) {
            case 0:
                return Float.valueOf(this.b.b());
            default:
                return this.b;
        }
    }
}
