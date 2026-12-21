package a;

import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: renamed from: a.xq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2588xq implements H50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2807a;
    public final /* synthetic */ MediaSource.Factory b;

    public /* synthetic */ C2588xq(MediaSource.Factory factory, int i) {
        this.f2807a = i;
        this.b = factory;
    }

    @Override // a.H50
    public final Object get() {
        switch (this.f2807a) {
            case 0:
                return ExoPlayer.Builder.lambda$new$7(this.b);
            case 1:
                return ExoPlayer.Builder.lambda$new$9(this.b);
            case 2:
                return ExoPlayer.Builder.lambda$new$5(this.b);
            default:
                return ExoPlayer.Builder.lambda$setMediaSourceFactory$17(this.b);
        }
    }
}
