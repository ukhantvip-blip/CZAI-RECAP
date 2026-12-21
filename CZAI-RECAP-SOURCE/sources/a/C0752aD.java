package a;

/* JADX INFO: renamed from: a.aD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0752aD extends PA implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1544a;
    public final /* synthetic */ XC b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0752aD(XC xc, int i) {
        super(0);
        this.f1544a = i;
        this.b = xc;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        float fC;
        switch (this.f1544a) {
            case 0:
                XC xc = this.b;
                return Float.valueOf((xc.c() * 500) + xc.b());
            default:
                XC xc2 = this.b;
                if (xc2.a()) {
                    fC = (xc2.c() * 500) + xc2.b() + 100;
                } else {
                    fC = (xc2.c() * 500) + xc2.b();
                }
                return Float.valueOf(fC);
        }
    }
}
