package a;

/* JADX INFO: renamed from: a.lb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1635lb0 extends AbstractC0450Pi {
    public static final /* synthetic */ int b = 0;

    static {
        new C1635lb0();
    }

    @Override // a.AbstractC0450Pi
    public final void F(InterfaceC0372Mi interfaceC0372Mi, Runnable runnable) {
        Bf0 bf0 = (Bf0) interfaceC0372Mi.get(Bf0.b);
        if (bf0 == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        bf0.f205a = true;
    }

    @Override // a.AbstractC0450Pi
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
