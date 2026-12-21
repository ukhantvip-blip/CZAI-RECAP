package a;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class Qa0 extends N implements RunnableFuture, H {
    public volatile Pa0 h;

    public Qa0(Callable callable) {
        this.h = new Pa0(this, callable);
    }

    @Override // a.N
    public final void c() {
        Pa0 pa0;
        Object obj = this.f791a;
        if ((obj instanceof A) && ((A) obj).f105a && (pa0 = this.h) != null) {
            RunnableC0508Ro runnableC0508Ro = Pa0.d;
            RunnableC0508Ro runnableC0508Ro2 = Pa0.c;
            Runnable runnable = (Runnable) pa0.get();
            if (runnable instanceof Thread) {
                RunnableC2596xy runnableC2596xy = new RunnableC2596xy(pa0);
                RunnableC2596xy.a(runnableC2596xy, Thread.currentThread());
                if (pa0.compareAndSet(runnable, runnableC2596xy)) {
                    try {
                        ((Thread) runnable).interrupt();
                        if (((Runnable) pa0.getAndSet(runnableC0508Ro2)) == runnableC0508Ro) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) pa0.getAndSet(runnableC0508Ro2)) == runnableC0508Ro) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th;
                    }
                }
            }
        }
        this.h = null;
    }

    @Override // a.N, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f791a instanceof A;
    }

    @Override // a.N
    public final String j() {
        Pa0 pa0 = this.h;
        if (pa0 == null) {
            return super.j();
        }
        return "task=[" + pa0 + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        Pa0 pa0 = this.h;
        if (pa0 != null) {
            pa0.run();
        }
        this.h = null;
    }
}
