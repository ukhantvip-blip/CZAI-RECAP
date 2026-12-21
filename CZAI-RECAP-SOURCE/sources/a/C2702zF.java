package a;

import android.graphics.Typeface;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: a.zF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2702zF {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AF f2886a = new AF(0);
    public final C2119rp b = new C2119rp(14);
    public int c;
    public int d;
    public int e;

    public final Object a(Object obj) {
        AbstractC0155Dy.u(obj, "key");
        synchronized (this.b) {
            AF af = this.f2886a;
            af.getClass();
            Object obj2 = af.f126a.get(obj);
            if (obj2 != null) {
                this.d++;
                return obj2;
            }
            this.e++;
            return null;
        }
    }

    public final void b(Object obj, Typeface typeface) {
        AbstractC0155Dy.u(obj, "key");
        synchronized (this.b) {
            this.c++;
            AF af = this.f2886a;
            af.getClass();
            if (af.f126a.put(obj, typeface) != null) {
                this.c--;
            }
        }
        while (true) {
            synchronized (this.b) {
                try {
                    if (this.c < 0 || (this.f2886a.f126a.isEmpty() && this.c != 0)) {
                        break;
                    }
                    if (this.c > 16 && !this.f2886a.f126a.isEmpty()) {
                        Set setEntrySet = this.f2886a.f126a.entrySet();
                        AbstractC0155Dy.t(setEntrySet, "map.entries");
                        Map.Entry entry = (Map.Entry) AbstractC0368Me.J0(setEntrySet);
                        if (entry == null) {
                            return;
                        }
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        AF af2 = this.f2886a;
                        af2.getClass();
                        AbstractC0155Dy.u(key, "key");
                        af2.f126a.remove(key);
                        int i = this.c;
                        AbstractC0155Dy.u(value, "value");
                        this.c = i - 1;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!".toString());
    }

    public final String toString() {
        String str;
        synchronized (this.b) {
            try {
                int i = this.d;
                int i2 = this.e + i;
                str = "LruCache[maxSize=16,hits=" + this.d + ",misses=" + this.e + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
