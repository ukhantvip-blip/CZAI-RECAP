package a;

import androidx.media3.exoplayer.drm.DrmSessionEventListener;

/* JADX INFO: renamed from: a.ho, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1341ho implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1928a;
    public final /* synthetic */ DrmSessionEventListener.EventDispatcher b;
    public final /* synthetic */ DrmSessionEventListener c;

    public /* synthetic */ RunnableC1341ho(DrmSessionEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener drmSessionEventListener, int i) {
        this.f1928a = i;
        this.b = eventDispatcher;
        this.c = drmSessionEventListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1928a) {
            case 0:
                this.b.lambda$drmKeysRemoved$4(this.c);
                break;
            case 1:
                this.b.lambda$drmKeysRestored$3(this.c);
                break;
            case 2:
                this.b.lambda$drmKeysLoaded$1(this.c);
                break;
            default:
                this.b.lambda$drmSessionReleased$5(this.c);
                break;
        }
    }
}
