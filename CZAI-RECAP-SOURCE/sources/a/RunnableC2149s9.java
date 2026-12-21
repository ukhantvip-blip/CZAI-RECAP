package a;

import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.video.VideoRendererEventListener;

/* JADX INFO: renamed from: a.s9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2149s9 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2485a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ RunnableC2149s9(Object obj, String str, long j, long j2, int i) {
        this.f2485a = i;
        this.e = obj;
        this.b = str;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2485a) {
            case 0:
                ((AudioRendererEventListener.EventDispatcher) this.e).lambda$decoderInitialized$1(this.b, this.c, this.d);
                break;
            default:
                ((VideoRendererEventListener.EventDispatcher) this.e).lambda$decoderInitialized$1(this.b, this.c, this.d);
                break;
        }
    }
}
