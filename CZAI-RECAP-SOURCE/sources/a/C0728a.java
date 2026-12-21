package a;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: a.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0728a extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient Object f1525a;

    public C0728a(Object obj) {
        super("Flow was aborted, no more elements needed");
        this.f1525a = obj;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
