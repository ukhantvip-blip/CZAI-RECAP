package a;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* JADX INFO: renamed from: a.xy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2596xy extends AbstractOwnableSynchronizer implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pa0 f2811a;

    public RunnableC2596xy(Pa0 pa0) {
        this.f2811a = pa0;
    }

    public static void a(RunnableC2596xy runnableC2596xy, Thread thread) {
        runnableC2596xy.setExclusiveOwnerThread(thread);
    }

    @Override // java.lang.Runnable
    public final void run() {
    }

    public final String toString() {
        return this.f2811a.toString();
    }
}
