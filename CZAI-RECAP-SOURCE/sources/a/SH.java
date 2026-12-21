package a;

import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class SH extends AbstractC0280It implements ScheduledFuture, EE, Future {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EE f1099a;
    public final ScheduledFuture b;

    public SH(N n, ScheduledFuture scheduledFuture) {
        this.f1099a = n;
        this.b = scheduledFuture;
    }

    @Override // a.EE
    public final void a(Runnable runnable, Executor executor) {
        this.f1099a.a(runnable, executor);
    }

    public final boolean b(boolean z) {
        return this.f1099a.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean zB = b(z);
        if (zB) {
            this.b.cancel(z);
        }
        return zB;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.b.compareTo(delayed);
    }

    @Override // a.AbstractC0280It
    public final Object delegate() {
        return this.f1099a;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f1099a.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.b.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f1099a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f1099a.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f1099a.get(j, timeUnit);
    }
}
