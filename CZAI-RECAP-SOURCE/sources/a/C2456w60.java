package a;

/* JADX INFO: renamed from: a.w60, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2456w60 extends PA implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f2712a;
    public final /* synthetic */ float b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2456w60(float f, float f2) {
        super(1);
        this.f2712a = f;
        this.b = f2;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        return Float.valueOf(((Boolean) obj).booleanValue() ? this.f2712a : this.b);
    }
}
