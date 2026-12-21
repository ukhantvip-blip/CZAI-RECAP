package a;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class SZ implements InterfaceC1121f00, Iterable, InterfaceC0156Dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f1114a = new LinkedHashMap();
    public boolean b;
    public boolean c;

    public final Object e(C1043e00 c1043e00) {
        Object obj = this.f1114a.get(c1043e00);
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Key not present: " + c1043e00 + " - consider getOrElse or getOrNull");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SZ)) {
            return false;
        }
        SZ sz = (SZ) obj;
        return AbstractC0155Dy.n(this.f1114a, sz.f1114a) && this.b == sz.b && this.c == sz.c;
    }

    public final void g(C1043e00 c1043e00, Object obj) {
        boolean z = obj instanceof J0;
        LinkedHashMap linkedHashMap = this.f1114a;
        if (!z || !linkedHashMap.containsKey(c1043e00)) {
            linkedHashMap.put(c1043e00, obj);
            return;
        }
        Object obj2 = linkedHashMap.get(c1043e00);
        AbstractC0155Dy.s(obj2, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
        J0 j0 = (J0) obj2;
        J0 j1 = (J0) obj;
        String str = j1.f585a;
        if (str == null) {
            str = j0.f585a;
        }
        InterfaceC0880bu interfaceC0880bu = j1.b;
        if (interfaceC0880bu == null) {
            interfaceC0880bu = j0.b;
        }
        linkedHashMap.put(c1043e00, new J0(str, interfaceC0880bu));
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2146s70.e(this.f1114a.hashCode() * 31, 31, this.b);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f1114a.entrySet().iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.b) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.c) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry entry : this.f1114a.entrySet()) {
            C1043e00 c1043e00 = (C1043e00) entry.getKey();
            Object value = entry.getValue();
            sb.append(str);
            sb.append(c1043e00.f1737a);
            sb.append(" : ");
            sb.append(value);
            str = ", ";
        }
        return AbstractC1194fx.Y(this) + "{ " + ((Object) sb) + " }";
    }
}
