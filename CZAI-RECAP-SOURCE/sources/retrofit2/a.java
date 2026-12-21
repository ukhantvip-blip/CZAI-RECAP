package retrofit2;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3288a;
    public final /* synthetic */ DefaultCallAdapterFactory.ExecutorCallbackCall.AnonymousClass1 b;
    public final /* synthetic */ Callback c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a(DefaultCallAdapterFactory.ExecutorCallbackCall.AnonymousClass1 anonymousClass1, Callback callback, Object obj, int i) {
        this.f3288a = i;
        this.b = anonymousClass1;
        this.c = callback;
        this.d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3288a) {
            case 0:
                this.b.lambda$onResponse$0(this.c, (Response) this.d);
                break;
            default:
                this.b.lambda$onFailure$1(this.c, (Throwable) this.d);
                break;
        }
    }
}
