package a;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class K1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f635a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();
    public final ArrayList d = new ArrayList();
    public final transient LinkedHashMap e = new LinkedHashMap();
    public final LinkedHashMap f = new LinkedHashMap();
    public final Bundle g = new Bundle();

    public final boolean a(int i, int i2, Intent intent) {
        String str = (String) this.f635a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        G1 g1 = (G1) this.e.get(str);
        if ((g1 != null ? g1.f435a : null) != null) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(str)) {
                ((L1) g1.f435a).b(g1.b.c(intent, i2));
                arrayList.remove(str);
                return true;
            }
        }
        this.f.remove(str);
        this.g.putParcelable(str, new C2367v1(intent, i2));
        return true;
    }

    public abstract void b(int i, AbstractC2523x1 abstractC2523x1, Object obj);

    public final void c(String str) {
        LinkedHashMap linkedHashMap = this.b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        for (Number number : (C0371Mh) AbstractC2366v00.b0(new C1266gr(I1.b, new C0831bD()))) {
            int iIntValue = number.intValue();
            LinkedHashMap linkedHashMap2 = this.f635a;
            if (!linkedHashMap2.containsKey(Integer.valueOf(iIntValue))) {
                int iIntValue2 = number.intValue();
                linkedHashMap2.put(Integer.valueOf(iIntValue2), str);
                linkedHashMap.put(str, Integer.valueOf(iIntValue2));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public final void d(String str) {
        Integer num;
        AbstractC0155Dy.u(str, "key");
        if (!this.d.contains(str) && (num = (Integer) this.b.remove(str)) != null) {
            this.f635a.remove(num);
        }
        this.e.remove(str);
        LinkedHashMap linkedHashMap = this.f;
        if (linkedHashMap.containsKey(str)) {
            StringBuilder sbT = LM.t("Dropping pending result for request ", str, ": ");
            sbT.append(linkedHashMap.get(str));
            Log.w("ActivityResultRegistry", sbT.toString());
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.g;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((C2367v1) AbstractC0155Dy.N(str, bundle)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.c;
        H1 h1 = (H1) linkedHashMap2.get(str);
        if (h1 != null) {
            ArrayList arrayList = h1.b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                h1.f485a.b((XD) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
