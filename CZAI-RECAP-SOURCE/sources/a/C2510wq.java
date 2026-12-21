package a;

import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.RenderersFactory;

/* JADX INFO: renamed from: a.wq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2510wq implements H50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2751a;
    public final /* synthetic */ RenderersFactory b;

    public /* synthetic */ C2510wq(RenderersFactory renderersFactory, int i) {
        this.f2751a = i;
        this.b = renderersFactory;
    }

    @Override // a.H50
    public final Object get() {
        switch (this.f2751a) {
            case 0:
                return ExoPlayer.Builder.lambda$setRenderersFactory$16(this.b);
            case 1:
                return ExoPlayer.Builder.lambda$new$6(this.b);
            case 2:
                return ExoPlayer.Builder.lambda$new$2(this.b);
            default:
                return ExoPlayer.Builder.lambda$new$8(this.b);
        }
    }
}
