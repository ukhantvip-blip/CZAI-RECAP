package a;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class A80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f121a;
    public final G8 b;
    public final Executor c;
    public boolean d;
    public InterfaceC0721Zt e;
    public InterfaceC0721Zt f;
    public C2148s80 g;
    public C0153Dw h;
    public final ArrayList i;
    public final EB j;
    public Rect k;
    public final C2425vj l;
    public final C1149fJ m;
    public G4 n;

    public A80(View view, InterfaceC2090rR interfaceC2090rR) {
        G8 g8 = new G8(view);
        ExecutorC1956ph executorC1956ph = new ExecutorC1956ph(Choreographer.getInstance(), 3);
        this.f121a = view;
        this.b = g8;
        this.c = executorC1956ph;
        this.e = C2060r30.s;
        this.f = C2060r30.t;
        this.g = new C2148s80(4, N80.b, "");
        this.h = C0153Dw.f;
        this.i = new ArrayList();
        FD[] fdArr = FD.f393a;
        this.j = AbstractC0673Xx.K(new HO(this, 17));
        this.l = new C2425vj(interfaceC2090rR, g8);
        this.m = new C1149fJ(new EnumC2694z80[16]);
    }

    public final void a(EnumC2694z80 enumC2694z80) {
        this.m.c(enumC2694z80);
        if (this.n == null) {
            G4 g4 = new G4(this, 17);
            this.c.execute(g4);
            this.n = g4;
        }
    }
}
