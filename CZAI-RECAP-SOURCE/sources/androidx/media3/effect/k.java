package androidx.media3.effect;

import androidx.media3.common.VideoFrameProcessingException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements VideoFrameProcessingTaskExecutor.Task {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2960a;
    public final /* synthetic */ DefaultVideoFrameProcessor b;
    public final /* synthetic */ DefaultVideoFrameProcessor.InputStreamInfo c;

    public /* synthetic */ k(DefaultVideoFrameProcessor defaultVideoFrameProcessor, DefaultVideoFrameProcessor.InputStreamInfo inputStreamInfo, int i) {
        this.f2960a = i;
        this.b = defaultVideoFrameProcessor;
        this.c = inputStreamInfo;
    }

    @Override // androidx.media3.effect.VideoFrameProcessingTaskExecutor.Task
    public final void run() throws VideoFrameProcessingException {
        switch (this.f2960a) {
            case 0:
                this.b.lambda$registerInputStream$3(this.c);
                break;
            default:
                this.b.lambda$new$0(this.c);
                break;
        }
    }
}
