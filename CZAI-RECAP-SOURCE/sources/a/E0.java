package a;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class E0 implements EE {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(E0.class.getName());
    public static final Cf0 f;
    public static final Object g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f325a;
    public volatile A0 b;
    public volatile D0 c;

    static {
        Cf0 c0;
        try {
            c0 = new B0(AtomicReferenceFieldUpdater.newUpdater(D0.class, Thread.class, CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY), AtomicReferenceFieldUpdater.newUpdater(D0.class, D0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(E0.class, D0.class, "c"), AtomicReferenceFieldUpdater.newUpdater(E0.class, A0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(E0.class, Object.class, CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY));
            th = null;
        } catch (Throwable th) {
            th = th;
            c0 = new C0();
        }
        f = c0;
        if (th != null) {
            e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        g = new Object();
    }

    public static void c(E0 e0) {
        D0 d0;
        A0 a0;
        A0 a1;
        A0 a2;
        do {
            d0 = e0.c;
        } while (!f.w(e0, d0, D0.c));
        while (true) {
            a0 = null;
            if (d0 == null) {
                break;
            }
            Thread thread = d0.f274a;
            if (thread != null) {
                d0.f274a = null;
                LockSupport.unpark(thread);
            }
            d0 = d0.b;
        }
        do {
            a1 = e0.b;
        } while (!f.u(e0, a1, A0.d));
        while (true) {
            a2 = a0;
            a0 = a1;
            if (a0 == null) {
                break;
            }
            a1 = a0.c;
            a0.c = a2;
        }
        while (a2 != null) {
            A0 a3 = a2.c;
            d(a2.f106a, a2.b);
            a2 = a3;
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof C2599y0) {
            Throwable th = ((C2599y0) obj).f2814a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof AbstractC2677z0) {
            ((AbstractC2677z0) obj).getClass();
            throw new ExecutionException((Throwable) null);
        }
        if (obj == g) {
            return null;
        }
        return obj;
    }

    @Override // a.EE
    public final void a(Runnable runnable, Executor executor) {
        A0 a0 = this.b;
        A0 a1 = A0.d;
        if (a0 != a1) {
            A0 a2 = new A0(runnable, executor);
            do {
                a2.c = a0;
                if (f.u(this, a0, a2)) {
                    return;
                } else {
                    a0 = this.b;
                }
            } while (a0 != a1);
        }
        d(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e3) {
                sb.append("FAILURE, cause=[");
                sb.append(e3.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        C2599y0 c2599y0;
        Object obj = this.f325a;
        if (obj != null) {
            return false;
        }
        if (d) {
            c2599y0 = new C2599y0(z, new CancellationException("Future.cancel() was called."));
        } else {
            c2599y0 = z ? C2599y0.b : C2599y0.c;
        }
        if (!f.v(this, obj, c2599y0)) {
            return false;
        }
        c(this);
        return true;
    }

    public final void f(D0 d0) {
        d0.f274a = null;
        while (true) {
            D0 d1 = this.c;
            if (d1 == D0.c) {
                return;
            }
            D0 d2 = null;
            while (d1 != null) {
                D0 d3 = d1.b;
                if (d1.f274a != null) {
                    d2 = d1;
                } else if (d2 != null) {
                    d2.b = d3;
                    if (d2.f274a == null) {
                    }
                } else if (!f.w(this, d1, d3)) {
                }
                d1 = d3;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f325a;
        if (obj != null) {
            return e(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            D0 d0 = this.c;
            D0 d1 = D0.c;
            if (d0 != d1) {
                D0 d2 = new D0();
                while (true) {
                    Cf0 cf0 = f;
                    cf0.R(d2, d0);
                    if (cf0.w(this, d0, d2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                f(d2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f325a;
                            if (obj2 != null) {
                                return e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        f(d2);
                        break;
                    }
                    d0 = this.c;
                    if (d0 == d1) {
                    }
                }
            }
            return e(this.f325a);
        }
        while (nanos > 0) {
            Object obj3 = this.f325a;
            if (obj3 != null) {
                return e(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbS = LM.s("Waited ", j, " ");
        sbS.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbS.toString();
        if (nanos + 1000 < 0) {
            String strK = AbstractC2146s70.k(string3, " (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strK2 = strK + jConvert + " " + lowerCase;
                if (z) {
                    strK2 = AbstractC2146s70.k(strK2, ",");
                }
                strK = AbstractC2146s70.k(strK2, " ");
            }
            if (z) {
                strK = strK + nanos2 + " nanoseconds ";
            }
            string3 = AbstractC2146s70.k(strK, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(AbstractC2146s70.k(string3, " but future completed as timeout expired"));
        }
        throw new TimeoutException(J7.j(string3, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f325a instanceof C2599y0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f325a != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f325a instanceof C2599y0) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e2) {
                str = "Exception thrown from implementation: " + e2.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                b(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f325a;
            if (obj2 != null) {
                return e(obj2);
            }
            D0 d0 = this.c;
            D0 d1 = D0.c;
            if (d0 != d1) {
                D0 d2 = new D0();
                do {
                    Cf0 cf0 = f;
                    cf0.R(d2, d0);
                    if (cf0.w(this, d0, d2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f325a;
                            } else {
                                f(d2);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return e(obj);
                    }
                    d0 = this.c;
                } while (d0 != d1);
            }
            return e(this.f325a);
        }
        throw new InterruptedException();
    }
}
