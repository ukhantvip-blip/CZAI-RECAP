package a;

import java.util.HashMap;

/* JADX INFO: renamed from: a.Pq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0458Pq extends PX {
    public final HashMap e = new HashMap();

    @Override // a.PX
    public final MX e(Object obj) {
        return (MX) this.e.get(obj);
    }

    @Override // a.PX
    public final Object f(Object obj) {
        Object objF = super.f(obj);
        this.e.remove(obj);
        return objF;
    }

    public final Object g(Object obj, Object obj2) {
        MX mxE = e(obj);
        if (mxE != null) {
            return mxE.b;
        }
        HashMap map = this.e;
        MX mx = new MX(obj, obj2);
        this.d++;
        MX mx2 = this.b;
        if (mx2 == null) {
            this.f933a = mx;
            this.b = mx;
        } else {
            mx2.c = mx;
            mx.d = mx2;
            this.b = mx;
        }
        map.put(obj, mx);
        return null;
    }
}
