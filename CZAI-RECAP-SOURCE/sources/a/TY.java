package a;

/* JADX INFO: loaded from: classes.dex */
public final class TY extends PA implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1176a;
    public final /* synthetic */ YY b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TY(YY yy, int i) {
        super(0);
        this.f1176a = i;
        this.b = yy;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f1176a) {
            case 0:
                return Float.valueOf(this.b.f());
            case 1:
                return Float.valueOf(this.b.d.d());
            case 2:
                return Boolean.valueOf(this.b.f() > 0);
            default:
                YY yy = this.b;
                return Boolean.valueOf(yy.f1450a.d() < yy.d.d());
        }
    }
}
