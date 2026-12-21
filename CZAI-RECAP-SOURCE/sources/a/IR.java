package a;

import androidx.media3.exoplayer.source.preload.PreloadMediaSource;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class IR implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f560a;
    public final /* synthetic */ PreloadMediaSource b;

    public /* synthetic */ IR(PreloadMediaSource preloadMediaSource, int i) {
        this.f560a = i;
        this.b = preloadMediaSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f560a) {
            case 0:
                this.b.lambda$releasePreloadMediaSource$3();
                break;
            default:
                this.b.lambda$clear$1();
                break;
        }
    }
}
