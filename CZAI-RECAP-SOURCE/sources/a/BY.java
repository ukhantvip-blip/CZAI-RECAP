package a;

/* JADX INFO: loaded from: classes.dex */
public final class BY extends PA implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f196a;
    public final /* synthetic */ VI b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BY(VI vi, int i) {
        super(1);
        this.f196a = i;
        this.b = vi;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f196a) {
            case 0:
                return obj == this.b ? "(this)" : String.valueOf(obj);
            default:
                if (obj instanceof I40) {
                    ((I40) obj).c(4);
                }
                this.b.a(obj);
                return C2258tb0.f2566a;
        }
    }
}
