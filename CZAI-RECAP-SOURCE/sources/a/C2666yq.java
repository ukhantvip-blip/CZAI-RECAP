package a;

import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.BandwidthMeter;

/* JADX INFO: renamed from: a.yq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2666yq implements H50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2860a;
    public final /* synthetic */ BandwidthMeter b;

    public /* synthetic */ C2666yq(BandwidthMeter bandwidthMeter, int i) {
        this.f2860a = i;
        this.b = bandwidthMeter;
    }

    @Override // a.H50
    public final Object get() {
        switch (this.f2860a) {
            case 0:
                return ExoPlayer.Builder.lambda$setBandwidthMeter$20(this.b);
            default:
                return ExoPlayer.Builder.lambda$new$12(this.b);
        }
    }
}
