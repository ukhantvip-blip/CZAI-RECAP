package a;

import android.os.Handler;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import com.recapai.app.RecapApplication;
import com.recapai.app.RecapApplication$installMainThreadWatchdog$ping$1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EG implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f341a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ EG(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f341a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f341a) {
            case 0:
                ((MediaSourceEventListener.EventDispatcher) this.b).lambda$upstreamDiscarded$4((MediaSourceEventListener) this.c, (MediaSource.MediaPeriodId) this.d, (MediaLoadData) this.e);
                break;
            default:
                RecapApplication.installMainThreadWatchdog$lambda$15((Handler) this.b, (RecapApplication$installMainThreadWatchdog$ping$1) this.c, (RecapApplication) this.d, (IU) this.e);
                break;
        }
    }
}
