package a;

/* JADX INFO: renamed from: a.a90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0748a90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f1540a = new ThreadLocal();

    public static AbstractC1109eq a() {
        ThreadLocal threadLocal = f1540a;
        AbstractC1109eq abstractC1109eq = (AbstractC1109eq) threadLocal.get();
        if (abstractC1109eq != null) {
            return abstractC1109eq;
        }
        C1712mb c1712mb = new C1712mb(Thread.currentThread());
        threadLocal.set(c1712mb);
        return c1712mb;
    }
}
