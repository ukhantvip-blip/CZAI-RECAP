package a;

/* JADX INFO: loaded from: classes.dex */
public final class E1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public D1 f327a;

    public final void a(Object obj) {
        C2258tb0 c2258tb0;
        D1 d1 = this.f327a;
        if (d1 != null) {
            d1.a(obj);
            c2258tb0 = C2258tb0.f2566a;
        } else {
            c2258tb0 = null;
        }
        if (c2258tb0 == null) {
            throw new IllegalStateException("Launcher has not been initialized".toString());
        }
    }
}
