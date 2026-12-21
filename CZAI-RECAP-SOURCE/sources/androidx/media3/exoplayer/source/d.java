package androidx.media3.exoplayer.source;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3012a;
    public final /* synthetic */ ProgressiveMediaPeriod b;

    public /* synthetic */ d(ProgressiveMediaPeriod progressiveMediaPeriod, int i) {
        this.f3012a = i;
        this.b = progressiveMediaPeriod;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3012a) {
            case 0:
                this.b.lambda$onLengthKnown$2();
                break;
            case 1:
                this.b.maybeFinishPrepare();
                break;
            default:
                this.b.lambda$new$0();
                break;
        }
    }
}
