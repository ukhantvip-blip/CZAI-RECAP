package a;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;

/* JADX INFO: renamed from: a.Wg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0630Wg extends View.DragShadowBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1028dm f1350a;
    public final long b;
    public final InterfaceC0721Zt c;

    public C0630Wg(C1105em c1105em, long j, InterfaceC0721Zt interfaceC0721Zt) {
        this.f1350a = c1105em;
        this.b = j;
        this.c = interfaceC0721Zt;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(Canvas canvas) {
        C1406id c1406id = new C1406id();
        YA ya = YA.f1432a;
        Canvas canvas2 = A4.f112a;
        C2685z4 c2685z4 = new C2685z4();
        c2685z4.f2874a = canvas;
        C1328hd c1328hd = c1406id.f1968a;
        InterfaceC1028dm interfaceC1028dm = c1328hd.f1919a;
        YA ya2 = c1328hd.b;
        InterfaceC1250gd interfaceC1250gd = c1328hd.c;
        long j = c1328hd.d;
        c1328hd.f1919a = this.f1350a;
        c1328hd.b = ya;
        c1328hd.c = c2685z4;
        c1328hd.d = this.b;
        c2685z4.l();
        this.c.invoke(c1406id);
        c2685z4.k();
        c1328hd.f1919a = interfaceC1028dm;
        c1328hd.b = ya2;
        c1328hd.c = interfaceC1250gd;
        c1328hd.d = j;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(Point point, Point point2) {
        long j = this.b;
        float fD = C1047e20.d(j);
        InterfaceC1028dm interfaceC1028dm = this.f1350a;
        point.set(interfaceC1028dm.Q(interfaceC1028dm.w0(fD)), interfaceC1028dm.Q(interfaceC1028dm.w0(C1047e20.b(j))));
        point2.set(point.x / 2, point.y / 2);
    }
}
