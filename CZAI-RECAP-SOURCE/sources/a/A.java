package a;

/* JADX INFO: loaded from: classes.dex */
public final class A {
    public static final A c;
    public static final A d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f105a;
    public final Throwable b;

    static {
        if (N.d) {
            d = null;
            c = null;
        } else {
            d = new A(false, null);
            c = new A(true, null);
        }
    }

    public A(boolean z, RuntimeException runtimeException) {
        this.f105a = z;
        this.b = runtimeException;
    }
}
