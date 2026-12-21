package a;

/* JADX INFO: renamed from: a.mT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1703mT extends PA implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2182a;
    public final /* synthetic */ C2560xT b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1703mT(C2560xT c2560xT, int i) {
        super(0);
        this.f2182a = i;
        this.b = c2560xT;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f2182a) {
            case 0:
                C2560xT c2560xT = this.b;
                return Float.valueOf(c2560xT.a() / c2560xT.b() < 1.0f ? 0.3f : 1.0f);
            default:
                return Float.valueOf(this.b.f.d() * 0.5f);
        }
    }
}
