package a;

import androidx.media3.common.util.Log;
import com.recapai.app.data.support.RealSupportRepository;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: a.Ui, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0580Ui extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater j = AtomicIntegerFieldUpdater.newUpdater(C0580Ui.class, "workerCtl$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kf0 f1244a;
    public final NU b;
    public EnumC0606Vi c;
    public long d;
    public long e;
    public int f;
    public boolean g;
    public final /* synthetic */ ExecutorC0632Wi h;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public C0580Ui(ExecutorC0632Wi executorC0632Wi, int i) {
        this.h = executorC0632Wi;
        setDaemon(true);
        setContextClassLoader(executorC0632Wi.getClass().getClassLoader());
        this.f1244a = new kf0();
        this.b = new NU();
        this.c = EnumC0606Vi.d;
        this.nextParkedWorker = ExecutorC0632Wi.l;
        int iNanoTime = (int) System.nanoTime();
        this.f = iNanoTime == 0 ? 42 : iNanoTime;
        f(i);
    }

    public final AbstractRunnableC1757n70 a(boolean z) {
        AbstractRunnableC1757n70 abstractRunnableC1757n70E;
        AbstractRunnableC1757n70 abstractRunnableC1757n70E2;
        ExecutorC0632Wi executorC0632Wi;
        long j2;
        EnumC0606Vi enumC0606Vi = this.c;
        EnumC0606Vi enumC0606Vi2 = EnumC0606Vi.f1298a;
        AbstractRunnableC1757n70 abstractRunnableC1757n70 = null;
        kf0 kf0Var = this.f1244a;
        ExecutorC0632Wi executorC0632Wi2 = this.h;
        if (enumC0606Vi != enumC0606Vi2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC0632Wi.j;
            do {
                executorC0632Wi = this.h;
                j2 = atomicLongFieldUpdater.get(executorC0632Wi);
                if (((int) ((9223367638808264704L & j2) >> 42)) == 0) {
                    kf0Var.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kf0.b;
                        AbstractRunnableC1757n70 abstractRunnableC1757n71 = (AbstractRunnableC1757n70) atomicReferenceFieldUpdater.get(kf0Var);
                        if (abstractRunnableC1757n71 == null || abstractRunnableC1757n71.b.f2269a != 1) {
                            int i = kf0.d.get(kf0Var);
                            int i2 = kf0.c.get(kf0Var);
                            while (i != i2 && kf0.e.get(kf0Var) != 0) {
                                i2--;
                                AbstractRunnableC1757n70 abstractRunnableC1757n70C = kf0Var.c(i2, true);
                                if (abstractRunnableC1757n70C != null) {
                                    abstractRunnableC1757n70 = abstractRunnableC1757n70C;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(kf0Var, abstractRunnableC1757n71, null)) {
                                abstractRunnableC1757n70 = abstractRunnableC1757n71;
                                break loop1;
                            }
                        } while (atomicReferenceFieldUpdater.get(kf0Var) == abstractRunnableC1757n71);
                    }
                    if (abstractRunnableC1757n70 != null) {
                        return abstractRunnableC1757n70;
                    }
                    AbstractRunnableC1757n70 abstractRunnableC1757n72 = (AbstractRunnableC1757n70) executorC0632Wi2.f.d();
                    return abstractRunnableC1757n72 == null ? i(1) : abstractRunnableC1757n72;
                }
            } while (!ExecutorC0632Wi.j.compareAndSet(executorC0632Wi, j2, j2 - 4398046511104L));
            this.c = EnumC0606Vi.f1298a;
        }
        if (z) {
            boolean z2 = d(executorC0632Wi2.f1352a * 2) == 0;
            if (z2 && (abstractRunnableC1757n70E2 = e()) != null) {
                return abstractRunnableC1757n70E2;
            }
            kf0Var.getClass();
            AbstractRunnableC1757n70 abstractRunnableC1757n70B = (AbstractRunnableC1757n70) kf0.b.getAndSet(kf0Var, null);
            if (abstractRunnableC1757n70B == null) {
                abstractRunnableC1757n70B = kf0Var.b();
            }
            if (abstractRunnableC1757n70B != null) {
                return abstractRunnableC1757n70B;
            }
            if (!z2 && (abstractRunnableC1757n70E = e()) != null) {
                return abstractRunnableC1757n70E;
            }
        } else {
            AbstractRunnableC1757n70 abstractRunnableC1757n70E3 = e();
            if (abstractRunnableC1757n70E3 != null) {
                return abstractRunnableC1757n70E3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.f;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.f = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i5 & i6 : (i5 & Log.LOG_LEVEL_OFF) % i;
    }

    public final AbstractRunnableC1757n70 e() {
        int iD = d(2);
        ExecutorC0632Wi executorC0632Wi = this.h;
        if (iD == 0) {
            AbstractRunnableC1757n70 abstractRunnableC1757n70 = (AbstractRunnableC1757n70) executorC0632Wi.e.d();
            return abstractRunnableC1757n70 != null ? abstractRunnableC1757n70 : (AbstractRunnableC1757n70) executorC0632Wi.f.d();
        }
        AbstractRunnableC1757n70 abstractRunnableC1757n71 = (AbstractRunnableC1757n70) executorC0632Wi.f.d();
        return abstractRunnableC1757n71 != null ? abstractRunnableC1757n71 : (AbstractRunnableC1757n70) executorC0632Wi.e.d();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.h.d);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(EnumC0606Vi enumC0606Vi) {
        EnumC0606Vi enumC0606Vi2 = this.c;
        boolean z = enumC0606Vi2 == EnumC0606Vi.f1298a;
        if (z) {
            ExecutorC0632Wi.j.addAndGet(this.h, 4398046511104L);
        }
        if (enumC0606Vi2 != enumC0606Vi) {
            this.c = enumC0606Vi;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00df A[SYNTHETIC] */
    public final AbstractRunnableC1757n70 i(int i) {
        int i2;
        AbstractRunnableC1757n70 abstractRunnableC1757n70C;
        long j2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC0632Wi.j;
        ExecutorC0632Wi executorC0632Wi = this.h;
        int i3 = (int) (atomicLongFieldUpdater.get(executorC0632Wi) & 2097151);
        AbstractRunnableC1757n70 abstractRunnableC1757n70 = null;
        if (i3 < 2) {
            return null;
        }
        int iD = d(i3);
        int i4 = 0;
        long jMin = Long.MAX_VALUE;
        while (i4 < i3) {
            int i5 = iD + 1;
            if (i5 > i3) {
                i5 = 1;
            }
            C0580Ui c0580Ui = (C0580Ui) executorC0632Wi.g.b(i5);
            if (c0580Ui == null || c0580Ui == this) {
                i2 = i5;
            } else {
                kf0 kf0Var = c0580Ui.f1244a;
                if (i != 3) {
                    kf0Var.getClass();
                    int i6 = kf0.d.get(kf0Var);
                    int i7 = kf0.c.get(kf0Var);
                    boolean z = i == 1;
                    while (true) {
                        if (i6 != i7 && (!z || kf0.e.get(kf0Var) != 0)) {
                            int i8 = i6 + 1;
                            abstractRunnableC1757n70C = kf0Var.c(i6, z);
                            if (abstractRunnableC1757n70C != null) {
                                break;
                            }
                            i6 = i8;
                        } else {
                            abstractRunnableC1757n70C = abstractRunnableC1757n70;
                            break;
                        }
                    }
                } else {
                    abstractRunnableC1757n70C = kf0Var.b();
                }
                NU nu = this.b;
                if (abstractRunnableC1757n70C != null) {
                    nu.f820a = abstractRunnableC1757n70C;
                    i2 = i5;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kf0.b;
                        AbstractRunnableC1757n70 abstractRunnableC1757n71 = (AbstractRunnableC1757n70) atomicReferenceFieldUpdater.get(kf0Var);
                        if (abstractRunnableC1757n71 != null) {
                            if (((abstractRunnableC1757n71.b.f2269a == 1 ? 1 : 2) & i) != 0) {
                                AbstractC1991q70.f.getClass();
                                i2 = i5;
                                long jNanoTime = System.nanoTime() - abstractRunnableC1757n71.f2217a;
                                long j3 = AbstractC1991q70.b;
                                if (jNanoTime < j3) {
                                    j2 = j3 - jNanoTime;
                                    abstractRunnableC1757n70 = null;
                                    break;
                                }
                                while (true) {
                                    abstractRunnableC1757n70 = null;
                                    if (atomicReferenceFieldUpdater.compareAndSet(kf0Var, abstractRunnableC1757n71, null)) {
                                        nu.f820a = abstractRunnableC1757n71;
                                    } else if (atomicReferenceFieldUpdater.get(kf0Var) != abstractRunnableC1757n71) {
                                        i5 = i2;
                                        abstractRunnableC1757n70 = null;
                                    }
                                }
                            }
                        }
                        i2 = i5;
                        j2 = -2;
                        break;
                    }
                    if (j2 == -1) {
                        AbstractRunnableC1757n70 abstractRunnableC1757n72 = (AbstractRunnableC1757n70) nu.f820a;
                        nu.f820a = abstractRunnableC1757n70;
                        return abstractRunnableC1757n72;
                    }
                    if (j2 > 0) {
                        jMin = Math.min(jMin, j2);
                    }
                }
                j2 = -1;
                if (j2 == -1) {
                    AbstractRunnableC1757n70 abstractRunnableC1757n73 = (AbstractRunnableC1757n70) nu.f820a;
                    nu.f820a = abstractRunnableC1757n70;
                    return abstractRunnableC1757n73;
                }
                if (j2 > 0) {
                    jMin = Math.min(jMin, j2);
                }
            }
            i4++;
            iD = i2;
            abstractRunnableC1757n70 = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.e = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2 = false;
        loop0: while (true) {
            boolean z3 = z2;
            while (true) {
                ExecutorC0632Wi executorC0632Wi = this.h;
                executorC0632Wi.getClass();
                if (ExecutorC0632Wi.k.get(executorC0632Wi) == 0) {
                    EnumC0606Vi enumC0606Vi = this.c;
                    EnumC0606Vi enumC0606Vi2 = EnumC0606Vi.e;
                    if (enumC0606Vi == enumC0606Vi2) {
                        break loop0;
                    }
                    AbstractRunnableC1757n70 abstractRunnableC1757n70A = a(this.g);
                    long j2 = -2097152;
                    if (abstractRunnableC1757n70A != null) {
                        this.e = 0L;
                        int i = abstractRunnableC1757n70A.b.f2269a;
                        this.d = 0L;
                        if (this.c == EnumC0606Vi.c) {
                            this.c = EnumC0606Vi.b;
                        }
                        ExecutorC0632Wi executorC0632Wi2 = this.h;
                        if (i != 0 && h(EnumC0606Vi.b) && !executorC0632Wi2.n() && !executorC0632Wi2.k(ExecutorC0632Wi.j.get(executorC0632Wi2))) {
                            executorC0632Wi2.n();
                        }
                        executorC0632Wi2.getClass();
                        try {
                            abstractRunnableC1757n70A.run();
                        } catch (Throwable th) {
                            Thread threadCurrentThread = Thread.currentThread();
                            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                        }
                        if (i != 0) {
                            ExecutorC0632Wi.j.addAndGet(executorC0632Wi2, -2097152L);
                            if (this.c == enumC0606Vi2) {
                                break;
                            }
                            this.c = EnumC0606Vi.d;
                            break;
                        }
                        break;
                    }
                    this.g = z2;
                    if (this.e == 0) {
                        Object obj = this.nextParkedWorker;
                        C1434j2 c1434j2 = ExecutorC0632Wi.l;
                        if (obj != c1434j2 ? true : z2) {
                            j.set(this, -1);
                            while (this.nextParkedWorker != ExecutorC0632Wi.l) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = j;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                ExecutorC0632Wi executorC0632Wi3 = this.h;
                                executorC0632Wi3.getClass();
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = ExecutorC0632Wi.k;
                                if (atomicIntegerFieldUpdater2.get(executorC0632Wi3) != 0) {
                                    break;
                                }
                                EnumC0606Vi enumC0606Vi3 = this.c;
                                EnumC0606Vi enumC0606Vi4 = EnumC0606Vi.e;
                                if (enumC0606Vi3 == enumC0606Vi4) {
                                    break;
                                }
                                h(EnumC0606Vi.c);
                                Thread.interrupted();
                                if (this.d == 0) {
                                    this.d = System.nanoTime() + this.h.c;
                                }
                                LockSupport.parkNanos(this.h.c);
                                if (System.nanoTime() - this.d >= 0) {
                                    this.d = 0L;
                                    ExecutorC0632Wi executorC0632Wi4 = this.h;
                                    synchronized (executorC0632Wi4.g) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(executorC0632Wi4) != 0)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC0632Wi.j;
                                                if (((int) (atomicLongFieldUpdater.get(executorC0632Wi4) & 2097151)) > executorC0632Wi4.f1352a && atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                    int i2 = this.indexInArray;
                                                    z = false;
                                                    f(0);
                                                    executorC0632Wi4.d(this, i2, 0);
                                                    int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(executorC0632Wi4) & 2097151);
                                                    if (andDecrement != i2) {
                                                        Object objB = executorC0632Wi4.g.b(andDecrement);
                                                        AbstractC0155Dy.r(objB);
                                                        C0580Ui c0580Ui = (C0580Ui) objB;
                                                        executorC0632Wi4.g.c(i2, c0580Ui);
                                                        c0580Ui.f(i2);
                                                        executorC0632Wi4.d(c0580Ui, andDecrement, i2);
                                                    }
                                                    executorC0632Wi4.g.c(andDecrement, null);
                                                    this.c = enumC0606Vi4;
                                                }
                                            }
                                            z = false;
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                } else {
                                    z = false;
                                }
                                z2 = z;
                            }
                        } else {
                            ExecutorC0632Wi executorC0632Wi5 = this.h;
                            executorC0632Wi5.getClass();
                            if (this.nextParkedWorker == c1434j2) {
                                while (true) {
                                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = ExecutorC0632Wi.h;
                                    long j3 = atomicLongFieldUpdater2.get(executorC0632Wi5);
                                    long j4 = (RealSupportRepository.MAX_QR_BYTES + j3) & j2;
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = executorC0632Wi5.g.b((int) (j3 & 2097151));
                                    if (atomicLongFieldUpdater2.compareAndSet(executorC0632Wi5, j3, j4 | ((long) i3))) {
                                        break;
                                    } else {
                                        j2 = -2097152;
                                    }
                                }
                            }
                        }
                        z2 = z2;
                    } else {
                        if (z3) {
                            h(EnumC0606Vi.c);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.e);
                            this.e = 0L;
                            break;
                        }
                        z3 = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        h(EnumC0606Vi.e);
    }
}
