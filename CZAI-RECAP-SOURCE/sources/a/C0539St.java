package a;

/* JADX INFO: renamed from: a.St, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0539St extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1134a;
    public final Throwable b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0539St(Throwable th, int i) {
        super(th);
        AbstractC0329Kq.q(i, "callbackName");
        this.f1134a = i;
        this.b = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.b;
    }
}
