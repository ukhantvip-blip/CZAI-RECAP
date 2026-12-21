package a;

import java.io.Serializable;

/* JADX INFO: renamed from: a.Hw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0257Hw extends AbstractC1664m0 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f533a;
    public final Object b;

    public C0257Hw(Object obj, Object obj2) {
        this.f533a = obj;
        this.b = obj2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f533a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
