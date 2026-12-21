package a;

import java.util.logging.Logger;

/* JADX INFO: renamed from: a.wD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2466wD {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2720a = N.class.getName();
    public volatile Logger b;

    public final Logger a() {
        Logger logger = this.b;
        if (logger != null) {
            return logger;
        }
        synchronized (this) {
            try {
                Logger logger2 = this.b;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f2720a);
                this.b = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
