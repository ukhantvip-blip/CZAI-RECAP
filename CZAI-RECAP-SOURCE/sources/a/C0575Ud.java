package a;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: a.Ud, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0575Ud extends CancellationException {
    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
