package a;

import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: a.rt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2123rt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2702zF f2467a = new C2702zF();
    public static final Object b = null;

    static {
        ThreadFactoryC2173sW threadFactoryC2173sW = new ThreadFactoryC2173sW();
        threadFactoryC2173sW.f2502a = "fonts-androidx";
        threadFactoryC2173sW.b = 10;
        new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), threadFactoryC2173sW).allowCoreThreadTimeOut(true);
        new G10();
    }
}
