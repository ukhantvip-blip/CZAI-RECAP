package a;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class N extends AbstractC2284ty implements EE {
    public static final boolean d;
    public static final C2466wD e;
    public static final Ua0 f;
    public static final Object g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f791a;
    public volatile D b;
    public volatile M c;

    static {
        boolean z;
        Ua0 g2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = new C2466wD();
        Throwable th = null;
        try {
            g2 = new L();
            e = null;
        } catch (Error | Exception e2) {
            e = e2;
            try {
                g2 = new E(AtomicReferenceFieldUpdater.newUpdater(M.class, Thread.class, CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY), AtomicReferenceFieldUpdater.newUpdater(M.class, M.class, "b"), AtomicReferenceFieldUpdater.newUpdater(N.class, M.class, "c"), AtomicReferenceFieldUpdater.newUpdater(N.class, D.class, "b"), AtomicReferenceFieldUpdater.newUpdater(N.class, Object.class, CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY));
            } catch (Error | Exception e3) {
                th = e3;
                g2 = new G();
            }
        }
        f = g2;
        if (th != null) {
            C2466wD c2466wD = e;
            Logger loggerA = c2466wD.a();
            Level level = Level.SEVERE;
            loggerA.log(level, "UnsafeAtomicHelper is broken!", e);
            c2466wD.a().log(level, "SafeAtomicHelper is broken!", th);
        }
        g = new Object();
    }

    public static void e(N n, boolean z) {
        D d2 = null;
        while (true) {
            n.getClass();
            for (M mF = f.F(n); mF != null; mF = mF.b) {
                Thread thread = mF.f739a;
                if (thread != null) {
                    mF.f739a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                z = false;
            }
            n.c();
            D d3 = d2;
            D dE = f.E(n);
            D d4 = d3;
            while (dE != null) {
                D d5 = dE.c;
                dE.c = d4;
                d4 = dE;
                dE = d5;
            }
            while (d4 != null) {
                d2 = d4.c;
                Runnable runnable = d4.f273a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof F) {
                    F f2 = (F) runnable;
                    n = f2.f373a;
                    if (n.f791a == f2) {
                        if (f.p(n, f2, h(f2.b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = d4.b;
                    Objects.requireNonNull(executor);
                    f(runnable, executor);
                }
                d4 = d2;
            }
            return;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e2) {
            e.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    public static Object g(Object obj) throws ExecutionException {
        if (obj instanceof A) {
            Throwable th = ((A) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof C) {
            throw new ExecutionException(((C) obj).f219a);
        }
        if (obj == g) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object h(EE ee) {
        Throwable th;
        if (ee instanceof H) {
            Object a2 = ((N) ee).f791a;
            if (a2 instanceof A) {
                A a3 = (A) a2;
                if (a3.f105a) {
                    a2 = a3.b != null ? new A(false, (RuntimeException) a3.b) : A.d;
                }
            }
            Objects.requireNonNull(a2);
            return a2;
        }
        if (ee instanceof AbstractC2284ty) {
            N n = (N) ((AbstractC2284ty) ee);
            n.getClass();
            if (n instanceof H) {
                Object obj = n.f791a;
                if (obj instanceof C) {
                    th = ((C) obj).f219a;
                } else {
                    th = null;
                }
            } else {
                th = null;
            }
            if (th != null) {
                return new C(th);
            }
        }
        boolean zIsCancelled = ee.isCancelled();
        if ((!d) && zIsCancelled) {
            A a4 = A.d;
            Objects.requireNonNull(a4);
            return a4;
        }
        try {
            Object objI = i(ee);
            if (!zIsCancelled) {
                return objI == null ? g : objI;
            }
            return new A(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + ee));
        } catch (Error e2) {
            e = e2;
            return new C(e);
        } catch (CancellationException e3) {
            if (zIsCancelled) {
                return new A(false, e3);
            }
            return new C(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + ee, e3));
        } catch (ExecutionException e4) {
            if (!zIsCancelled) {
                return new C(e4.getCause());
            }
            return new A(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + ee, e4));
        } catch (Exception e5) {
            e = e5;
            return new C(e);
        }
    }

    public static Object i(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    @Override // a.EE
    public void a(Runnable runnable, Executor executor) {
        D d2;
        D d3;
        if (!isDone() && (d2 = this.b) != (d3 = D.d)) {
            D d4 = new D(runnable, executor);
            do {
                d4.c = d2;
                if (f.o(this, d2, d4)) {
                    return;
                } else {
                    d2 = this.b;
                }
            } while (d2 != d3);
        }
        f(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        try {
            Object objI = i(this);
            sb.append("SUCCESS, result=[");
            d(sb, objI);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        } catch (Exception e3) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e3.getClass());
            sb.append(" thrown from get()]");
        }
    }

    public void c() {
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        A a2;
        Object obj = this.f791a;
        if (!(obj == null) && !(obj instanceof F)) {
            return false;
        }
        if (d) {
            a2 = new A(z, new CancellationException("Future.cancel() was called."));
        } else {
            a2 = z ? A.c : A.d;
            Objects.requireNonNull(a2);
        }
        N n = this;
        boolean z2 = false;
        while (true) {
            if (f.p(n, obj, a2)) {
                e(n, z);
                if (!(obj instanceof F)) {
                    return true;
                }
                EE ee = ((F) obj).b;
                if (!(ee instanceof H)) {
                    ee.cancel(z);
                    return true;
                }
                n = (N) ee;
                obj = n.f791a;
                if (!(obj == null) && !(obj instanceof F)) {
                    return true;
                }
                z2 = true;
            } else {
                obj = n.f791a;
                if (!(obj instanceof F)) {
                    return z2;
                }
            }
        }
    }

    public final void d(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b4 A[EDGE_INSN: B:56:0x00b4->B:36:0x007d BREAK  A[LOOP:0: B:21:0x0041->B:86:?]] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:63:0x0104  */
    /* JADX WARN: Code duplicated, block: B:67:0x010c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0110  */
    /* JADX WARN: Code duplicated, block: B:71:0x0127  */
    /* JADX WARN: Code duplicated, block: B:74:0x0133  */
    /* JADX WARN: Code duplicated, block: B:78:0x0153  */
    /* JADX WARN: Code duplicated, block: B:80:0x015f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00b4 -> B:36:0x007d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // java.util.concurrent.Future
    public java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.N.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public boolean isCancelled() {
        return this.f791a instanceof A;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.f791a;
        return (!(obj instanceof F)) & (obj != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String j() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void k(M m) {
        m.f739a = null;
        while (true) {
            M m2 = this.c;
            if (m2 == M.c) {
                return;
            }
            M m3 = null;
            while (m2 != null) {
                M m4 = m2.b;
                if (m2.f739a != null) {
                    m3 = m2;
                } else if (m3 != null) {
                    m3.b = m4;
                    if (m3.f739a == null) {
                    }
                } else if (!f.q(this, m2, m4)) {
                }
                m2 = m4;
            }
            return;
        }
    }

    public boolean l(Throwable th) {
        if (!f.p(this, null, new C(th))) {
            return false;
        }
        e(this, false);
        return true;
    }

    public final String toString() {
        String strJ;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.f791a;
            if (obj instanceof F) {
                sb.append(", setFuture=[");
                EE ee = ((F) obj).b;
                try {
                    if (ee == this) {
                        sb.append("this future");
                    } else {
                        sb.append(ee);
                    }
                } catch (Exception e2) {
                    e = e2;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                } catch (StackOverflowError e3) {
                    e = e3;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strJ = j();
                    if (strJ == null || strJ.isEmpty()) {
                        strJ = null;
                    }
                } catch (Exception | StackOverflowError e4) {
                    strJ = "Exception thrown from implementation: " + e4.getClass();
                }
                if (strJ != null) {
                    sb.append(", info=[");
                    sb.append(strJ);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                b(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f791a;
            if ((obj2 != null) & (!(obj2 instanceof F))) {
                return g(obj2);
            }
            M m = this.c;
            M m2 = M.c;
            if (m != m2) {
                M m3 = new M();
                do {
                    Ua0 ua0 = f;
                    ua0.R(m3, m);
                    if (ua0.q(this, m, m3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f791a;
                            } else {
                                k(m3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof F))));
                        return g(obj);
                    }
                    m = this.c;
                } while (m != m2);
            }
            Object obj3 = this.f791a;
            Objects.requireNonNull(obj3);
            return g(obj3);
        }
        throw new InterruptedException();
    }
}
