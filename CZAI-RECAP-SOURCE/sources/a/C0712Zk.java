package a;

import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;
import androidx.media3.exoplayer.upstream.experimental.ExperimentalBandwidthMeter;

/* JADX INFO: renamed from: a.Zk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0712Zk implements NetworkTypeObserver.Listener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1515a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0712Zk(Object obj, int i) {
        this.f1515a = i;
        this.b = obj;
    }

    @Override // androidx.media3.common.util.NetworkTypeObserver.Listener
    public final void onNetworkTypeChanged(int i) {
        switch (this.f1515a) {
            case 0:
                ((DefaultBandwidthMeter) this.b).onNetworkTypeChanged(i);
                break;
            default:
                ((ExperimentalBandwidthMeter) this.b).onNetworkTypeChanged(i);
                break;
        }
    }
}
