package a;

import androidx.media3.exoplayer.video.CompositingVideoSinkProvider;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L8 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f696a;

    public /* synthetic */ L8(int i) {
        this.f696a = i;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f696a) {
            case 0:
                M8.f0().h.i.execute(runnable);
                break;
            case 1:
                CompositingVideoSinkProvider.lambda$static$0(runnable);
                break;
            case 2:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
