package a;

/* JADX INFO: renamed from: a.xW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2563xW extends AbstractC1632la {
    public AbstractC2563xW(InterfaceC1567ki interfaceC1567ki) {
        super(interfaceC1567ki);
        if (interfaceC1567ki != null && interfaceC1567ki.getContext() != C0953cp.f1684a) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
        }
    }

    @Override // a.InterfaceC1567ki
    public InterfaceC0372Mi getContext() {
        return C0953cp.f1684a;
    }
}
