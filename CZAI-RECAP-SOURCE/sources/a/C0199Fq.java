package a;

import java.util.Collections;

/* JADX INFO: renamed from: a.Fq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0199Fq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile C0199Fq f425a;
    public static final C0199Fq b;

    static {
        C0199Fq c0199Fq = new C0199Fq();
        Collections.emptyMap();
        b = c0199Fq;
    }

    public static C0199Fq a() {
        C0199Fq c0199Fq = f425a;
        if (c0199Fq == null) {
            synchronized (C0199Fq.class) {
                try {
                    c0199Fq = f425a;
                    if (c0199Fq == null) {
                        Class cls = AbstractC0147Dq.f318a;
                        C0199Fq c0199Fq2 = null;
                        if (cls != null) {
                            try {
                                c0199Fq2 = (C0199Fq) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                            } catch (Exception unused) {
                            }
                        }
                        if (c0199Fq2 == null) {
                            c0199Fq2 = b;
                        }
                        f425a = c0199Fq2;
                        c0199Fq = c0199Fq2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c0199Fq;
    }
}
