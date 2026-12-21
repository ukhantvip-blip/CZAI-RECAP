package a;

/* JADX INFO: loaded from: classes.dex */
public final class QR implements NR, InterfaceC1028dm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1028dm f988a;
    public boolean b;
    public boolean c;
    public final C2160sJ d = new C2160sJ(false);

    public QR(InterfaceC1028dm interfaceC1028dm) {
        this.f988a = interfaceC1028dm;
    }

    @Override // a.InterfaceC1028dm
    public final float K(long j) {
        return this.f988a.K(j);
    }

    @Override // a.InterfaceC1028dm
    public final int Q(float f) {
        return this.f988a.Q(f);
    }

    @Override // a.InterfaceC1028dm
    public final float a() {
        return this.f988a.a();
    }

    @Override // a.InterfaceC1028dm
    public final long a0(long j) {
        return this.f988a.a0(j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(InterfaceC1567ki interfaceC1567ki) {
        OR or;
        QR qr;
        if (interfaceC1567ki instanceof OR) {
            or = (OR) interfaceC1567ki;
            int i = or.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                or.d = i - Integer.MIN_VALUE;
            } else {
                or = new OR(this, interfaceC1567ki);
            }
        } else {
            or = new OR(this, interfaceC1567ki);
        }
        Object obj = or.b;
        EnumC0684Yi enumC0684Yi = EnumC0684Yi.f1459a;
        int i2 = or.d;
        if (i2 == 0) {
            AbstractC2439vx.F(obj);
            or.f873a = this;
            or.d = 1;
            if (this.d.d(or, null) == enumC0684Yi) {
                return enumC0684Yi;
            }
            qr = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qr = or.f873a;
            AbstractC2439vx.F(obj);
        }
        qr.b = false;
        qr.c = false;
        return C2258tb0.f2566a;
    }

    @Override // a.InterfaceC1028dm
    public final float c0(long j) {
        return this.f988a.c0(j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(InterfaceC1567ki interfaceC1567ki) {
        PR pr;
        QR qr;
        if (interfaceC1567ki instanceof PR) {
            pr = (PR) interfaceC1567ki;
            int i = pr.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                pr.d = i - Integer.MIN_VALUE;
            } else {
                pr = new PR(this, interfaceC1567ki);
            }
        } else {
            pr = new PR(this, interfaceC1567ki);
        }
        Object obj = pr.b;
        EnumC0684Yi enumC0684Yi = EnumC0684Yi.f1459a;
        int i2 = pr.d;
        if (i2 == 0) {
            AbstractC2439vx.F(obj);
            if (this.b || this.c) {
                qr = this;
            } else {
                pr.f929a = this;
                pr.d = 1;
                if (this.d.d(pr, null) == enumC0684Yi) {
                    return enumC0684Yi;
                }
                qr = this;
            }
            return Boolean.valueOf(qr.b);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        qr = pr.f929a;
        AbstractC2439vx.F(obj);
        qr.d.f(null);
        return Boolean.valueOf(qr.b);
    }

    @Override // a.InterfaceC1028dm
    public final float i() {
        return this.f988a.i();
    }

    @Override // a.InterfaceC1028dm
    public final long l0(float f) {
        return this.f988a.l0(f);
    }

    @Override // a.InterfaceC1028dm
    public final float s0(int i) {
        return this.f988a.s0(i);
    }

    @Override // a.InterfaceC1028dm
    public final long v(float f) {
        return this.f988a.v(f);
    }

    @Override // a.InterfaceC1028dm
    public final long w(long j) {
        return this.f988a.w(j);
    }

    @Override // a.InterfaceC1028dm
    public final float w0(float f) {
        return this.f988a.w0(f);
    }

    @Override // a.InterfaceC1028dm
    public final float z(float f) {
        return this.f988a.z(f);
    }
}
