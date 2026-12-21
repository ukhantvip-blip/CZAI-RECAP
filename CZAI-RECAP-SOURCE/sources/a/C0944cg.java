package a;

import java.util.Map;

/* JADX INFO: renamed from: a.cg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0944cg extends AbstractC1664m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1678a;
    public int b;
    public final /* synthetic */ C1099eg c;

    public C0944cg(C1099eg c1099eg, int i) {
        this.c = c1099eg;
        Object obj = C1099eg.k;
        this.f1678a = c1099eg.k()[i];
        this.b = i;
    }

    public final void a() {
        int i = this.b;
        Object obj = this.f1678a;
        C1099eg c1099eg = this.c;
        if (i != -1 && i < c1099eg.size()) {
            if (AbstractC0128Cx.r(obj, c1099eg.k()[this.b])) {
                return;
            }
        }
        Object obj2 = C1099eg.k;
        this.b = c1099eg.d(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f1678a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        C1099eg c1099eg = this.c;
        Map mapB = c1099eg.b();
        if (mapB != null) {
            return mapB.get(this.f1678a);
        }
        a();
        int i = this.b;
        if (i == -1) {
            return null;
        }
        return c1099eg.l()[i];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C1099eg c1099eg = this.c;
        Map mapB = c1099eg.b();
        Object obj2 = this.f1678a;
        if (mapB != null) {
            return mapB.put(obj2, obj);
        }
        a();
        int i = this.b;
        if (i == -1) {
            c1099eg.put(obj2, obj);
            return null;
        }
        Object obj3 = c1099eg.l()[i];
        c1099eg.l()[this.b] = obj;
        return obj3;
    }
}
