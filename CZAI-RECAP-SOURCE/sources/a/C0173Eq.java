package a;

import java.util.Collections;

/* JADX INFO: renamed from: a.Eq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0173Eq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile C0173Eq f365a;
    public static final C0173Eq b;

    static {
        C0173Eq c0173Eq = new C0173Eq();
        Collections.emptyMap();
        b = c0173Eq;
    }

    public static C0173Eq a() {
        C0173Eq c0173Eq = f365a;
        if (c0173Eq == null) {
            synchronized (C0173Eq.class) {
                try {
                    c0173Eq = f365a;
                    if (c0173Eq == null) {
                        Class cls = AbstractC0121Cq.f267a;
                        C0173Eq c0173Eq2 = null;
                        if (cls != null) {
                            try {
                                c0173Eq2 = (C0173Eq) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                            } catch (Exception unused) {
                            }
                        }
                        if (c0173Eq2 == null) {
                            c0173Eq2 = b;
                        }
                        f365a = c0173Eq2;
                        c0173Eq = c0173Eq2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c0173Eq;
    }
}
