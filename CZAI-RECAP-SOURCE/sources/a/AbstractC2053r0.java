package a;

import java.util.AbstractList;
import java.util.List;

/* JADX INFO: renamed from: a.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2053r0 extends AbstractList implements List, InterfaceC0208Fz {
    public abstract int e();

    public abstract Object g(int i);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i) {
        return g(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return e();
    }
}
