package a;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class I50 implements H50, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H50 f541a;
    public volatile transient boolean b;
    public transient Object c;

    public I50(H50 h50) {
        this.f541a = h50;
    }

    @Override // a.H50
    public final Object get() {
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        Object obj = this.f541a.get();
                        this.c = obj;
                        this.b = true;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.c;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (this.b) {
            obj = "<supplier that returned " + this.c + ">";
        } else {
            obj = this.f541a;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
