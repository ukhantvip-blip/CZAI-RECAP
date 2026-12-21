package a;

/* JADX INFO: loaded from: classes.dex */
public final class K00 extends I {
    public final boolean m(Object obj) {
        if (obj == null) {
            obj = N.g;
        }
        if (!N.f.p(this, null, obj)) {
            return false;
        }
        N.e(this, false);
        return true;
    }

    public final boolean n(EE ee) {
        C c;
        ee.getClass();
        Object obj = this.f791a;
        if (obj == null) {
            if (ee.isDone()) {
                if (!N.f.p(this, null, N.h(ee))) {
                    return false;
                }
                N.e(this, false);
            } else {
                F f = new F(this, ee);
                if (N.f.p(this, null, f)) {
                    try {
                        ee.a(f, EnumC0221Gm.f478a);
                    } catch (Throwable th) {
                        try {
                            c = new C(th);
                        } catch (Error | Exception unused) {
                            c = C.b;
                        }
                        N.f.p(this, f, c);
                    }
                } else {
                    obj = this.f791a;
                }
            }
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        ee.cancel(((A) obj).f105a);
        return false;
    }
}
