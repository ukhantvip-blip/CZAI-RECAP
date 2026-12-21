package androidx.media3.effect;

import android.util.Pair;
import androidx.media3.common.GlTextureInfo;
import androidx.media3.common.SurfaceInfo;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements VideoFrameProcessingTaskExecutor.Task {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2953a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c(Object obj, int i, Object obj2) {
        this.f2953a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // androidx.media3.effect.VideoFrameProcessingTaskExecutor.Task
    public final void run() {
        switch (this.f2953a) {
            case 0:
                ((ChainingGlShaderProgramListener) this.b).lambda$onInputFrameProcessed$0((GlTextureInfo) this.c);
                break;
            case 1:
                ((ExternalTextureManager) this.b).lambda$setSamplingGlShaderProgram$3((GlShaderProgram) this.c);
                break;
            case 2:
                ((FinalShaderProgramWrapper) this.b).lambda$setOutputSurfaceInfo$2((SurfaceInfo) this.c);
                break;
            case 3:
                ((FrameConsumptionManager) this.b).lambda$onReadyToAcceptInputFrame$0((Pair) this.c);
                break;
            case 4:
                ((TexIdTextureManager) this.b).lambda$onInputFrameProcessed$0((GlTextureInfo) this.c);
                break;
            default:
                ((VideoFrameProcessingTaskExecutor) this.b).lambda$flush$2((CountDownLatch) this.c);
                break;
        }
    }
}
