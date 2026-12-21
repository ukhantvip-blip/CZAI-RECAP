package androidx.media3.exoplayer.source.ads;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3009a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c(Object obj, int i, Object obj2) {
        this.f3009a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3009a) {
            case 0:
                ((AdsMediaSource.AdPrepareListener) this.b).lambda$onPrepareComplete$0((MediaSource.MediaPeriodId) this.c);
                break;
            default:
                ((AdsMediaSource.ComponentListener) this.b).lambda$onAdPlaybackState$0((AdPlaybackState) this.c);
                break;
        }
    }
}
