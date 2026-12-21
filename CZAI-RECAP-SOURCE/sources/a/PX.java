package a;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class PX implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MX f933a;
    public MX b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public MX e(Object obj) {
        MX mx = this.f933a;
        while (mx != null && !mx.f769a.equals(obj)) {
            mx = mx.c;
        }
        return mx;
    }

    public final boolean equals(Object obj) {
        LX lx;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PX)) {
            return false;
        }
        PX px = (PX) obj;
        if (this.d != px.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = px.iterator();
        while (true) {
            lx = (LX) it;
            if (!lx.hasNext()) {
                break;
            }
            LX lx2 = (LX) it2;
            if (!lx2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) lx.next();
            Object next = lx2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (lx.hasNext() || ((LX) it2).hasNext()) ? false : true;
    }

    public Object f(Object obj) {
        MX mxE = e(obj);
        if (mxE == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((OX) it.next()).a(mxE);
            }
        }
        MX mx = mxE.d;
        if (mx != null) {
            mx.c = mxE.c;
        } else {
            this.f933a = mxE.c;
        }
        MX mx2 = mxE.c;
        if (mx2 != null) {
            mx2.d = mx;
        } else {
            this.b = mx;
        }
        mxE.c = null;
        mxE.d = null;
        return mxE.b;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            LX lx = (LX) it;
            if (!lx.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) lx.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        LX lx = new LX(this.f933a, this.b, 0);
        this.c.put(lx, Boolean.FALSE);
        return lx;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            LX lx = (LX) it;
            if (!lx.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) lx.next()).toString());
            if (lx.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
