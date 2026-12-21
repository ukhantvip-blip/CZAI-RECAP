package androidx.media3.effect;

import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public abstract class TextureOverlay {
    private static final float[] IDENTITY_MATRIX = GlUtil.create4x4IdentityMatrix();

    public void configure(Size size) {
    }

    public OverlaySettings getOverlaySettings(long j) {
        return new OverlaySettings.Builder().build();
    }

    public abstract int getTextureId(long j);

    public abstract Size getTextureSize(long j);

    public float[] getVertexTransformation(long j) {
        return IDENTITY_MATRIX;
    }

    public void release() {
    }
}
