package a;

import java.io.Closeable;
import java.util.Iterator;

/* JADX INFO: renamed from: a.zd0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2730zd0 {
    private final Ad0 impl = new Ad0();

    public final void addCloseable(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        AbstractC0155Dy.u(str, "key");
        AbstractC0155Dy.u(autoCloseable, "closeable");
        Ad0 ad0 = this.impl;
        if (ad0 != null) {
            if (ad0.d) {
                Ad0.b(autoCloseable);
                return;
            }
            synchronized (ad0.f149a) {
                autoCloseable2 = (AutoCloseable) ad0.b.put(str, autoCloseable);
            }
            Ad0.b(autoCloseable2);
        }
    }

    public final void clear$lifecycle_viewmodel_release() {
        Ad0 ad0 = this.impl;
        if (ad0 != null && !ad0.d) {
            ad0.d = true;
            synchronized (ad0.f149a) {
                try {
                    Iterator it = ad0.b.values().iterator();
                    while (it.hasNext()) {
                        Ad0.b((AutoCloseable) it.next());
                    }
                    Iterator it2 = ad0.c.iterator();
                    while (it2.hasNext()) {
                        Ad0.b((AutoCloseable) it2.next());
                    }
                    ad0.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        onCleared();
    }

    public final <T extends AutoCloseable> T getCloseable(String str) {
        T t;
        AbstractC0155Dy.u(str, "key");
        Ad0 ad0 = this.impl;
        if (ad0 == null) {
            return null;
        }
        synchronized (ad0.f149a) {
            t = (T) ad0.b.get(str);
        }
        return t;
    }

    public void onCleared() {
    }

    public void addCloseable(AutoCloseable autoCloseable) {
        AbstractC0155Dy.u(autoCloseable, "closeable");
        Ad0 ad0 = this.impl;
        if (ad0 != null) {
            ad0.a(autoCloseable);
        }
    }

    @InterfaceC1261gm
    public /* synthetic */ void addCloseable(Closeable closeable) {
        AbstractC0155Dy.u(closeable, "closeable");
        Ad0 ad0 = this.impl;
        if (ad0 != null) {
            ad0.a(closeable);
        }
    }
}
