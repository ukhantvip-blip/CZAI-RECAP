package a;

import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.trackselection.TrackSelector;

/* JADX INFO: renamed from: a.zq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2744zq implements H50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2917a;
    public final /* synthetic */ TrackSelector b;

    public /* synthetic */ C2744zq(TrackSelector trackSelector, int i) {
        this.f2917a = i;
        this.b = trackSelector;
    }

    @Override // a.H50
    public final Object get() {
        switch (this.f2917a) {
            case 0:
                return ExoPlayer.Builder.lambda$new$10(this.b);
            default:
                return ExoPlayer.Builder.lambda$setTrackSelector$18(this.b);
        }
    }
}
