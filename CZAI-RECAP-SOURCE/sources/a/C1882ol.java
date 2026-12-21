package a;

/* JADX INFO: renamed from: a.ol, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1882ol implements InterfaceC1924pG {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2304a;
    public final InterfaceC2752zy b;
    public final int c;
    public final int d;

    public /* synthetic */ C1882ol(InterfaceC2752zy interfaceC2752zy, int i, int i2, int i3) {
        this.f2304a = i3;
        this.b = interfaceC2752zy;
        this.c = i;
        this.d = i2;
    }

    @Override // a.InterfaceC2752zy
    public final int Z(int i) {
        switch (this.f2304a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.b.Z(i);
    }

    @Override // a.InterfaceC2752zy
    public final int d0(int i) {
        switch (this.f2304a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.b.d0(i);
    }

    @Override // a.InterfaceC1924pG
    public final AbstractC2401vQ f(long j) {
        switch (this.f2304a) {
            case 0:
                int i = this.d;
                int i2 = this.c;
                InterfaceC2752zy interfaceC2752zy = this.b;
                if (i == 1) {
                    return new C2433vr(i2 == 2 ? interfaceC2752zy.d0(C0397Nh.g(j)) : interfaceC2752zy.Z(C0397Nh.g(j)), C0397Nh.c(j) ? C0397Nh.g(j) : 32767, 0);
                }
                return new C2433vr(C0397Nh.d(j) ? C0397Nh.h(j) : 32767, i2 == 2 ? interfaceC2752zy.g(C0397Nh.h(j)) : interfaceC2752zy.f0(C0397Nh.h(j)), 0);
            case 1:
                int i3 = this.d;
                int i4 = this.c;
                InterfaceC2752zy interfaceC2752zy2 = this.b;
                if (i3 == 1) {
                    return new C2433vr(i4 == 2 ? interfaceC2752zy2.d0(C0397Nh.g(j)) : interfaceC2752zy2.Z(C0397Nh.g(j)), C0397Nh.c(j) ? C0397Nh.g(j) : 32767, 1);
                }
                return new C2433vr(C0397Nh.d(j) ? C0397Nh.h(j) : 32767, i4 == 2 ? interfaceC2752zy2.g(C0397Nh.h(j)) : interfaceC2752zy2.f0(C0397Nh.h(j)), 1);
            default:
                int i5 = this.d;
                int i6 = this.c;
                InterfaceC2752zy interfaceC2752zy3 = this.b;
                if (i5 == 1) {
                    return new C2433vr(i6 == 2 ? interfaceC2752zy3.d0(C0397Nh.g(j)) : interfaceC2752zy3.Z(C0397Nh.g(j)), C0397Nh.c(j) ? C0397Nh.g(j) : 32767, 2);
                }
                return new C2433vr(C0397Nh.d(j) ? C0397Nh.h(j) : 32767, i6 == 2 ? interfaceC2752zy3.g(C0397Nh.h(j)) : interfaceC2752zy3.f0(C0397Nh.h(j)), 2);
        }
    }

    @Override // a.InterfaceC2752zy
    public final int f0(int i) {
        switch (this.f2304a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.b.f0(i);
    }

    @Override // a.InterfaceC2752zy
    public final int g(int i) {
        switch (this.f2304a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.b.g(i);
    }

    @Override // a.InterfaceC2752zy
    public final Object l() {
        switch (this.f2304a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.b.l();
    }
}
