package a;

/* JADX INFO: loaded from: classes.dex */
public final class C {
    public static final C b = new C(new B("Failure occurred while trying to finish a future."));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f219a;

    public C(Throwable th) {
        th.getClass();
        this.f219a = th;
    }
}
