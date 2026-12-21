package a;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: a.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1276h0 extends C0886c0 implements SortedMap {
    public SortedSet e;
    public final /* synthetic */ X f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1276h0(X x, SortedMap sortedMap) {
        super(x, sortedMap);
        this.f = x;
    }

    public SortedSet b() {
        return new C1354i0(this.f, d());
    }

    @Override // a.C0886c0, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.e;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetB = b();
        this.e = sortedSetB;
        return sortedSetB;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return d().comparator();
    }

    public SortedMap d() {
        return (SortedMap) this.c;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return d().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new C1276h0(this.f, d().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return d().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new C1276h0(this.f, d().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new C1276h0(this.f, d().tailMap(obj));
    }
}
