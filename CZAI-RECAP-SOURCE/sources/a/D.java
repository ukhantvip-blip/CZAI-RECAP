package a;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class D {
    public static final D d = new D();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f273a;
    public final Executor b;
    public D c;

    public D(Runnable runnable, Executor executor) {
        this.f273a = runnable;
        this.b = executor;
    }

    public D() {
        this.f273a = null;
        this.b = null;
    }
}
