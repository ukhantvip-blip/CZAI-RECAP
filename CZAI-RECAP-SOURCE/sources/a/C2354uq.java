package a;

import androidx.media3.common.util.Clock;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.analytics.AnalyticsCollector;

/* JADX INFO: renamed from: a.uq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2354uq implements InterfaceC1501ju {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2633a;
    public final /* synthetic */ AnalyticsCollector b;

    public /* synthetic */ C2354uq(AnalyticsCollector analyticsCollector, int i) {
        this.f2633a = i;
        this.b = analyticsCollector;
    }

    @Override // a.InterfaceC1501ju
    public final Object apply(Object obj) {
        switch (this.f2633a) {
            case 0:
                return ExoPlayer.Builder.lambda$setAnalyticsCollector$21(this.b, (Clock) obj);
            default:
                return ExoPlayer.Builder.lambda$new$13(this.b, (Clock) obj);
        }
    }
}
