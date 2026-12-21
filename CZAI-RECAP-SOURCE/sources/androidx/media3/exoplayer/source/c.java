package androidx.media3.exoplayer.source;

import a.InterfaceC1501ju;
import androidx.media3.common.util.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements InterfaceC1501ju, Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3011a;

    public /* synthetic */ c(int i) {
        this.f3011a = i;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        switch (this.f3011a) {
            case 1:
                SampleQueue.lambda$new$0((SampleQueue.SharedSampleMetadata) obj);
                break;
            default:
                SpannedData.lambda$new$0(obj);
                break;
        }
    }

    @Override // a.InterfaceC1501ju
    public Object apply(Object obj) {
        return MergingMediaPeriod.lambda$selectTracks$0((MediaPeriod) obj);
    }
}
