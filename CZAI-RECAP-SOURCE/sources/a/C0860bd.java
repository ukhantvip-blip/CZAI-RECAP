package a;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: a.bd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0860bd extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0860bd f1617a = new C0860bd();

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
