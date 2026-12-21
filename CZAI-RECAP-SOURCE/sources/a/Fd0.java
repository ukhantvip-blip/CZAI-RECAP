package a;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class Fd0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f416a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.f416a;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((AbstractC2730zd0) it.next()).clear$lifecycle_viewmodel_release();
        }
        linkedHashMap.clear();
    }
}
