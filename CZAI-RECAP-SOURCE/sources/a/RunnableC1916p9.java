package a;

import androidx.media3.exoplayer.audio.AudioRendererEventListener;

/* JADX INFO: renamed from: a.p9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1916p9 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2326a;
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ RunnableC1916p9(AudioRendererEventListener.EventDispatcher eventDispatcher, Exception exc, int i) {
        this.f2326a = i;
        this.b = eventDispatcher;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2326a) {
            case 0:
                this.b.lambda$audioCodecError$9(this.c);
                break;
            default:
                this.b.lambda$audioSinkError$8(this.c);
                break;
        }
    }
}
