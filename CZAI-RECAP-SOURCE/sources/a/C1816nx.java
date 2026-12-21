package a;

/* JADX INFO: renamed from: a.nx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1816nx implements InterfaceC2608y40 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2257a;
    public Object b;
    public final Ta0 c;
    public final C1311hP d;
    public C1679m70 e;
    public boolean f;
    public boolean g;
    public long h;
    public final /* synthetic */ C2050qx j;

    public C1816nx(C2050qx c2050qx, Number number, Number number2, Ta0 ta0, N7 n7) {
        this.j = c2050qx;
        this.f2257a = number;
        this.b = number2;
        this.c = ta0;
        this.d = AbstractC0673Xx.O(number, H3.W);
        this.e = new C1679m70(n7, ta0, this.f2257a, this.b, null);
    }

    @Override // a.InterfaceC2608y40
    public final Object getValue() {
        return this.d.getValue();
    }
}
