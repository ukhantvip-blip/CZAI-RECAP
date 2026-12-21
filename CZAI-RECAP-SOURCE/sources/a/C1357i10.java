package a;

/* JADX INFO: renamed from: a.i10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1357i10 extends PA implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f1937a;
    public final /* synthetic */ InterfaceC1511k10 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1357i10(float f, InterfaceC1511k10 interfaceC1511k10, boolean z, long j, long j2) {
        super(1);
        this.f1937a = f;
        this.b = interfaceC1511k10;
        this.c = z;
        this.d = j;
        this.e = j2;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        HW hw = (HW) ((InterfaceC0333Ku) obj);
        hw.o(hw.a() * this.f1937a);
        hw.p(this.b);
        hw.f(this.c);
        hw.d(this.d);
        hw.q(this.e);
        return C2258tb0.f2566a;
    }
}
