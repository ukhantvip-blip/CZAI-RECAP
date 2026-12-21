package a;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class F40 implements Map.Entry, InterfaceC0234Gz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f381a;
    public Object b;
    public final /* synthetic */ G40 c;

    public F40(G40 g40) {
        this.c = g40;
        Map.Entry entry = g40.d;
        AbstractC0155Dy.r(entry);
        this.f381a = entry.getKey();
        Map.Entry entry2 = g40.d;
        AbstractC0155Dy.r(entry2);
        this.b = entry2.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f381a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        G40 g40 = this.c;
        if (g40.f441a.a().d != g40.c) {
            throw new ConcurrentModificationException();
        }
        Object obj2 = this.b;
        g40.f441a.put(this.f381a, obj);
        this.b = obj;
        return obj2;
    }
}
