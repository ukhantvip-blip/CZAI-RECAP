package a;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: renamed from: a.Rw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0516Rw implements Map, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient YU f1073a;
    public transient ZU b;
    public transient C0770aV c;

    public static C0490Qw a() {
        return new C0490Qw(4);
    }

    public static AbstractC0516Rw b(Map map) {
        if ((map instanceof AbstractC0516Rw) && !(map instanceof SortedMap)) {
            AbstractC0516Rw abstractC0516Rw = (AbstractC0516Rw) map;
            abstractC0516Rw.getClass();
            return abstractC0516Rw;
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        boolean z = setEntrySet instanceof Collection;
        C0490Qw c0490Qw = new C0490Qw(z ? setEntrySet.size() : 4);
        if (z) {
            int size = setEntrySet.size() * 2;
            Object[] objArr = c0490Qw.f1014a;
            if (size > objArr.length) {
                c0490Qw.f1014a = Arrays.copyOf(objArr, AbstractC0205Fw.f(objArr.length, size));
            }
        }
        for (Map.Entry entry : setEntrySet) {
            c0490Qw.b(entry.getKey(), entry.getValue());
        }
        return c0490Qw.a();
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final AbstractC0672Xw entrySet() {
        YU yu = this.f1073a;
        if (yu != null) {
            return yu;
        }
        C0849bV c0849bV = (C0849bV) this;
        YU yu2 = new YU(c0849bV, c0849bV.e, c0849bV.f);
        this.f1073a = yu2;
        return yu2;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final AbstractC0672Xw keySet() {
        ZU zu = this.b;
        if (zu != null) {
            return zu;
        }
        C0849bV c0849bV = (C0849bV) this;
        ZU zu2 = new ZU(c0849bV, new C0770aV(c0849bV.e, 0, c0849bV.f));
        this.b = zu2;
        return zu2;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final AbstractC0231Gw values() {
        C0770aV c0770aV = this.c;
        if (c0770aV != null) {
            return c0770aV;
        }
        C0849bV c0849bV = (C0849bV) this;
        C0770aV c0770aV2 = new C0770aV(c0849bV.e, 1, c0849bV.f);
        this.c = c0770aV2;
        return c0770aV2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return AbstractC2127rx.C(obj, this);
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return AbstractC2127rx.V(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((C0849bV) this).size() == 0;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        return AbstractC2127rx.d0(this);
    }
}
