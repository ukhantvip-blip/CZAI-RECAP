package a;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class MI extends WF implements InterfaceC0234Gz {
    public final C1078eQ c;
    public Object d;

    public MI(C1078eQ c1078eQ, Object obj, Object obj2) {
        super(obj, obj2);
        this.c = c1078eQ;
        this.d = obj2;
    }

    @Override // a.WF, java.util.Map.Entry
    public final Object getValue() {
        return this.d;
    }

    @Override // a.WF, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.d;
        this.d = obj;
        C0922cQ c0922cQ = (C0922cQ) this.c.b;
        C0844bQ c0844bQ = c0922cQ.d;
        Object obj3 = this.f1329a;
        if (c0844bQ.containsKey(obj3)) {
            boolean z = c0922cQ.c;
            if (!z) {
                c0844bQ.put(obj3, obj);
            } else {
                if (!z) {
                    throw new NoSuchElementException();
                }
                La0 la0 = c0922cQ.f1552a[c0922cQ.b];
                Object obj4 = la0.f718a[la0.c];
                c0844bQ.put(obj3, obj);
                c0922cQ.c(obj4 != null ? obj4.hashCode() : 0, c0844bQ.c, obj4, 0);
            }
            c0922cQ.g = c0844bQ.e;
        }
        return obj2;
    }
}
