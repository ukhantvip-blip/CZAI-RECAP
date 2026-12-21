package androidx.media3.exoplayer;

import a.C0309Jw;
import android.util.Pair;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2997a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o(Object obj, Object obj2, Object obj3, int i) {
        this.f2997a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2997a) {
            case 0:
                ((MediaPeriodQueue) this.b).lambda$notifyQueueUpdate$0((C0309Jw) this.c, (MediaSource.MediaPeriodId) this.d);
                break;
            default:
                ((MediaSourceList.ForwardingEventListener) this.b).lambda$onDrmSessionManagerError$8((Pair) this.c, (Exception) this.d);
                break;
        }
    }
}
