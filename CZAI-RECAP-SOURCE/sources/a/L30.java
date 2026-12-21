package a;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class L30 implements H40, Map, InterfaceC0260Hz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K30 f689a = new K30(ZP.c);
    public final C2216t30 b = new C2216t30(this, 0);
    public final C2216t30 c = new C2216t30(this, 1);
    public final C2216t30 d = new C2216t30(this, 2);

    public final K30 a() {
        K30 k30 = this.f689a;
        AbstractC0155Dy.s(k30, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return (K30) AbstractC2138s30.s(k30, this);
    }

    @Override // java.util.Map
    public final void clear() {
        AbstractC1593l30 abstractC1593l30J;
        K30 k30 = this.f689a;
        AbstractC0155Dy.s(k30, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        K30 k31 = (K30) AbstractC2138s30.i(k30);
        ZP zp = ZP.c;
        if (zp != k31.c) {
            K30 k32 = this.f689a;
            AbstractC0155Dy.s(k32, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (AbstractC2138s30.b) {
                abstractC1593l30J = AbstractC2138s30.j();
                K30 k33 = (K30) AbstractC2138s30.v(k32, this, abstractC1593l30J);
                synchronized (Ua0.g) {
                    k33.c = zp;
                    k33.d++;
                }
            }
            AbstractC2138s30.m(abstractC1593l30J, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return a().c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return a().c.containsValue(obj);
    }

    @Override // a.H40
    public final J40 e() {
        return this.f689a;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.b;
    }

    @Override // a.H40
    public final void g(J40 j40) {
        AbstractC0155Dy.s(j40, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        this.f689a = (K30) j40;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return a().c.get(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((Y) a().c).isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.c;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        InterfaceC1466jQ interfaceC1466jQ;
        int i;
        Object objPut;
        AbstractC1593l30 abstractC1593l30J;
        boolean z;
        do {
            Object obj3 = Ua0.g;
            synchronized (obj3) {
                K30 k30 = this.f689a;
                AbstractC0155Dy.s(k30, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                K30 k31 = (K30) AbstractC2138s30.i(k30);
                interfaceC1466jQ = k31.c;
                i = k31.d;
            }
            AbstractC0155Dy.r(interfaceC1466jQ);
            C0844bQ c0844bQ = (C0844bQ) interfaceC1466jQ.h();
            objPut = c0844bQ.put(obj, obj2);
            InterfaceC1466jQ interfaceC1466jQF = c0844bQ.f();
            if (AbstractC0155Dy.n(interfaceC1466jQF, interfaceC1466jQ)) {
                break;
            }
            K30 k32 = this.f689a;
            AbstractC0155Dy.s(k32, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (AbstractC2138s30.b) {
                abstractC1593l30J = AbstractC2138s30.j();
                K30 k33 = (K30) AbstractC2138s30.v(k32, this, abstractC1593l30J);
                synchronized (obj3) {
                    int i2 = k33.d;
                    if (i2 == i) {
                        k33.c = interfaceC1466jQF;
                        k33.d = i2 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            AbstractC2138s30.m(abstractC1593l30J, this);
        } while (!z);
        return objPut;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0057 */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void putAll(java.util.Map r8) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = a.Ua0.g
            monitor-enter(r0)
            a.K30 r1 = r7.f689a     // Catch: java.lang.Throwable -> L5e
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            a.AbstractC0155Dy.s(r1, r2)     // Catch: java.lang.Throwable -> L5e
            a.J40 r1 = a.AbstractC2138s30.i(r1)     // Catch: java.lang.Throwable -> L5e
            a.K30 r1 = (a.K30) r1     // Catch: java.lang.Throwable -> L5e
            a.jQ r2 = r1.c     // Catch: java.lang.Throwable -> L5e
            int r1 = r1.d     // Catch: java.lang.Throwable -> L5e
            monitor-exit(r0)
            a.AbstractC0155Dy.r(r2)
            a.iQ r3 = r2.h()
            a.bQ r3 = (a.C0844bQ) r3
            r3.putAll(r8)
            a.jQ r3 = r3.f()
            boolean r2 = a.AbstractC0155Dy.n(r3, r2)
            if (r2 != 0) goto L5d
            a.K30 r2 = r7.f689a
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            a.AbstractC0155Dy.s(r2, r4)
            java.lang.Object r4 = a.AbstractC2138s30.b
            monitor-enter(r4)
            a.l30 r5 = a.AbstractC2138s30.j()     // Catch: java.lang.Throwable -> L57
            a.J40 r2 = a.AbstractC2138s30.v(r2, r7, r5)     // Catch: java.lang.Throwable -> L57
            a.K30 r2 = (a.K30) r2     // Catch: java.lang.Throwable -> L57
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L57
            int r6 = r2.d     // Catch: java.lang.Throwable -> L4c
            if (r6 != r1) goto L4e
            r2.c = r3     // Catch: java.lang.Throwable -> L4c
            int r6 = r6 + 1
            r2.d = r6     // Catch: java.lang.Throwable -> L4c
            r1 = 1
            goto L4f
        L4c:
            r8 = move-exception
            goto L59
        L4e:
            r1 = 0
        L4f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L57
            monitor-exit(r4)
            a.AbstractC2138s30.m(r5, r7)
            if (r1 == 0) goto L0
            goto L5d
        L57:
            r8 = move-exception
            goto L5b
        L59:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L57
            throw r8     // Catch: java.lang.Throwable -> L57
        L5b:
            monitor-exit(r4)
            throw r8
        L5d:
            return
        L5e:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: a.L30.putAll(java.util.Map):void");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        InterfaceC1466jQ interfaceC1466jQ;
        int i;
        Object objRemove;
        AbstractC1593l30 abstractC1593l30J;
        boolean z;
        do {
            Object obj2 = Ua0.g;
            synchronized (obj2) {
                K30 k30 = this.f689a;
                AbstractC0155Dy.s(k30, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                K30 k31 = (K30) AbstractC2138s30.i(k30);
                interfaceC1466jQ = k31.c;
                i = k31.d;
            }
            AbstractC0155Dy.r(interfaceC1466jQ);
            InterfaceC1390iQ interfaceC1390iQH = interfaceC1466jQ.h();
            objRemove = interfaceC1390iQH.remove(obj);
            InterfaceC1466jQ interfaceC1466jQF = interfaceC1390iQH.f();
            if (AbstractC0155Dy.n(interfaceC1466jQF, interfaceC1466jQ)) {
                break;
            }
            K30 k32 = this.f689a;
            AbstractC0155Dy.s(k32, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (AbstractC2138s30.b) {
                abstractC1593l30J = AbstractC2138s30.j();
                K30 k33 = (K30) AbstractC2138s30.v(k32, this, abstractC1593l30J);
                synchronized (obj2) {
                    int i2 = k33.d;
                    if (i2 == i) {
                        k33.c = interfaceC1466jQF;
                        k33.d = i2 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            AbstractC2138s30.m(abstractC1593l30J, this);
        } while (!z);
        return objRemove;
    }

    @Override // java.util.Map
    public final int size() {
        Y y = (Y) a().c;
        y.getClass();
        return ((ZP) y).b;
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.d;
    }
}
