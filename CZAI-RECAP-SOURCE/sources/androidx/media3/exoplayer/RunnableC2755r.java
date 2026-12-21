package androidx.media3.exoplayer;

import android.util.Pair;

/* JADX INFO: renamed from: androidx.media3.exoplayer.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2755r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3003a;
    public final /* synthetic */ MediaSourceList.ForwardingEventListener b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ RunnableC2755r(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, int i) {
        this.f3003a = i;
        this.b = forwardingEventListener;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3003a) {
            case 0:
                this.b.lambda$onDrmKeysLoaded$7(this.c);
                break;
            case 1:
                this.b.lambda$onDrmKeysRemoved$10(this.c);
                break;
            case 2:
                this.b.lambda$onDrmKeysRestored$9(this.c);
                break;
            default:
                this.b.lambda$onDrmSessionReleased$11(this.c);
                break;
        }
    }
}
