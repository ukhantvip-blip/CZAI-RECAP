package androidx.media3.exoplayer.video;

import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.VideoSize;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3025a;
    public final /* synthetic */ CompositingVideoSinkProvider.VideoSinkImpl b;
    public final /* synthetic */ VideoSink.Listener c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b(CompositingVideoSinkProvider.VideoSinkImpl videoSinkImpl, VideoSink.Listener listener, Object obj, int i) {
        this.f3025a = i;
        this.b = videoSinkImpl;
        this.c = listener;
        this.d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3025a) {
            case 0:
                this.b.lambda$onVideoSizeChanged$2(this.c, (VideoSize) this.d);
                break;
            default:
                this.b.lambda$onError$3(this.c, (VideoFrameProcessingException) this.d);
                break;
        }
    }
}
