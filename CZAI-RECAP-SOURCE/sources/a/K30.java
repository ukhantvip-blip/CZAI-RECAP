package a;

/* JADX INFO: loaded from: classes.dex */
public final class K30 extends J40 {
    public InterfaceC1466jQ c;
    public int d;

    public K30(InterfaceC1466jQ interfaceC1466jQ) {
        this.c = interfaceC1466jQ;
    }

    @Override // a.J40
    public final void a(J40 j40) {
        AbstractC0155Dy.s(j40, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord, V of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord>");
        K30 k30 = (K30) j40;
        synchronized (Ua0.g) {
            this.c = k30.c;
            this.d = k30.d;
        }
    }

    @Override // a.J40
    public final J40 b() {
        return new K30(this.c);
    }
}
