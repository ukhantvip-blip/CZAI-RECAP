package a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: a.bq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractRunnableC0876bq implements Runnable, Comparable, InterfaceC0558Tm {
    private volatile Object _heap;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f1628a;
    public int b = -1;

    public AbstractRunnableC0876bq(long j) {
        this.f1628a = j;
    }

    public final C0984d90 a() {
        Object obj = this._heap;
        if (obj instanceof C0984d90) {
            return (C0984d90) obj;
        }
        return null;
    }

    public final int c(long j, C0954cq c0954cq, AbstractC1031dq abstractC1031dq) {
        synchronized (this) {
            if (this._heap == Ua0.c) {
                return 2;
            }
            synchronized (c0954cq) {
                try {
                    AbstractRunnableC0876bq[] abstractRunnableC0876bqArr = c0954cq.f1706a;
                    AbstractRunnableC0876bq abstractRunnableC0876bq = abstractRunnableC0876bqArr != null ? abstractRunnableC0876bqArr[0] : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC1031dq.f;
                    abstractC1031dq.getClass();
                    if (AbstractC1031dq.h.get(abstractC1031dq) != 0) {
                        return 1;
                    }
                    if (abstractRunnableC0876bq == null) {
                        c0954cq.c = j;
                    } else {
                        long j2 = abstractRunnableC0876bq.f1628a;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - c0954cq.c > 0) {
                            c0954cq.c = j;
                        }
                    }
                    long j3 = this.f1628a;
                    long j4 = c0954cq.c;
                    if (j3 - j4 < 0) {
                        this.f1628a = j4;
                    }
                    c0954cq.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.f1628a - ((AbstractRunnableC0876bq) obj).f1628a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(C0954cq c0954cq) {
        if (this._heap == Ua0.c) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this._heap = c0954cq;
    }

    @Override // a.InterfaceC0558Tm
    public final void dispose() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                C1434j2 c1434j2 = Ua0.c;
                if (obj == c1434j2) {
                    return;
                }
                C0954cq c0954cq = obj instanceof C0954cq ? (C0954cq) obj : null;
                if (c0954cq != null) {
                    synchronized (c0954cq) {
                        if (a() != null) {
                            c0954cq.b(this.b);
                        }
                    }
                }
                this._heap = c1434j2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.f1628a + ']';
    }
}
