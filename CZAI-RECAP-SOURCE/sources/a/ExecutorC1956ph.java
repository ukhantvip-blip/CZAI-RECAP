package a;

import android.os.Handler;
import android.view.Choreographer;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.HandlerWrapper;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: a.ph, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExecutorC1956ph implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2352a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ExecutorC1956ph(Object obj, int i) {
        this.f2352a = i;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f2352a) {
            case 0:
                ((HandlerWrapper) this.b).post(runnable);
                break;
            case 1:
                ((Handler) this.b).post(runnable);
                break;
            case 2:
                ((SimpleBasePlayer) this.b).postOrRunOnApplicationHandler(runnable);
                break;
            default:
                ((Choreographer) this.b).postFrameCallback(new AS(runnable, 1));
                break;
        }
    }
}
