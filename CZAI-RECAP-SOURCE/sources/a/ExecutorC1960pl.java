package a;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: a.pl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorC1960pl extends AbstractC1265gq implements Executor {
    public static final ExecutorC1960pl b = new ExecutorC1960pl();
    public static final AbstractC0450Pi c;

    static {
        AbstractC0450Pi c1144fE = C2648yb0.b;
        int i = F60.f385a;
        if (64 >= i) {
            i = 64;
        }
        int iA0 = AbstractC0673Xx.a0("kotlinx.coroutines.io.parallelism", i, 0, 0, 12);
        c1144fE.getClass();
        if (iA0 < 1) {
            throw new IllegalArgumentException(LM.h(iA0, "Expected positive parallelism level, but got ").toString());
        }
        if (iA0 < AbstractC1991q70.d) {
            if (iA0 < 1) {
                throw new IllegalArgumentException(LM.h(iA0, "Expected positive parallelism level, but got ").toString());
            }
            c1144fE = new C1144fE(c1144fE, iA0);
        }
        c = c1144fE;
    }

    @Override // a.AbstractC0450Pi
    public final void F(InterfaceC0372Mi interfaceC0372Mi, Runnable runnable) {
        c.F(interfaceC0372Mi, runnable);
    }

    @Override // a.AbstractC0450Pi
    public final void G(InterfaceC0372Mi interfaceC0372Mi, Runnable runnable) {
        c.G(interfaceC0372Mi, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        F(C0953cp.f1684a, runnable);
    }

    @Override // a.AbstractC0450Pi
    public final String toString() {
        return "Dispatchers.IO";
    }
}
