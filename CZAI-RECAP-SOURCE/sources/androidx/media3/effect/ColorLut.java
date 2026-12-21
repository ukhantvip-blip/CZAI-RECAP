package androidx.media3.effect;

import android.content.Context;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface ColorLut extends GlEffect {
    int getLength(long j);

    int getLutTextureId(long j);

    void release();

    @Override // androidx.media3.effect.GlEffect
    default GlShaderProgram toGlShaderProgram(Context context, boolean z) {
        return new ColorLutShaderProgram(context, this, z);
    }
}
