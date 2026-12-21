package androidx.media3.exoplayer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2987a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j(Object obj, int i, Object obj2) {
        this.f2987a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2987a) {
            case 0:
                ((ExoPlayerImpl) this.b).lambda$new$1((ExoPlayerImplInternal.PlaybackInfoUpdate) this.c);
                break;
            default:
                ((ExoPlayerImplInternal) this.b).lambda$sendMessageToTargetThread$1((PlayerMessage) this.c);
                break;
        }
    }
}
