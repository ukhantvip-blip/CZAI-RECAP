package a;

import com.recapai.app.ui.theme.CrownDrawing;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: renamed from: a.da0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1012da0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0837bJ f1722a;
    public final String b;
    public final C1311hP c;
    public final C1311hP d;
    public final C1155fP e;
    public final C1155fP f;
    public final C1311hP g;
    public final J30 h;
    public final J30 i;
    public final C1311hP j;
    public final C1649lm k;

    public C1012da0(C0837bJ c0837bJ, String str) {
        this.f1722a = c0837bJ;
        this.b = str;
        Object objB = b();
        H3 h3 = H3.W;
        this.c = AbstractC0673Xx.O(objB, h3);
        this.d = AbstractC0673Xx.O(new Z90(b(), b()), h3);
        this.e = AbstractC0569Tx.H(0L);
        this.f = AbstractC0569Tx.H(Long.MIN_VALUE);
        this.g = AbstractC0673Xx.O(Boolean.TRUE, h3);
        this.h = new J30();
        this.i = new J30();
        this.j = AbstractC0673Xx.O(Boolean.FALSE, h3);
        this.k = AbstractC0673Xx.p(new C7(this, 1));
    }

    public final void a(Object obj, InterfaceC1411ih interfaceC1411ih, int i) {
        int i2;
        C1800nh c1800nh = (C1800nh) interfaceC1411ih;
        c1800nh.c0(-1493585151);
        if ((i & 14) == 0) {
            i2 = (c1800nh.h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c1800nh.h(this) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c1800nh.H()) {
            c1800nh.V();
        } else if (!d()) {
            h(obj, c1800nh, i2 & WebSocketProtocol.PAYLOAD_SHORT);
            if (!AbstractC0155Dy.n(obj, b()) || this.f.d() != Long.MIN_VALUE || ((Boolean) this.g.getValue()).booleanValue()) {
                c1800nh.b0(1951115890);
                boolean zH = c1800nh.h(this);
                Object objQ = c1800nh.Q();
                if (zH || objQ == C1334hh.f1924a) {
                    objQ = new C0855ba0(this, null);
                    c1800nh.n0(objQ);
                }
                c1800nh.u(false);
                BG.i(c1800nh, (InterfaceC1035du) objQ, this);
            }
        }
        YT ytY = c1800nh.y();
        if (ytY != null) {
            ytY.d = new C0933ca0(this, obj, i, 0);
        }
    }

    public final Object b() {
        return this.f1722a.b.getValue();
    }

    public final Y90 c() {
        return (Y90) this.d.getValue();
    }

    public final boolean d() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    public final void e(float f, long j) {
        long j2;
        C1155fP c1155fP = this.f;
        if (c1155fP.d() == Long.MIN_VALUE) {
            c1155fP.f(j);
            this.f1722a.f1599a.setValue(Boolean.TRUE);
        }
        this.g.setValue(Boolean.FALSE);
        long jD = j - c1155fP.d();
        C1155fP c1155fP2 = this.e;
        c1155fP2.f(jD);
        J30 j30 = this.h;
        int size = j30.size();
        boolean z = true;
        int i = 0;
        while (i < size) {
            C0776aa0 c0776aa0 = (C0776aa0) j30.get(i);
            boolean zBooleanValue = ((Boolean) c0776aa0.e.getValue()).booleanValue();
            C1311hP c1311hP = c0776aa0.e;
            if (zBooleanValue) {
                i = i;
            } else {
                long jD2 = c1155fP2.d();
                C1155fP c1155fP3 = c0776aa0.f;
                if (f > CrownDrawing.CENTER_Y_DP) {
                    float fD = (jD2 - c1155fP3.d()) / f;
                    if (!(!Float.isNaN(fD))) {
                        throw new IllegalStateException(("Duration scale adjusted time is NaN. Duration scale: " + f + ",playTimeNanos: " + jD2 + ", offsetTimeNanos: " + c1155fP3.d()).toString());
                    }
                    j2 = (long) fD;
                } else {
                    j2 = c0776aa0.b().h;
                }
                c0776aa0.h.setValue(c0776aa0.b().c(j2));
                c0776aa0.j = c0776aa0.b().g(j2);
                if (c0776aa0.b().i(j2)) {
                    c1311hP.setValue(Boolean.TRUE);
                    c1155fP3.f(0L);
                }
            }
            if (!((Boolean) c1311hP.getValue()).booleanValue()) {
                z = false;
            }
            i++;
        }
        J30 j31 = this.i;
        int size2 = j31.size();
        for (int i2 = 0; i2 < size2; i2++) {
            C1012da0 c1012da0 = (C1012da0) j31.get(i2);
            if (!AbstractC0155Dy.n(c1012da0.c.getValue(), c1012da0.b())) {
                c1012da0.e(f, c1155fP2.d());
            }
            if (!AbstractC0155Dy.n(c1012da0.c.getValue(), c1012da0.b())) {
                z = false;
            }
        }
        if (z) {
            f();
        }
    }

    public final void f() {
        this.f.f(Long.MIN_VALUE);
        C0837bJ c0837bJ = this.f1722a;
        if (c0837bJ instanceof C0837bJ) {
            c0837bJ.b.setValue(this.c.getValue());
        }
        this.e.f(0L);
        c0837bJ.f1599a.setValue(Boolean.FALSE);
    }

    public final void g(Object obj, Object obj2) {
        this.f.f(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        C0837bJ c0837bJ = this.f1722a;
        c0837bJ.f1599a.setValue(bool);
        boolean zD = d();
        C1311hP c1311hP = this.c;
        if (!zD || !AbstractC0155Dy.n(b(), obj) || !AbstractC0155Dy.n(c1311hP.getValue(), obj2)) {
            if (!AbstractC0155Dy.n(b(), obj) && (c0837bJ instanceof C0837bJ)) {
                c0837bJ.b.setValue(obj);
            }
            c1311hP.setValue(obj2);
            this.j.setValue(Boolean.TRUE);
            this.d.setValue(new Z90(obj, obj2));
        }
        J30 j30 = this.i;
        int size = j30.size();
        for (int i = 0; i < size; i++) {
            C1012da0 c1012da0 = (C1012da0) j30.get(i);
            AbstractC0155Dy.s(c1012da0, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (c1012da0.d()) {
                c1012da0.g(c1012da0.b(), c1012da0.c.getValue());
            }
        }
        J30 j31 = this.h;
        int size2 = j31.size();
        for (int i2 = 0; i2 < size2; i2++) {
            C0776aa0 c0776aa0 = (C0776aa0) j31.get(i2);
            c0776aa0.h.setValue(c0776aa0.b().c(0L));
            c0776aa0.j = c0776aa0.b().g(0L);
        }
    }

    public final void h(Object obj, InterfaceC1411ih interfaceC1411ih, int i) {
        C1800nh c1800nh = (C1800nh) interfaceC1411ih;
        c1800nh.c0(-583974681);
        int i2 = (i & 14) == 0 ? (c1800nh.h(obj) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i2 |= c1800nh.h(this) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c1800nh.H()) {
            c1800nh.V();
        } else if (!d()) {
            C1311hP c1311hP = this.c;
            if (!AbstractC0155Dy.n(c1311hP.getValue(), obj)) {
                this.d.setValue(new Z90(c1311hP.getValue(), obj));
                if (!AbstractC0155Dy.n(b(), c1311hP.getValue())) {
                    C0837bJ c0837bJ = this.f1722a;
                    if (!(c0837bJ instanceof C0837bJ)) {
                        throw new IllegalStateException("Can only update the current state with MutableTransitionState".toString());
                    }
                    c0837bJ.b.setValue(c1311hP.getValue());
                }
                c1311hP.setValue(obj);
                if (!(this.f.d() != Long.MIN_VALUE)) {
                    this.g.setValue(Boolean.TRUE);
                }
                J30 j30 = this.h;
                int size = j30.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((C0776aa0) j30.get(i3)).g.setValue(Boolean.TRUE);
                }
            }
        }
        YT ytY = c1800nh.y();
        if (ytY != null) {
            ytY.d = new C0933ca0(this, obj, i, 1);
        }
    }

    public final String toString() {
        J30 j30 = this.h;
        int size = j30.size();
        String str = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            str = str + ((C0776aa0) j30.get(i)) + ", ";
        }
        return str;
    }
}
