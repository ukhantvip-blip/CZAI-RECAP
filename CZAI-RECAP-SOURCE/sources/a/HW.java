package a;

/* JADX INFO: loaded from: classes.dex */
public final class HW implements InterfaceC0333Ku {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f513a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public long h;
    public long j;
    public float k;
    public float l;
    public float m;
    public float n;
    public long p;
    public InterfaceC1511k10 q;
    public boolean r;
    public int s;
    public long t;
    public InterfaceC1028dm v;
    public AbstractC1395iV w;

    public final void A(float f) {
        if (this.e == f) {
            return;
        }
        this.f513a |= 8;
        this.e = f;
    }

    public final void B(float f) {
        if (this.f == f) {
            return;
        }
        this.f513a |= 16;
        this.f = f;
    }

    @Override // a.InterfaceC1028dm
    public final float a() {
        return this.v.a();
    }

    public final void c(float f) {
        if (this.d == f) {
            return;
        }
        this.f513a |= 4;
        this.d = f;
    }

    public final void d(long j) {
        if (C0576Ue.d(this.h, j)) {
            return;
        }
        this.f513a |= 64;
        this.h = j;
    }

    public final void f(boolean z) {
        if (this.r != z) {
            this.f513a |= 16384;
            this.r = z;
        }
    }

    public final void g(int i) {
        if (AbstractC2504wk.r(this.s, i)) {
            return;
        }
        this.f513a |= 32768;
        this.s = i;
    }

    public final void h(AbstractC1395iV abstractC1395iV) {
        if (AbstractC0155Dy.n(this.w, abstractC1395iV)) {
            return;
        }
        this.f513a |= 131072;
        this.w = abstractC1395iV;
    }

    @Override // a.InterfaceC1028dm
    public final float i() {
        return this.v.i();
    }

    public final void j(float f) {
        if (this.m == f) {
            return;
        }
        this.f513a |= 1024;
        this.m = f;
    }

    public final void l(float f) {
        if (this.b == f) {
            return;
        }
        this.f513a |= 1;
        this.b = f;
    }

    public final void n(float f) {
        if (this.c == f) {
            return;
        }
        this.f513a |= 2;
        this.c = f;
    }

    public final void o(float f) {
        if (this.g == f) {
            return;
        }
        this.f513a |= 32;
        this.g = f;
    }

    public final void p(InterfaceC1511k10 interfaceC1511k10) {
        if (AbstractC0155Dy.n(this.q, interfaceC1511k10)) {
            return;
        }
        this.f513a |= 8192;
        this.q = interfaceC1511k10;
    }

    public final void q(long j) {
        if (C0576Ue.d(this.j, j)) {
            return;
        }
        this.f513a |= 128;
        this.j = j;
    }

    public final void y(long j) {
        long j2 = this.p;
        int i = S90.c;
        if (j2 == j) {
            return;
        }
        this.f513a |= 4096;
        this.p = j;
    }
}
