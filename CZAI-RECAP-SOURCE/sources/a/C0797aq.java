package a;

/* JADX INFO: renamed from: a.aq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0797aq extends AbstractRunnableC0876bq {
    public final Runnable c;

    public C0797aq(Runnable runnable, long j) {
        super(j);
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // a.AbstractRunnableC0876bq
    public final String toString() {
        return super.toString() + this.c;
    }
}
