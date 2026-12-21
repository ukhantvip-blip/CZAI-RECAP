package a;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: a.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1354i0 extends C0965d0 implements SortedSet {
    public final /* synthetic */ X c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1354i0(X x, SortedMap sortedMap) {
        super(x, sortedMap);
        this.c = x;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return e().comparator();
    }

    public SortedMap e() {
        return (SortedMap) this.f1690a;
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return e().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new C1354i0(this.c, e().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return e().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new C1354i0(this.c, e().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new C1354i0(this.c, e().tailMap(obj));
    }
}
