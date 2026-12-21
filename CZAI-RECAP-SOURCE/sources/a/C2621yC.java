package a;

import androidx.media3.common.util.Log;

/* JADX INFO: renamed from: a.yC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2621yC {
    public static final long m = AbstractC2438vw.d(Log.LOG_LEVEL_OFF, Log.LOG_LEVEL_OFF);
    public static final /* synthetic */ int n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0658Xi f2829a;
    public InterfaceC2121rr b;
    public InterfaceC2121rr c;
    public final C1311hP d;
    public final C1311hP e;
    public long f;
    public final C1212g7 g;
    public final C1212g7 h;
    public final C1311hP i;
    public final C1000dP j;
    public final C2153sC k;
    public long l;

    public C2621yC(InterfaceC0658Xi interfaceC0658Xi) {
        this.f2829a = interfaceC0658Xi;
        Boolean bool = Boolean.FALSE;
        H3 h3 = H3.W;
        this.d = AbstractC0673Xx.O(bool, h3);
        this.e = AbstractC0673Xx.O(bool, h3);
        long j = m;
        this.f = j;
        long j2 = C0725Zx.b;
        Object obj = null;
        int i = 12;
        this.g = new C1212g7(new C0725Zx(j2), AbstractC2027qc0.g, obj, i);
        this.h = new C1212g7(Float.valueOf(1.0f), AbstractC2027qc0.f2403a, obj, i);
        this.i = AbstractC0673Xx.O(new C0725Zx(j2), h3);
        this.j = AbstractC2438vw.g0(1.0f);
        this.k = new C2153sC(this, 1);
        this.l = j;
    }

    public final void a(long j) {
        InterfaceC2121rr interfaceC2121rr = this.c;
        if (interfaceC2121rr == null) {
            return;
        }
        long j2 = ((C0725Zx) this.i.getValue()).f1523a;
        long jD = AbstractC2438vw.d(((int) (j2 >> 32)) - ((int) (j >> 32)), ((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L)));
        d(jD);
        c(true);
        AbstractC0129Cy.D(this.f2829a, null, null, new C2309uC(this, interfaceC2121rr, jD, null), 3);
    }

    public final void b(boolean z) {
        this.e.setValue(Boolean.valueOf(z));
    }

    public final void c(boolean z) {
        this.d.setValue(Boolean.valueOf(z));
    }

    public final void d(long j) {
        this.i.setValue(new C0725Zx(j));
    }

    public final void e() {
        boolean zBooleanValue = ((Boolean) this.d.getValue()).booleanValue();
        InterfaceC0658Xi interfaceC0658Xi = this.f2829a;
        if (zBooleanValue) {
            c(false);
            AbstractC0129Cy.D(interfaceC0658Xi, null, null, new C2465wC(this, null), 3);
        }
        if (((Boolean) this.e.getValue()).booleanValue()) {
            b(false);
            AbstractC0129Cy.D(interfaceC0658Xi, null, null, new C2543xC(this, null), 3);
        }
        d(C0725Zx.b);
        this.f = m;
        this.j.f(1.0f);
    }
}
