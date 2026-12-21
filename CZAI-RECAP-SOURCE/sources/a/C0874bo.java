package a;

import android.view.KeyEvent;

/* JADX INFO: renamed from: a.bo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0874bo implements InterfaceC0906cA {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC0721Zt f1627a;

    @Override // a.InterfaceC0906cA
    public int m(KeyEvent keyEvent) {
        C0597Uz c0597Uz = new C0597Uz(keyEvent);
        InterfaceC0721Zt interfaceC0721Zt = this.f1627a;
        if (!((Boolean) interfaceC0721Zt.invoke(c0597Uz)).booleanValue() || !keyEvent.isShiftPressed()) {
            if (((Boolean) interfaceC0721Zt.invoke(new C0597Uz(keyEvent))).booleanValue()) {
                long jV = AbstractC0649Wz.v(keyEvent);
                if (!(C0493Qz.a(jV, AbstractC1068eG.b) ? true : C0493Qz.a(jV, AbstractC1068eG.q))) {
                    if (!C0493Qz.a(jV, AbstractC1068eG.d)) {
                        if (!C0493Qz.a(jV, AbstractC1068eG.f)) {
                            if (C0493Qz.a(jV, AbstractC1068eG.f1758a)) {
                                return 26;
                            }
                            if (!C0493Qz.a(jV, AbstractC1068eG.e)) {
                                return C0493Qz.a(jV, AbstractC1068eG.g) ? 46 : 0;
                            }
                        }
                        return 19;
                    }
                    return 18;
                }
                return 17;
            }
            if (keyEvent.isCtrlPressed()) {
                return 0;
            }
            if (keyEvent.isShiftPressed()) {
                long jE = AbstractC2438vw.e(keyEvent.getKeyCode());
                if (C0493Qz.a(jE, AbstractC1068eG.i)) {
                    return 27;
                }
                if (C0493Qz.a(jE, AbstractC1068eG.j)) {
                    return 28;
                }
                if (C0493Qz.a(jE, AbstractC1068eG.k)) {
                    return 29;
                }
                if (C0493Qz.a(jE, AbstractC1068eG.l)) {
                    return 30;
                }
                if (C0493Qz.a(jE, AbstractC1068eG.m)) {
                    return 31;
                }
                if (C0493Qz.a(jE, AbstractC1068eG.n)) {
                    return 32;
                }
                if (C0493Qz.a(jE, AbstractC1068eG.o)) {
                    return 39;
                }
                if (C0493Qz.a(jE, AbstractC1068eG.p)) {
                    return 40;
                }
                if (!C0493Qz.a(jE, AbstractC1068eG.q)) {
                    return 0;
                }
            } else {
                long jE2 = AbstractC2438vw.e(keyEvent.getKeyCode());
                if (C0493Qz.a(jE2, AbstractC1068eG.i)) {
                    return 1;
                }
                if (C0493Qz.a(jE2, AbstractC1068eG.j)) {
                    return 2;
                }
                if (C0493Qz.a(jE2, AbstractC1068eG.k)) {
                    return 11;
                }
                if (C0493Qz.a(jE2, AbstractC1068eG.l)) {
                    return 12;
                }
                if (C0493Qz.a(jE2, AbstractC1068eG.m)) {
                    return 13;
                }
                if (C0493Qz.a(jE2, AbstractC1068eG.n)) {
                    return 14;
                }
                if (C0493Qz.a(jE2, AbstractC1068eG.o)) {
                    return 7;
                }
                if (C0493Qz.a(jE2, AbstractC1068eG.p)) {
                    return 8;
                }
                if (C0493Qz.a(jE2, AbstractC1068eG.r)) {
                    return 44;
                }
                if (C0493Qz.a(jE2, AbstractC1068eG.s)) {
                    return 20;
                }
                if (C0493Qz.a(jE2, AbstractC1068eG.t)) {
                    return 21;
                }
                if (!C0493Qz.a(jE2, AbstractC1068eG.u)) {
                    if (!C0493Qz.a(jE2, AbstractC1068eG.v)) {
                        if (!C0493Qz.a(jE2, AbstractC1068eG.w)) {
                            return C0493Qz.a(jE2, AbstractC1068eG.x) ? 45 : 0;
                        }
                        return 17;
                    }
                    return 19;
                }
            }
            return 18;
        }
        if (!C0493Qz.a(AbstractC2438vw.e(keyEvent.getKeyCode()), AbstractC1068eG.g)) {
            return 0;
        }
        return 47;
    }
}
