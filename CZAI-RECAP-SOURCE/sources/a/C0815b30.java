package a;

/* JADX INFO: renamed from: a.b30, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0815b30 extends PA implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1582a;
    public final /* synthetic */ KU b;
    public final /* synthetic */ InterfaceC0721Zt c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0815b30(KU ku, InterfaceC0721Zt interfaceC0721Zt, int i) {
        super(1);
        this.f1582a = i;
        this.b = ku;
        this.c = interfaceC0721Zt;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f1582a) {
            case 0:
                float fFloatValue = ((Number) obj).floatValue();
                KU ku = this.b;
                float f = ku.f662a - fFloatValue;
                ku.f662a = f;
                this.c.invoke(Float.valueOf(f));
                break;
            default:
                float fFloatValue2 = ((Number) obj).floatValue();
                KU ku2 = this.b;
                float f2 = ku2.f662a - fFloatValue2;
                ku2.f662a = f2;
                this.c.invoke(Float.valueOf(f2));
                break;
        }
        return C2258tb0.f2566a;
    }
}
