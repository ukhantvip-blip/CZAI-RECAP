package a;

/* JADX INFO: renamed from: a.tm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2272tm extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient InterfaceC0372Mi f2579a;

    public C2272tm(InterfaceC0372Mi interfaceC0372Mi) {
        this.f2579a = interfaceC0372Mi;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.f2579a.toString();
    }
}
