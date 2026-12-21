package a;

/* JADX INFO: loaded from: classes.dex */
public final class J50 implements H50 {
    public static final C0218Gj c = new C0218Gj(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile H50 f593a;
    public Object b;

    @Override // a.H50
    public final Object get() {
        H50 h50 = this.f593a;
        C0218Gj c0218Gj = c;
        if (h50 != c0218Gj) {
            synchronized (this) {
                try {
                    if (this.f593a != c0218Gj) {
                        Object obj = this.f593a.get();
                        this.b = obj;
                        this.f593a = c0218Gj;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.b;
    }

    public final String toString() {
        Object obj = this.f593a;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == c) {
            obj = "<supplier that returned " + this.b + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
