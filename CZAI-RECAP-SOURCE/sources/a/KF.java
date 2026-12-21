package a;

import androidx.media3.common.util.Clock;
import androidx.media3.exoplayer.upstream.experimental.SlidingWeightedAverageBandwidthStatistic;
import com.recapai.app.MainActivity;
import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KF implements InterfaceC0895c40, SlidingWeightedAverageBandwidthStatistic.SampleEvictionFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f651a;
    public final /* synthetic */ Object b;

    public /* synthetic */ KF(long j, Clock clock) {
        this.f651a = j;
        this.b = clock;
    }

    @Override // a.InterfaceC0895c40
    public boolean a() {
        return MainActivity.onCreate$lambda$4((IU) this.b, this.f651a);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.SlidingWeightedAverageBandwidthStatistic.SampleEvictionFunction
    public boolean shouldEvictSample(Deque deque) {
        return SlidingWeightedAverageBandwidthStatistic.lambda$getAgeBasedEvictionFunction$1(this.f651a, (Clock) this.b, deque);
    }

    public /* synthetic */ KF(IU iu, long j) {
        this.b = iu;
        this.f651a = j;
    }
}
