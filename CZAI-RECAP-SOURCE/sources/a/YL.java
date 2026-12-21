package a;

import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.OfflineLicenseHelper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class YL implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1440a;
    public final /* synthetic */ OfflineLicenseHelper b;
    public final /* synthetic */ DrmSession c;
    public final /* synthetic */ K00 d;

    public /* synthetic */ YL(K00 k00, DrmSession drmSession, OfflineLicenseHelper offlineLicenseHelper) {
        this.f1440a = 1;
        this.b = offlineLicenseHelper;
        this.c = drmSession;
        this.d = k00;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1440a) {
            case 0:
                this.b.lambda$getLicenseDurationRemainingSec$0(this.d, this.c);
                break;
            case 1:
                this.b.lambda$acquireFirstSessionOnHandlerThread$3(this.c, this.d);
                break;
            default:
                this.b.lambda$acquireSessionAndGetOfflineLicenseKeySetIdOnHandlerThread$1(this.d, this.c);
                break;
        }
    }

    public /* synthetic */ YL(OfflineLicenseHelper offlineLicenseHelper, K00 k00, DrmSession drmSession, int i) {
        this.f1440a = i;
        this.b = offlineLicenseHelper;
        this.d = k00;
        this.c = drmSession;
    }
}
