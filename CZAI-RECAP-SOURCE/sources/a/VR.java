package a;

import androidx.media3.common.util.GlUtil;
import androidx.media3.effect.SeparableConvolutionShaderProgram;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import com.recapai.app.ui.screens.PreviewBlurShaderProgram;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VR implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1282a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ VR(Object obj, Object obj2, long j, int i) {
        this.f1282a = i;
        this.d = obj;
        this.b = obj2;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1282a) {
            case 0:
                PreviewBlurShaderProgram.queueInputFrame$lambda$5((PreviewBlurShaderProgram) this.d, (GlUtil.GlException) this.b, this.c);
                break;
            case 1:
                ((SeparableConvolutionShaderProgram) this.d).lambda$queueInputFrame$1((GlUtil.GlException) this.b, this.c);
                break;
            default:
                ((VideoRendererEventListener.EventDispatcher) this.d).lambda$renderedFirstFrame$6(this.b, this.c);
                break;
        }
    }
}
