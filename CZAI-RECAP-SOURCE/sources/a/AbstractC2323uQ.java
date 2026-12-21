package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: renamed from: a.uQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2323uQ {
    public static void c(AbstractC2401vQ abstractC2401vQ, int i, int i2, float f) {
        long jD = AbstractC2438vw.d(i, i2);
        long j = abstractC2401vQ.e;
        int i3 = C0725Zx.c;
        abstractC2401vQ.o0(AbstractC2438vw.d(((int) (jD >> 32)) + ((int) (j >> 32)), ((int) (jD & 4294967295L)) + ((int) (j & 4294967295L))), f, null);
    }

    public static /* synthetic */ void d(AbstractC2323uQ abstractC2323uQ, AbstractC2401vQ abstractC2401vQ, int i, int i2) {
        abstractC2323uQ.getClass();
        c(abstractC2401vQ, i, i2, CrownDrawing.CENTER_Y_DP);
    }

    public static void e(AbstractC2401vQ abstractC2401vQ, long j, float f) {
        long j2 = abstractC2401vQ.e;
        int i = C0725Zx.c;
        abstractC2401vQ.o0(AbstractC2438vw.d(((int) (j >> 32)) + ((int) (j2 >> 32)), ((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L))), f, null);
    }

    public static /* synthetic */ void f(AbstractC2323uQ abstractC2323uQ, AbstractC2401vQ abstractC2401vQ, long j) {
        abstractC2323uQ.getClass();
        e(abstractC2401vQ, j, CrownDrawing.CENTER_Y_DP);
    }

    public static void g(AbstractC2323uQ abstractC2323uQ, AbstractC2401vQ abstractC2401vQ, int i, int i2) {
        abstractC2323uQ.getClass();
        long jD = AbstractC2438vw.d(i, i2);
        if (abstractC2323uQ.a() == YA.f1432a || abstractC2323uQ.b() == 0) {
            long j = abstractC2401vQ.e;
            int i3 = C0725Zx.c;
            abstractC2401vQ.o0(AbstractC2438vw.d(((int) (jD >> 32)) + ((int) (j >> 32)), ((int) (jD & 4294967295L)) + ((int) (j & 4294967295L))), CrownDrawing.CENTER_Y_DP, null);
        } else {
            int iB = abstractC2323uQ.b() - abstractC2401vQ.f2670a;
            int i4 = C0725Zx.c;
            long jD2 = AbstractC2438vw.d(iB - ((int) (jD >> 32)), (int) (jD & 4294967295L));
            long j2 = abstractC2401vQ.e;
            abstractC2401vQ.o0(AbstractC2438vw.d(((int) (jD2 >> 32)) + ((int) (j2 >> 32)), ((int) (jD2 & 4294967295L)) + ((int) (j2 & 4294967295L))), CrownDrawing.CENTER_Y_DP, null);
        }
    }

    public static void h(AbstractC2323uQ abstractC2323uQ, AbstractC2401vQ abstractC2401vQ, int i, int i2, C2032qf c2032qf, int i3) {
        InterfaceC0721Zt interfaceC0721Zt = c2032qf;
        if ((i3 & 8) != 0) {
            int i4 = AbstractC2479wQ.b;
            interfaceC0721Zt = SJ.D;
        }
        abstractC2323uQ.getClass();
        long jD = AbstractC2438vw.d(i, i2);
        if (abstractC2323uQ.a() == YA.f1432a || abstractC2323uQ.b() == 0) {
            long j = abstractC2401vQ.e;
            int i5 = C0725Zx.c;
            abstractC2401vQ.o0(AbstractC2438vw.d(((int) (jD >> 32)) + ((int) (j >> 32)), ((int) (jD & 4294967295L)) + ((int) (4294967295L & j))), CrownDrawing.CENTER_Y_DP, interfaceC0721Zt);
        } else {
            int iB = abstractC2323uQ.b() - abstractC2401vQ.f2670a;
            int i6 = C0725Zx.c;
            long jD2 = AbstractC2438vw.d(iB - ((int) (jD >> 32)), (int) (jD & 4294967295L));
            long j2 = abstractC2401vQ.e;
            abstractC2401vQ.o0(AbstractC2438vw.d(((int) (jD2 >> 32)) + ((int) (j2 >> 32)), ((int) (jD2 & 4294967295L)) + ((int) (4294967295L & j2))), CrownDrawing.CENTER_Y_DP, interfaceC0721Zt);
        }
    }

    public static void i(AbstractC2323uQ abstractC2323uQ, AbstractC2401vQ abstractC2401vQ, long j, InterfaceC0721Zt interfaceC0721Zt, int i) {
        if ((i & 4) != 0) {
            int i2 = AbstractC2479wQ.b;
            interfaceC0721Zt = SJ.D;
        }
        if (abstractC2323uQ.a() == YA.f1432a || abstractC2323uQ.b() == 0) {
            long j2 = abstractC2401vQ.e;
            int i3 = C0725Zx.c;
            abstractC2401vQ.o0(AbstractC2438vw.d(((int) (j >> 32)) + ((int) (j2 >> 32)), ((int) (j & 4294967295L)) + ((int) (4294967295L & j2))), CrownDrawing.CENTER_Y_DP, interfaceC0721Zt);
        } else {
            int iB = abstractC2323uQ.b() - abstractC2401vQ.f2670a;
            int i4 = C0725Zx.c;
            long jD = AbstractC2438vw.d(iB - ((int) (j >> 32)), (int) (j & 4294967295L));
            long j3 = abstractC2401vQ.e;
            abstractC2401vQ.o0(AbstractC2438vw.d(((int) (jD >> 32)) + ((int) (j3 >> 32)), ((int) (jD & 4294967295L)) + ((int) (4294967295L & j3))), CrownDrawing.CENTER_Y_DP, interfaceC0721Zt);
        }
    }

    public static void j(AbstractC2401vQ abstractC2401vQ, int i, int i2, float f, InterfaceC0721Zt interfaceC0721Zt) {
        long jD = AbstractC2438vw.d(i, i2);
        long j = abstractC2401vQ.e;
        int i3 = C0725Zx.c;
        abstractC2401vQ.o0(AbstractC2438vw.d(((int) (jD >> 32)) + ((int) (j >> 32)), ((int) (jD & 4294967295L)) + ((int) (j & 4294967295L))), f, interfaceC0721Zt);
    }

    public static /* synthetic */ void k(AbstractC2323uQ abstractC2323uQ, AbstractC2401vQ abstractC2401vQ, int i, int i2, InterfaceC0721Zt interfaceC0721Zt, int i3) {
        if ((i3 & 8) != 0) {
            int i4 = AbstractC2479wQ.b;
            interfaceC0721Zt = SJ.D;
        }
        abstractC2323uQ.getClass();
        j(abstractC2401vQ, i, i2, CrownDrawing.CENTER_Y_DP, interfaceC0721Zt);
    }

    public static void l(AbstractC2401vQ abstractC2401vQ, long j, float f, InterfaceC0721Zt interfaceC0721Zt) {
        long j2 = abstractC2401vQ.e;
        int i = C0725Zx.c;
        abstractC2401vQ.o0(AbstractC2438vw.d(((int) (j >> 32)) + ((int) (j2 >> 32)), ((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L))), f, interfaceC0721Zt);
    }

    public static /* synthetic */ void m(AbstractC2323uQ abstractC2323uQ, AbstractC2401vQ abstractC2401vQ, long j, InterfaceC0721Zt interfaceC0721Zt, int i) {
        if ((i & 4) != 0) {
            int i2 = AbstractC2479wQ.b;
            interfaceC0721Zt = SJ.D;
        }
        abstractC2323uQ.getClass();
        l(abstractC2401vQ, j, CrownDrawing.CENTER_Y_DP, interfaceC0721Zt);
    }

    public abstract YA a();

    public abstract int b();
}
