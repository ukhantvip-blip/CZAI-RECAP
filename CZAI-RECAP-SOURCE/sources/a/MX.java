package a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class MX implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f769a;
    public final Object b;
    public MX c;
    public MX d;

    public MX(Object obj, Object obj2) {
        this.f769a = obj;
        this.b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MX)) {
            return false;
        }
        MX mx = (MX) obj;
        return this.f769a.equals(mx.f769a) && this.b.equals(mx.b);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f769a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f769a.hashCode() ^ this.b.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f769a + "=" + this.b;
    }
}
