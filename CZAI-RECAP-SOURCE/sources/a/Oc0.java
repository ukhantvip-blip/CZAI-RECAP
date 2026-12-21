package a;

import androidx.media3.exoplayer.video.VideoRendererEventListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Oc0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f883a = 0;
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ Oc0(VideoRendererEventListener.EventDispatcher eventDispatcher, int i, long j) {
        this.b = eventDispatcher;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f883a) {
            case 0:
                this.b.lambda$droppedFrames$3(this.d, this.c);
                break;
            default:
                this.b.lambda$reportVideoFrameProcessingOffset$4(this.c, this.d);
                break;
        }
    }

    public /* synthetic */ Oc0(VideoRendererEventListener.EventDispatcher eventDispatcher, long j, int i) {
        this.b = eventDispatcher;
        this.c = j;
        this.d = i;
    }
}
