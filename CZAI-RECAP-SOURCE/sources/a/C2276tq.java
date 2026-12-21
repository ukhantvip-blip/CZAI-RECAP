package a;

import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.LoadControl;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: a.tq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2276tq implements H50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2582a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C2276tq(Object obj, int i) {
        this.f2582a = i;
        this.b = obj;
    }

    @Override // a.H50
    public final Object get() {
        switch (this.f2582a) {
            case 0:
                return ExoPlayer.Builder.lambda$setLoadControl$19((LoadControl) this.b);
            case 1:
                return ExoPlayer.Builder.lambda$new$11((LoadControl) this.b);
            default:
                return Boolean.valueOf(((AtomicBoolean) this.b).get());
        }
    }
}
