package a;

import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.source.preload.PreloadMediaSource;

/* JADX INFO: renamed from: a.m9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1682m9 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2164a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ RunnableC1682m9(Object obj, long j, int i) {
        this.f2164a = i;
        this.c = obj;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2164a) {
            case 0:
                ((AudioRendererEventListener.EventDispatcher) this.c).lambda$positionAdvancing$3(this.b);
                break;
            default:
                ((PreloadMediaSource) this.c).lambda$preload$0(this.b);
                break;
        }
    }
}
