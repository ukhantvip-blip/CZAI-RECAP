package androidx.media3.effect;

import android.util.Pair;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class OverlaySettings {
    public final float alphaScale;
    public final Pair<Float, Float> backgroundFrameAnchor;
    public final float hdrLuminanceMultiplier;
    public final Pair<Float, Float> overlayFrameAnchor;
    public final float rotationDegrees;
    public final Pair<Float, Float> scale;

    public static final class Builder {
        private float alphaScale;
        private Pair<Float, Float> backgroundFrameAnchor;
        private float hdrLuminanceMultiplier;
        private Pair<Float, Float> overlayFrameAnchor;
        private float rotationDegrees;
        private Pair<Float, Float> scale;

        public OverlaySettings build() {
            return new OverlaySettings(this.alphaScale, this.backgroundFrameAnchor, this.overlayFrameAnchor, this.scale, this.rotationDegrees, this.hdrLuminanceMultiplier);
        }

        @CanIgnoreReturnValue
        public Builder setAlphaScale(float f) {
            Assertions.checkArgument(CrownDrawing.CENTER_Y_DP <= f, "alphaScale needs to be greater than or equal to zero.");
            this.alphaScale = f;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setBackgroundFrameAnchor(float f, float f2) {
            boolean z = false;
            Assertions.checkArgument(-1.0f <= f && f <= 1.0f);
            if (-1.0f <= f2 && f2 <= 1.0f) {
                z = true;
            }
            Assertions.checkArgument(z);
            this.backgroundFrameAnchor = Pair.create(Float.valueOf(f), Float.valueOf(f2));
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setHdrLuminanceMultiplier(float f) {
            this.hdrLuminanceMultiplier = f;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setOverlayFrameAnchor(float f, float f2) {
            boolean z = false;
            Assertions.checkArgument(-1.0f <= f && f <= 1.0f);
            if (-1.0f <= f2 && f2 <= 1.0f) {
                z = true;
            }
            Assertions.checkArgument(z);
            this.overlayFrameAnchor = Pair.create(Float.valueOf(f), Float.valueOf(f2));
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setRotationDegrees(float f) {
            this.rotationDegrees = f;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setScale(float f, float f2) {
            this.scale = Pair.create(Float.valueOf(f), Float.valueOf(f2));
            return this;
        }

        public Builder() {
            Float fValueOf = Float.valueOf(1.0f);
            this.alphaScale = 1.0f;
            Float fValueOf2 = Float.valueOf(CrownDrawing.CENTER_Y_DP);
            this.backgroundFrameAnchor = Pair.create(fValueOf2, fValueOf2);
            this.overlayFrameAnchor = Pair.create(fValueOf2, fValueOf2);
            this.scale = Pair.create(fValueOf, fValueOf);
            this.rotationDegrees = CrownDrawing.CENTER_Y_DP;
            this.hdrLuminanceMultiplier = 1.0f;
        }

        private Builder(OverlaySettings overlaySettings) {
            this.alphaScale = overlaySettings.alphaScale;
            this.backgroundFrameAnchor = overlaySettings.backgroundFrameAnchor;
            this.overlayFrameAnchor = overlaySettings.overlayFrameAnchor;
            this.scale = overlaySettings.scale;
            this.rotationDegrees = overlaySettings.rotationDegrees;
        }
    }

    public Builder buildUpon() {
        return new Builder();
    }

    private OverlaySettings(float f, Pair<Float, Float> pair, Pair<Float, Float> pair2, Pair<Float, Float> pair3, float f2, float f3) {
        this.alphaScale = f;
        this.backgroundFrameAnchor = pair;
        this.overlayFrameAnchor = pair2;
        this.scale = pair3;
        this.rotationDegrees = f2;
        this.hdrLuminanceMultiplier = f3;
    }
}
