package androidx.media3.exoplayer.drm;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2982a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i) {
        this.f2982a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2982a) {
            case 0:
                ((DefaultDrmSessionManager.PreacquiredSessionReference) this.b).lambda$release$1();
                break;
            default:
                ((DefaultDrmSession) this.b).release(null);
                break;
        }
    }
}
