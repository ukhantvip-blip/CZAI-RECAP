package a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DY extends AbstractC1265gq {
    public final ExecutorC0632Wi b;

    public DY(String str, int i, int i2, long j) {
        this.b = new ExecutorC0632Wi(str, i, i2, j);
    }

    @Override // a.AbstractC0450Pi
    public final void F(InterfaceC0372Mi interfaceC0372Mi, Runnable runnable) {
        ExecutorC0632Wi.c(this.b, runnable, false, 6);
    }

    @Override // a.AbstractC0450Pi
    public final void G(InterfaceC0372Mi interfaceC0372Mi, Runnable runnable) {
        ExecutorC0632Wi.c(this.b, runnable, true, 2);
    }
}
