package a;

/* JADX INFO: loaded from: classes.dex */
public final class Ac0 implements InterfaceC2572xc0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2650yc0 f147a;
    public final int b;
    public final long c;
    public final long d;

    public Ac0(InterfaceC2650yc0 interfaceC2650yc0, int i, long j) {
        this.f147a = interfaceC2650yc0;
        this.b = i;
        this.c = ((long) (interfaceC2650yc0.i() + interfaceC2650yc0.g())) * 1000000;
        this.d = j * 1000000;
    }

    @Override // a.InterfaceC2572xc0
    public final boolean a() {
        return true;
    }

    @Override // a.InterfaceC2572xc0
    public final long b(T7 t7, T7 t8, T7 t9) {
        return Long.MAX_VALUE;
    }

    @Override // a.InterfaceC2572xc0
    public final T7 c(long j, T7 t7, T7 t8, T7 t9) {
        return this.f147a.c(d(j), t7, t8, h(j, t7, t9, t8));
    }

    public final long d(long j) {
        long j2 = j + this.d;
        if (j2 <= 0) {
            return 0L;
        }
        long j3 = this.c;
        long j4 = j2 / j3;
        return (this.b == 1 || j4 % ((long) 2) == 0) ? j2 - (j4 * j3) : ((j4 + 1) * j3) - j2;
    }

    @Override // a.InterfaceC2572xc0
    public final T7 e(long j, T7 t7, T7 t8, T7 t9) {
        return this.f147a.e(d(j), t7, t8, h(j, t7, t9, t8));
    }

    public final T7 h(long j, T7 t7, T7 t8, T7 t9) {
        long j2 = this.d;
        long j3 = j + j2;
        long j4 = this.c;
        return j3 > j4 ? this.f147a.e(j4 - j2, t7, t9, t8) : t8;
    }
}
