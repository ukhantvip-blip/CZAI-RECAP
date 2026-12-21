package a;

/* JADX INFO: renamed from: a.xH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2548xH extends PA implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2777a;
    public final /* synthetic */ C10 b;
    public final /* synthetic */ InterfaceC0695Yt c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2548xH(C10 c10, InterfaceC0695Yt interfaceC0695Yt, int i) {
        super(1);
        this.f2777a = i;
        this.b = c10;
        this.c = interfaceC0695Yt;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f2777a) {
            case 0:
                if (!this.b.c()) {
                    this.c.invoke();
                }
                break;
            default:
                if (!this.b.c()) {
                    this.c.invoke();
                }
                break;
        }
        return C2258tb0.f2566a;
    }
}
