package androidx.media3.exoplayer.scheduler;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3005a;
    public final /* synthetic */ RequirementsWatcher.NetworkCallback b;

    public /* synthetic */ a(RequirementsWatcher.NetworkCallback networkCallback, int i) {
        this.f3005a = i;
        this.b = networkCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3005a) {
            case 0:
                this.b.lambda$postCheckRequirements$0();
                break;
            default:
                this.b.lambda$postRecheckNotMetNetworkRequirements$1();
                break;
        }
    }
}
