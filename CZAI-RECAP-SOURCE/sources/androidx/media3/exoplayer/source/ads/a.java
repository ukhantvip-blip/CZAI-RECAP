package androidx.media3.exoplayer.source.ads;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3007a;
    public final /* synthetic */ AdsMediaSource b;
    public final /* synthetic */ AdsMediaSource.ComponentListener c;

    public /* synthetic */ a(AdsMediaSource adsMediaSource, AdsMediaSource.ComponentListener componentListener, int i) {
        this.f3007a = i;
        this.b = adsMediaSource;
        this.c = componentListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3007a) {
            case 0:
                this.b.lambda$prepareSourceInternal$0(this.c);
                break;
            default:
                this.b.lambda$releaseSourceInternal$1(this.c);
                break;
        }
    }
}
