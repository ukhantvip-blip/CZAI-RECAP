package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.exoplayer.source.MediaLoadData;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3002a;
    public final /* synthetic */ MediaSourceList.ForwardingEventListener b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ MediaLoadData d;

    public /* synthetic */ q(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, MediaLoadData mediaLoadData, int i) {
        this.f3002a = i;
        this.b = forwardingEventListener;
        this.c = pair;
        this.d = mediaLoadData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3002a) {
            case 0:
                this.b.lambda$onUpstreamDiscarded$4(this.c, this.d);
                break;
            default:
                this.b.lambda$onDownstreamFormatChanged$5(this.c, this.d);
                break;
        }
    }
}
