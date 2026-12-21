package androidx.media3.effect;

import android.content.Context;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class AlphaScale implements GlEffect {
    private final float alphaScale;

    public AlphaScale(float f) {
        Assertions.checkArgument(CrownDrawing.CENTER_Y_DP <= f);
        this.alphaScale = f;
    }

    @Override // androidx.media3.effect.GlEffect
    public boolean isNoOp(int i, int i2) {
        return this.alphaScale == 1.0f;
    }

    @Override // androidx.media3.effect.GlEffect
    public AlphaScaleShaderProgram toGlShaderProgram(Context context, boolean z) {
        return new AlphaScaleShaderProgram(context, z, this.alphaScale);
    }
}
