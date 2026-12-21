package a;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class G6 extends AbstractC0450Pi {
    public static final B60 m = AbstractC0673Xx.L(I1.p);
    public static final C2 n = new C2(4);
    public final Choreographer b;
    public final Handler c;
    public boolean h;
    public boolean j;
    public final I6 l;
    public final Object d = new Object();
    public final V8 e = new V8();
    public List f = new ArrayList();
    public List g = new ArrayList();
    public final F6 k = new F6(this);

    public G6(Choreographer choreographer, Handler handler) {
        this.b = choreographer;
        this.c = handler;
        this.l = new I6(choreographer, this);
    }

    public static final void I(G6 g6) {
        Runnable runnable;
        boolean z;
        do {
            synchronized (g6.d) {
                V8 v8 = g6.e;
                runnable = (Runnable) (v8.isEmpty() ? null : v8.u());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (g6.d) {
                    V8 v9 = g6.e;
                    runnable = (Runnable) (v9.isEmpty() ? null : v9.u());
                }
            }
            synchronized (g6.d) {
                if (g6.e.isEmpty()) {
                    z = false;
                    g6.h = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }

    @Override // a.AbstractC0450Pi
    public final void F(InterfaceC0372Mi interfaceC0372Mi, Runnable runnable) {
        synchronized (this.d) {
            this.e.j(runnable);
            if (!this.h) {
                this.h = true;
                this.c.post(this.k);
                if (!this.j) {
                    this.j = true;
                    this.b.postFrameCallback(this.k);
                }
            }
        }
    }
}
