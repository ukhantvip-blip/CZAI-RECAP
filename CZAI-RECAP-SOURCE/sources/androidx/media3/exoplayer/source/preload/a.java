package androidx.media3.exoplayer.source.preload;

import a.InterfaceC2168sR;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements InterfaceC2168sR {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3014a;

    public /* synthetic */ a(int i) {
        this.f3014a = i;
    }

    @Override // a.InterfaceC2168sR
    public final boolean apply(Object obj) {
        DefaultPreloadManager.Status status = (DefaultPreloadManager.Status) obj;
        switch (this.f3014a) {
            case 0:
                return DefaultPreloadManager.SourcePreloadControl.lambda$onTracksSelected$1(status);
            default:
                return DefaultPreloadManager.SourcePreloadControl.lambda$onSourcePrepared$0(status);
        }
    }
}
