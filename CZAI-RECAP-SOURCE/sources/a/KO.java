package a;

/* JADX INFO: loaded from: classes.dex */
public final class KO extends PA implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f657a;
    public final /* synthetic */ float b;
    public final /* synthetic */ InterfaceC0695Yt c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KO(int i, float f, InterfaceC0695Yt interfaceC0695Yt) {
        super(0);
        this.f657a = i;
        this.b = f;
        this.c = interfaceC0695Yt;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        return new IO(this.f657a, this.b, this.c);
    }
}
