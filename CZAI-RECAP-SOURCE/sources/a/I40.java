package a;

/* JADX INFO: loaded from: classes.dex */
public abstract class I40 implements H40 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1448j9 f539a = new C1448j9(0);

    public final boolean b(int i) {
        return (i & this.f539a.get()) != 0;
    }

    public final void c(int i) {
        C1448j9 c1448j9;
        int i2;
        do {
            c1448j9 = this.f539a;
            i2 = c1448j9.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!c1448j9.compareAndSet(i2, i2 | i));
    }
}
