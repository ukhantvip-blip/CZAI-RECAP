package a;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AS implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f134a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ AS(Runnable runnable, int i) {
        this.f134a = i;
        this.b = runnable;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        switch (this.f134a) {
            case 0:
                this.b.run();
                break;
            default:
                this.b.run();
                break;
        }
    }
}
