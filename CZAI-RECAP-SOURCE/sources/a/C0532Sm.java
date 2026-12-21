package a;

import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: renamed from: a.Sm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0532Sm implements InterfaceC0558Tm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Future f1128a;

    public C0532Sm(ScheduledFuture scheduledFuture) {
        this.f1128a = scheduledFuture;
    }

    @Override // a.InterfaceC0558Tm
    public final void dispose() {
        this.f1128a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f1128a + ']';
    }
}
