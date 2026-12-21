package a;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: a.Ty, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0570Ty extends AbstractC1428iz {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(C0570Ty.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;
    public final InterfaceC2206sy e;

    public C0570Ty(InterfaceC2206sy interfaceC2206sy) {
        this.e = interfaceC2206sy;
    }

    @Override // a.InterfaceC2206sy
    public final void a(Throwable th) {
        if (f.compareAndSet(this, 0, 1)) {
            this.e.a(th);
        }
    }
}
