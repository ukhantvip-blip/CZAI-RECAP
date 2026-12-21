package androidx.media3.effect;

import a.AbstractC0386Mw;
import a.C2746zs;
import a.WU;
import android.content.Context;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface RgbMatrix extends GlEffect {
    float[] getMatrix(long j, boolean z);

    @Override // androidx.media3.effect.GlEffect
    default BaseGlShaderProgram toGlShaderProgram(Context context, boolean z) {
        C2746zs c2746zs = AbstractC0386Mw.b;
        return DefaultShaderProgram.create(context, WU.e, AbstractC0386Mw.t(this), z);
    }
}
