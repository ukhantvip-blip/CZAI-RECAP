package a;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: a.dQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1001dQ extends AbstractC2131s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1714a;
    public final C0844bQ b;

    public /* synthetic */ C1001dQ(int i, C0844bQ c0844bQ) {
        this.f1714a = i;
        this.b = c0844bQ;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f1714a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f1714a) {
            case 0:
                this.b.clear();
                break;
            default:
                this.b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f1714a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!((entry instanceof Object ? entry : null) instanceof Map.Entry)) {
                    return false;
                }
                Object key = entry.getKey();
                C0844bQ c0844bQ = this.b;
                Object obj2 = c0844bQ.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && c0844bQ.containsKey(entry.getKey());
            default:
                return this.b.containsKey(obj);
        }
    }

    @Override // a.AbstractC2131s0
    public final int e() {
        switch (this.f1714a) {
            case 0:
                C0844bQ c0844bQ = this.b;
                c0844bQ.getClass();
                return c0844bQ.f;
            default:
                C0844bQ c0844bQ2 = this.b;
                c0844bQ2.getClass();
                return c0844bQ2.f;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f1714a) {
            case 0:
                return new C1078eQ(this.b);
            default:
                La0[] la0Arr = new La0[8];
                for (int i = 0; i < 8; i++) {
                    la0Arr[i] = new Ma0(1);
                }
                return new C1156fQ(this.b, la0Arr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f1714a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if ((entry instanceof Object ? entry : null) instanceof Map.Entry) {
                    return this.b.remove(entry.getKey(), entry.getValue());
                }
                return false;
            default:
                C0844bQ c0844bQ = this.b;
                if (!c0844bQ.containsKey(obj)) {
                    return false;
                }
                c0844bQ.remove(obj);
                return true;
        }
    }
}
