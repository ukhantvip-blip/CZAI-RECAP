package a;

/* JADX INFO: loaded from: classes.dex */
public final class TH extends I implements Runnable {
    public final Runnable h;

    public TH(Runnable runnable) {
        runnable.getClass();
        this.h = runnable;
    }

    @Override // a.N
    public final String j() {
        return "task=[" + this.h + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.h.run();
        } catch (Throwable th) {
            l(th);
            throw th;
        }
    }
}
