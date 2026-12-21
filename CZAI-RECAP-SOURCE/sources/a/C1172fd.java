package a;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: a.fd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1172fd extends C1877og {
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(C1172fd.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public C1172fd(InterfaceC1567ki interfaceC1567ki, Throwable th, boolean z) {
        if (th == null) {
            th = new CancellationException("Continuation " + interfaceC1567ki + " was cancelled normally");
        }
        super(th, z);
        this._resumed$volatile = 0;
    }
}
