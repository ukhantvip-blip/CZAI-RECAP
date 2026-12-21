package androidx.media3.effect;

import androidx.media3.common.VideoFrameProcessor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2972a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ VideoFrameProcessor.Listener d;

    public /* synthetic */ w(VideoFrameProcessor.Listener listener, int i, int i2, int i3) {
        this.f2972a = i3;
        this.d = listener;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2972a) {
            case 0:
                ((MultipleInputVideoGraph.AnonymousClass1) this.d).lambda$onOutputSizeChanged$0(this.b, this.c);
                break;
            default:
                ((SingleInputVideoGraph.AnonymousClass1) this.d).lambda$onOutputSizeChanged$0(this.b, this.c);
                break;
        }
    }
}
