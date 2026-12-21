package a;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: a.aG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0755aG {
    public static void a(Object obj) {
        J7.y(obj);
        throw null;
    }

    public static void b(Object obj, Object obj2) {
        YF yf = (YF) obj;
        J7.y(obj2);
        if (yf.isEmpty()) {
            return;
        }
        Iterator it = yf.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw null;
        }
    }

    public static boolean c(Object obj) {
        return !((YF) obj).f1435a;
    }

    public static YF d(Object obj, Object obj2) {
        YF yfC = (YF) obj;
        YF yf = (YF) obj2;
        if (!yf.isEmpty()) {
            if (!yfC.f1435a) {
                yfC = yfC.c();
            }
            yfC.b();
            if (!yf.isEmpty()) {
                yfC.putAll(yf);
            }
        }
        return yfC;
    }

    public static YF e() {
        return YF.b.c();
    }

    public static void f(Object obj) {
        ((YF) obj).f1435a = false;
    }
}
