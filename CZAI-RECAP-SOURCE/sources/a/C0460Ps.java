package a;

/* JADX INFO: renamed from: a.Ps, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0460Ps {
    public static final C0460Ps b = new C0460Ps();
    public static final C0460Ps c = new C0460Ps();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1149fJ f956a = new C1149fJ(new InterfaceC0486Qs[16]);

    public final boolean a() {
        if (this == b) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n".toString());
        }
        if (this == c) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n".toString());
        }
        C1149fJ c1149fJ = this.f956a;
        if (!c1149fJ.l()) {
            throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n".toString());
        }
        int i = c1149fJ.c;
        if (i <= 0) {
            return false;
        }
        Object[] objArr = c1149fJ.f1812a;
        int i2 = 0;
        boolean z = false;
        do {
            FH fh = ((FH) ((InterfaceC0486Qs) objArr[i2])).f396a;
            if (!fh.n) {
                throw new IllegalStateException("visitChildren called on an unattached node".toString());
            }
            C1149fJ c1149fJ2 = new C1149fJ(new FH[16]);
            FH fh2 = fh.f;
            if (fh2 == null) {
                Cf0.h(c1149fJ2, fh);
            } else {
                c1149fJ2.c(fh2);
            }
            while (c1149fJ2.l()) {
                FH fhK = (FH) c1149fJ2.n(c1149fJ2.c - 1);
                if ((fhK.d & 1024) == 0) {
                    Cf0.h(c1149fJ2, fhK);
                } else {
                    while (fhK != null) {
                        if ((fhK.c & 1024) != 0) {
                            C1149fJ c1149fJ3 = null;
                            while (fhK != null) {
                                if (fhK instanceof C0590Us) {
                                    C0590Us c0590Us = (C0590Us) fhK;
                                    if (c0590Us.M0().f841a ? BG.E0(c0590Us) : AbstractC0673Xx.u(c0590Us, 7, C0403Nn.p)) {
                                        z = true;
                                        break;
                                    }
                                } else if (((fhK.c & 1024) != 0) && (fhK instanceof AbstractC0583Ul)) {
                                    int i3 = 0;
                                    for (FH fh3 = ((AbstractC0583Ul) fhK).q; fh3 != null; fh3 = fh3.f) {
                                        if ((fh3.c & 1024) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                fhK = fh3;
                                            } else {
                                                if (c1149fJ3 == null) {
                                                    c1149fJ3 = new C1149fJ(new FH[16]);
                                                }
                                                if (fhK != null) {
                                                    c1149fJ3.c(fhK);
                                                    fhK = null;
                                                }
                                                c1149fJ3.c(fh3);
                                            }
                                        }
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                fhK = Cf0.k(c1149fJ3);
                            }
                            break;
                        }
                        fhK = fhK.f;
                    }
                }
            }
            i2++;
        } while (i2 < i);
        return z;
    }
}
