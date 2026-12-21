package a;

import android.view.Choreographer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class F6 implements Choreographer.FrameCallback, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G6 f384a;

    public F6(G6 g6) {
        this.f384a = g6;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.f384a.c.removeCallbacks(this);
        G6.I(this.f384a);
        G6 g6 = this.f384a;
        synchronized (g6.d) {
            if (g6.j) {
                g6.j = false;
                List list = g6.f;
                g6.f = g6.g;
                g6.g = list;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((Choreographer.FrameCallback) list.get(i)).doFrame(j);
                }
                list.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        G6.I(this.f384a);
        G6 g6 = this.f384a;
        synchronized (g6.d) {
            if (g6.f.isEmpty()) {
                g6.b.removeFrameCallback(this);
                g6.j = false;
            }
        }
    }
}
