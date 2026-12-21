package a;

/* JADX INFO: loaded from: classes.dex */
public final class EC implements KH {
    public static final CC g = new CC();
    public final FC b;
    public final C0391Nb c;
    public final boolean d;
    public final YA e;
    public final EnumC2242tN f;

    public EC(FC fc, C0391Nb c0391Nb, boolean z, YA ya, EnumC2242tN enumC2242tN) {
        this.b = fc;
        this.c = c0391Nb;
        this.d = z;
        this.e = ya;
        this.f = enumC2242tN;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    public final boolean c(BC bc, int i) {
        boolean z;
        boolean zC = Cf0.C(i, 5) ? true : Cf0.C(i, 6);
        EnumC2242tN enumC2242tN = this.f;
        if (!zC) {
            if (!(Cf0.C(i, 3) ? true : Cf0.C(i, 4))) {
                if (!(Cf0.C(i, 1) ? true : Cf0.C(i, 2))) {
                    throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction".toString());
                }
            } else if (enumC2242tN == EnumC2242tN.f2553a) {
                z = true;
            }
            z = false;
        } else if (enumC2242tN == EnumC2242tN.b) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        if (e(i)) {
            if (bc.b < this.b.a() - 1) {
                return true;
            }
        } else if (bc.f182a > 0) {
            return true;
        }
        return false;
    }

    public final boolean e(int i) {
        if (!Cf0.C(i, 1)) {
            if (Cf0.C(i, 2)) {
                return true;
            }
            boolean zC = Cf0.C(i, 5);
            boolean z = this.d;
            if (!zC) {
                if (!Cf0.C(i, 6)) {
                    boolean zC2 = Cf0.C(i, 3);
                    YA ya = this.e;
                    if (zC2) {
                        int iOrdinal = ya.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                throw new C2033qg();
                            }
                            if (!z) {
                                return true;
                            }
                        }
                    } else {
                        if (!Cf0.C(i, 4)) {
                            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction".toString());
                        }
                        int iOrdinal2 = ya.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 != 1) {
                                throw new C2033qg();
                            }
                        } else if (!z) {
                            return true;
                        }
                    }
                } else if (!z) {
                    return true;
                }
            }
            return z;
        }
        return false;
    }

    @Override // a.KH
    public final C1393iT getKey() {
        return AbstractC2723za.f2902a;
    }

    @Override // a.KH
    public final Object getValue() {
        return this;
    }
}
