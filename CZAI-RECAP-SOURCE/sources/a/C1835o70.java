package a;

/* JADX INFO: renamed from: a.o70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1835o70 implements InterfaceC2650yc0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2269a;

    @Override // a.InterfaceC2572xc0
    public T7 c(long j, T7 t7, T7 t8, T7 t9) {
        return j < ((long) this.f2269a) * 1000000 ? t7 : t8;
    }

    @Override // a.InterfaceC2572xc0
    public T7 e(long j, T7 t7, T7 t8, T7 t9) {
        return t9;
    }

    @Override // a.InterfaceC2650yc0
    public int g() {
        return this.f2269a;
    }

    @Override // a.InterfaceC2650yc0
    public int i() {
        return 0;
    }
}
