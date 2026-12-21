package androidx.media3.exoplayer.source.preload;

import androidx.media3.exoplayer.source.MediaPeriod;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3016a;
    public final /* synthetic */ PreloadMediaSource.PreloadMediaPeriodCallback b;
    public final /* synthetic */ MediaPeriod c;

    public /* synthetic */ c(PreloadMediaSource.PreloadMediaPeriodCallback preloadMediaPeriodCallback, MediaPeriod mediaPeriod, int i) {
        this.f3016a = i;
        this.b = preloadMediaPeriodCallback;
        this.c = mediaPeriod;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3016a) {
            case 0:
                this.b.lambda$onPrepared$0(this.c);
                break;
            default:
                this.b.lambda$onContinueLoadingRequested$1(this.c);
                break;
        }
    }
}
