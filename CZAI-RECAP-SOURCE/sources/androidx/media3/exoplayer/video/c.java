package androidx.media3.exoplayer.video;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3026a;
    public final /* synthetic */ CompositingVideoSinkProvider.VideoSinkImpl b;
    public final /* synthetic */ VideoSink.Listener c;

    public /* synthetic */ c(CompositingVideoSinkProvider.VideoSinkImpl videoSinkImpl, VideoSink.Listener listener, int i) {
        this.f3026a = i;
        this.b = videoSinkImpl;
        this.c = listener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3026a) {
            case 0:
                this.b.lambda$onFrameDropped$1(this.c);
                break;
            default:
                this.b.lambda$onFirstFrameRendered$0(this.c);
                break;
        }
    }
}
