package a;

/* JADX INFO: renamed from: a.ji, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1489ji implements InterfaceC0658Xi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0372Mi f2028a;

    public C1489ji(InterfaceC0372Mi interfaceC0372Mi) {
        this.f2028a = interfaceC0372Mi;
    }

    @Override // a.InterfaceC0658Xi
    public final InterfaceC0372Mi k() {
        return this.f2028a;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f2028a + ')';
    }
}
