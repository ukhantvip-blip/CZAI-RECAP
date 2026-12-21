package androidx.media3.effect;

import android.content.Context;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class RgbFilter implements RgbMatrix {
    private static final int COLOR_FILTER_GRAYSCALE_INDEX = 1;
    private static final int COLOR_FILTER_INVERTED_INDEX = 2;
    private final int colorFilter;
    private Boolean useHdr;
    private static final float[] FILTER_MATRIX_GRAYSCALE_SDR = {0.2126f, 0.2126f, 0.2126f, CrownDrawing.CENTER_Y_DP, 0.7152f, 0.7152f, 0.7152f, CrownDrawing.CENTER_Y_DP, 0.0722f, 0.0722f, 0.0722f, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, 1.0f};
    private static final float[] FILTER_MATRIX_GRAYSCALE_HDR = {0.2627f, 0.2627f, 0.2627f, CrownDrawing.CENTER_Y_DP, 0.678f, 0.678f, 0.678f, CrownDrawing.CENTER_Y_DP, 0.0593f, 0.0593f, 0.0593f, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, 1.0f};
    private static final float[] FILTER_MATRIX_INVERTED = {-1.0f, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, -1.0f, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, -1.0f, CrownDrawing.CENTER_Y_DP, 1.0f, 1.0f, 1.0f, 1.0f};

    private RgbFilter(int i) {
        this.colorFilter = i;
    }

    private void checkForConsistentHdrSetting(boolean z) {
        Boolean bool = this.useHdr;
        if (bool == null) {
            this.useHdr = Boolean.valueOf(z);
        } else {
            Assertions.checkState(bool.booleanValue() == z, "Changing HDR setting is not supported.");
        }
    }

    public static RgbFilter createGrayscaleFilter() {
        return new RgbFilter(1);
    }

    public static RgbFilter createInvertedFilter() {
        return new RgbFilter(2);
    }

    @Override // androidx.media3.effect.RgbMatrix
    public float[] getMatrix(long j, boolean z) {
        checkForConsistentHdrSetting(z);
        int i = this.colorFilter;
        if (i == 1) {
            return z ? FILTER_MATRIX_GRAYSCALE_HDR : FILTER_MATRIX_GRAYSCALE_SDR;
        }
        if (i == 2) {
            return FILTER_MATRIX_INVERTED;
        }
        throw new IllegalStateException("Invalid color filter " + this.colorFilter);
    }

    @Override // androidx.media3.effect.RgbMatrix, androidx.media3.effect.GlEffect
    public BaseGlShaderProgram toGlShaderProgram(Context context, boolean z) {
        checkForConsistentHdrSetting(z);
        return super.toGlShaderProgram(context, z);
    }
}
