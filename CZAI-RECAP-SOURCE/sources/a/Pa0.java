package a;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class Pa0 extends AtomicReference implements Runnable {
    public static final RunnableC0508Ro c = new RunnableC0508Ro(1);
    public static final RunnableC0508Ro d = new RunnableC0508Ro(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Callable f937a;
    public final /* synthetic */ Qa0 b;

    public Pa0(Qa0 qa0, Callable callable) {
        this.b = qa0;
        callable.getClass();
        this.f937a = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        RunnableC2596xy runnableC2596xy = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof RunnableC2596xy;
            RunnableC0508Ro runnableC0508Ro = d;
            if (!z2 && runnable != runnableC0508Ro) {
                break;
            }
            if (z2) {
                runnableC2596xy = (RunnableC2596xy) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == runnableC0508Ro || compareAndSet(runnable, runnableC0508Ro)) {
                z = Thread.interrupted() || z;
                LockSupport.park(runnableC2596xy);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        Thread threadCurrentThread = Thread.currentThread();
        if (compareAndSet(null, threadCurrentThread)) {
            Qa0 qa0 = this.b;
            boolean z = !qa0.isDone();
            RunnableC0508Ro runnableC0508Ro = c;
            if (z) {
                try {
                    objCall = this.f937a.call();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, runnableC0508Ro)) {
                            a(threadCurrentThread);
                        }
                        if (z) {
                            qa0.l(th);
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        if (!compareAndSet(threadCurrentThread, runnableC0508Ro)) {
                            a(threadCurrentThread);
                        }
                        if (z) {
                            qa0.getClass();
                            if (N.f.p(qa0, null, N.g)) {
                                N.e(qa0, false);
                            }
                        }
                        throw th2;
                    }
                }
            } else {
                objCall = null;
            }
            if (!compareAndSet(threadCurrentThread, runnableC0508Ro)) {
                a(threadCurrentThread);
            }
            if (z) {
                qa0.getClass();
                if (objCall == null) {
                    objCall = N.g;
                }
                if (N.f.p(qa0, null, objCall)) {
                    N.e(qa0, false);
                }
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == c) {
            str = "running=[DONE]";
        } else if (runnable instanceof RunnableC2596xy) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        StringBuilder sbN = AbstractC0329Kq.n(str, ", ");
        sbN.append(this.f937a.toString());
        return sbN.toString();
    }
}
