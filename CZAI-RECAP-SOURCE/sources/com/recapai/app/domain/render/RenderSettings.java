package com.recapai.app.domain.render;

import a.AbstractC0155Dy;
import a.AbstractC0329Kq;
import a.AbstractC0949cl;
import a.AbstractC1324hb;
import a.AbstractC1753n50;
import a.AbstractC2146s70;
import a.AbstractC2205sx;
import a.LM;
import a.TO;
import a.Z20;
import androidx.media3.common.C;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.recapai.app.data.media.AudioExtractorKt;
import com.recapai.app.ui.screens.SelfTestSettingsMarker;
import com.recapai.app.ui.theme.CrownDrawing;
import java.util.List;
import okhttp3.internal.http2.Http2Connection;

/* JADX INFO: loaded from: classes.dex */
public final class RenderSettings {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);

    @SerializedName("autoSaveSrt")
    private final boolean autoSaveSrt;

    @SerializedName("baseLocked")
    private final boolean baseLocked;

    @SerializedName("blurEnabled")
    private final boolean blurEnabled;

    @SerializedName("blurH")
    private final double blurH;

    @SerializedName("blurStrength")
    private final int blurStrength;

    @SerializedName("blurW")
    private final double blurW;

    @SerializedName("blurX")
    private final double blurX;

    @SerializedName("blurY")
    private final double blurY;

    @SerializedName("frameFill")
    private final String frameFill;

    @SerializedName("logoEnabled")
    private final boolean logoEnabled;

    @SerializedName("logoId")
    private final String logoId;

    @SerializedName("logoOpacity")
    private final float logoOpacity;

    @SerializedName("logoPosX")
    private final float logoPosX;

    @SerializedName("logoPosY")
    private final float logoPosY;

    @SerializedName("logoRotation")
    private final float logoRotation;

    @SerializedName("logoSize")
    private final float logoSize;

    @SerializedName("mirrorMode")
    private final String mirrorMode;

    @SerializedName("originalZoom")
    private final double originalZoom;

    @SerializedName("overlaysLocked")
    private final boolean overlaysLocked;

    @SerializedName("positionsLocked")
    private final boolean positionsLocked;

    @SerializedName("ratio")
    private final String ratio;

    @SerializedName("subtitleBackground")
    private final boolean subtitleBackground;

    @SerializedName("subtitleColorArgb")
    private final int subtitleColorArgb;

    @SerializedName("subtitleFontId")
    private final String subtitleFontId;

    @SerializedName("subtitleFontScale")
    private final float subtitleFontScale;

    @SerializedName("subtitlePosBottom")
    private final float subtitlePosBottom;

    @SerializedName("subtitlePosX")
    private final float subtitlePosX;

    @SerializedName("subtitleShortChunks")
    private final boolean subtitleShortChunks;

    @SerializedName("subtitlesEnabled")
    private final boolean subtitlesEnabled;

    @SerializedName("textWatermarkEnabled")
    private final boolean textWatermarkEnabled;

    @SerializedName("textWatermarkOpacity")
    private final float textWatermarkOpacity;

    @SerializedName("textWatermarkRotation")
    private final float textWatermarkRotation;

    @SerializedName("textWatermarkSize")
    private final float textWatermarkSize;

    @SerializedName("textWatermarkSpeed")
    private final float textWatermarkSpeed;

    @SerializedName("textWatermarkText")
    private final String textWatermarkText;

    @SerializedName("textWatermarkWalkSeed")
    private final long textWatermarkWalkSeed;

    @SerializedName("videoPosX")
    private final Float videoPosX;

    @SerializedName("videoPosY")
    private final Float videoPosY;

    @SerializedName("videoScale")
    private final float videoScale;

    @SerializedName(SelfTestSettingsMarker.KEY_ZOOM)
    private final double zoom;

    @SerializedName("zoomSeparated")
    private final boolean zoomSeparated;

    public static final class Companion {
        private Companion() {
        }

        public final RenderSettings fromJson(String str) {
            if (str == null || AbstractC1753n50.R0(str)) {
                return new RenderSettings(null, null, 0.0d, false, 0.0d, CrownDrawing.CENTER_Y_DP, null, null, 0L, null, false, false, false, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, CrownDrawing.CENTER_Y_DP, 0, false, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, false, null, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, false, null, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, false, false, false, -1, 511, null);
            }
            try {
                RenderSettings renderSettings = (RenderSettings) new Gson().fromJson(str, RenderSettings.class);
                if (renderSettings == null) {
                    renderSettings = new RenderSettings(null, null, 0.0d, false, 0.0d, CrownDrawing.CENTER_Y_DP, null, null, 0L, null, false, false, false, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, CrownDrawing.CENTER_Y_DP, 0, false, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, false, null, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, false, null, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, false, false, false, -1, 511, null);
                }
                RenderSettings renderSettingsNormalized = renderSettings.normalized();
                return renderSettingsNormalized.getPositionsLocked() ? RenderSettings.copy$default(renderSettingsNormalized, null, null, 0.0d, false, 0.0d, CrownDrawing.CENTER_Y_DP, null, null, 0L, null, false, false, false, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, CrownDrawing.CENTER_Y_DP, 0, false, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, false, null, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, false, null, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, false, true, true, -1, 63, null) : renderSettingsNormalized;
            } catch (Throwable unused) {
                return new RenderSettings(null, null, 0.0d, false, 0.0d, CrownDrawing.CENTER_Y_DP, null, null, 0L, null, false, false, false, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, CrownDrawing.CENTER_Y_DP, 0, false, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, false, null, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, false, null, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, false, false, false, -1, 511, null);
            }
        }

        public final float wrapDegrees(float f) {
            if (Float.isNaN(f) || Float.isInfinite(f)) {
                return CrownDrawing.CENTER_Y_DP;
            }
            float f2 = f % 360.0f;
            if (f2 > 180.0f) {
                f2 -= 360.0f;
            }
            return f2 < -180.0f ? f2 + 360.0f : f2;
        }

        public /* synthetic */ Companion(AbstractC0949cl abstractC0949cl) {
            this();
        }
    }

    public RenderSettings() {
        this(null, null, 0.0d, false, 0.0d, CrownDrawing.CENTER_Y_DP, null, null, 0L, null, false, false, false, false, 0.0d, 0.0d, 0.0d, 0.0d, 0, null, CrownDrawing.CENTER_Y_DP, 0, false, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, false, null, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, false, null, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, false, false, false, -1, 511, null);
    }

    public static /* synthetic */ RenderSettings copy$default(RenderSettings renderSettings, String str, String str2, double d, boolean z, double d2, float f, Float f2, Float f3, long j, String str3, boolean z2, boolean z3, boolean z4, boolean z5, double d3, double d4, double d5, double d6, int i, String str4, float f4, int i2, boolean z6, float f5, float f6, boolean z7, String str5, float f7, float f8, float f9, float f10, boolean z8, String str6, float f11, float f12, float f13, float f14, float f15, boolean z9, boolean z10, boolean z11, int i3, int i4, Object obj) {
        return renderSettings.copy((i3 & 1) != 0 ? renderSettings.ratio : str, (i3 & 2) != 0 ? renderSettings.frameFill : str2, (i3 & 4) != 0 ? renderSettings.zoom : d, (i3 & 8) != 0 ? renderSettings.zoomSeparated : z, (i3 & 16) != 0 ? renderSettings.originalZoom : d2, (i3 & 32) != 0 ? renderSettings.videoScale : f, (i3 & 64) != 0 ? renderSettings.videoPosX : f2, (i3 & 128) != 0 ? renderSettings.videoPosY : f3, (i3 & 256) != 0 ? renderSettings.textWatermarkWalkSeed : j, (i3 & 512) != 0 ? renderSettings.mirrorMode : str3, (i3 & 1024) != 0 ? renderSettings.subtitlesEnabled : z2, (i3 & 2048) != 0 ? renderSettings.subtitleShortChunks : z3, (i3 & 4096) != 0 ? renderSettings.autoSaveSrt : z4, (i3 & 8192) != 0 ? renderSettings.blurEnabled : z5, (i3 & 16384) != 0 ? renderSettings.blurX : d3, (32768 & i3) != 0 ? renderSettings.blurY : d4, (65536 & i3) != 0 ? renderSettings.blurW : d5, (131072 & i3) != 0 ? renderSettings.blurH : d6, (262144 & i3) != 0 ? renderSettings.blurStrength : i, (i3 & 524288) != 0 ? renderSettings.subtitleFontId : str4, (i3 & 1048576) != 0 ? renderSettings.subtitleFontScale : f4, (i3 & 2097152) != 0 ? renderSettings.subtitleColorArgb : i2, (i3 & 4194304) != 0 ? renderSettings.subtitleBackground : z6, (i3 & AudioExtractorKt.COPY_BUFFER_MAX_BYTES) != 0 ? renderSettings.subtitlePosX : f5, (i3 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? renderSettings.subtitlePosBottom : f6, (i3 & 33554432) != 0 ? renderSettings.textWatermarkEnabled : z7, (i3 & 67108864) != 0 ? renderSettings.textWatermarkText : str5, (i3 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? renderSettings.textWatermarkOpacity : f7, (i3 & 268435456) != 0 ? renderSettings.textWatermarkSpeed : f8, (i3 & C.BUFFER_FLAG_LAST_SAMPLE) != 0 ? renderSettings.textWatermarkSize : f9, (i3 & 1073741824) != 0 ? renderSettings.textWatermarkRotation : f10, (i3 & Integer.MIN_VALUE) != 0 ? renderSettings.logoEnabled : z8, (i4 & 1) != 0 ? renderSettings.logoId : str6, (i4 & 2) != 0 ? renderSettings.logoSize : f11, (i4 & 4) != 0 ? renderSettings.logoPosX : f12, (i4 & 8) != 0 ? renderSettings.logoPosY : f13, (i4 & 16) != 0 ? renderSettings.logoOpacity : f14, (i4 & 32) != 0 ? renderSettings.logoRotation : f15, (i4 & 64) != 0 ? renderSettings.positionsLocked : z9, (i4 & 128) != 0 ? renderSettings.overlaysLocked : z10, (i4 & 256) != 0 ? renderSettings.baseLocked : z11);
    }

    private final float sanitizePos(float f) {
        if (Float.isNaN(f)) {
            return 0.5f;
        }
        return AbstractC2205sx.y(f, CrownDrawing.CENTER_Y_DP, 1.0f);
    }

    public final String component1() {
        return this.ratio;
    }

    public final String component10() {
        return this.mirrorMode;
    }

    public final boolean component11() {
        return this.subtitlesEnabled;
    }

    public final boolean component12() {
        return this.subtitleShortChunks;
    }

    public final boolean component13() {
        return this.autoSaveSrt;
    }

    public final boolean component14() {
        return this.blurEnabled;
    }

    public final double component15() {
        return this.blurX;
    }

    public final double component16() {
        return this.blurY;
    }

    public final double component17() {
        return this.blurW;
    }

    public final double component18() {
        return this.blurH;
    }

    public final int component19() {
        return this.blurStrength;
    }

    public final String component2() {
        return this.frameFill;
    }

    public final String component20() {
        return this.subtitleFontId;
    }

    public final float component21() {
        return this.subtitleFontScale;
    }

    public final int component22() {
        return this.subtitleColorArgb;
    }

    public final boolean component23() {
        return this.subtitleBackground;
    }

    public final float component24() {
        return this.subtitlePosX;
    }

    public final float component25() {
        return this.subtitlePosBottom;
    }

    public final boolean component26() {
        return this.textWatermarkEnabled;
    }

    public final String component27() {
        return this.textWatermarkText;
    }

    public final float component28() {
        return this.textWatermarkOpacity;
    }

    public final float component29() {
        return this.textWatermarkSpeed;
    }

    public final double component3() {
        return this.zoom;
    }

    public final float component30() {
        return this.textWatermarkSize;
    }

    public final float component31() {
        return this.textWatermarkRotation;
    }

    public final boolean component32() {
        return this.logoEnabled;
    }

    public final String component33() {
        return this.logoId;
    }

    public final float component34() {
        return this.logoSize;
    }

    public final float component35() {
        return this.logoPosX;
    }

    public final float component36() {
        return this.logoPosY;
    }

    public final float component37() {
        return this.logoOpacity;
    }

    public final float component38() {
        return this.logoRotation;
    }

    public final boolean component39() {
        return this.positionsLocked;
    }

    public final boolean component4() {
        return this.zoomSeparated;
    }

    public final boolean component40() {
        return this.overlaysLocked;
    }

    public final boolean component41() {
        return this.baseLocked;
    }

    public final double component5() {
        return this.originalZoom;
    }

    public final float component6() {
        return this.videoScale;
    }

    public final Float component7() {
        return this.videoPosX;
    }

    public final Float component8() {
        return this.videoPosY;
    }

    public final long component9() {
        return this.textWatermarkWalkSeed;
    }

    public final RenderSettings copy(String str, String str2, double d, boolean z, double d2, float f, Float f2, Float f3, long j, String str3, boolean z2, boolean z3, boolean z4, boolean z5, double d3, double d4, double d5, double d6, int i, String str4, float f4, int i2, boolean z6, float f5, float f6, boolean z7, String str5, float f7, float f8, float f9, float f10, boolean z8, String str6, float f11, float f12, float f13, float f14, float f15, boolean z9, boolean z10, boolean z11) {
        AbstractC0155Dy.u(str, "ratio");
        AbstractC0155Dy.u(str2, "frameFill");
        AbstractC0155Dy.u(str3, "mirrorMode");
        AbstractC0155Dy.u(str5, "textWatermarkText");
        return new RenderSettings(str, str2, d, z, d2, f, f2, f3, j, str3, z2, z3, z4, z5, d3, d4, d5, d6, i, str4, f4, i2, z6, f5, f6, z7, str5, f7, f8, f9, f10, z8, str6, f11, f12, f13, f14, f15, z9, z10, z11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RenderSettings)) {
            return false;
        }
        RenderSettings renderSettings = (RenderSettings) obj;
        return AbstractC0155Dy.n(this.ratio, renderSettings.ratio) && AbstractC0155Dy.n(this.frameFill, renderSettings.frameFill) && Double.compare(this.zoom, renderSettings.zoom) == 0 && this.zoomSeparated == renderSettings.zoomSeparated && Double.compare(this.originalZoom, renderSettings.originalZoom) == 0 && Float.compare(this.videoScale, renderSettings.videoScale) == 0 && AbstractC0155Dy.n(this.videoPosX, renderSettings.videoPosX) && AbstractC0155Dy.n(this.videoPosY, renderSettings.videoPosY) && this.textWatermarkWalkSeed == renderSettings.textWatermarkWalkSeed && AbstractC0155Dy.n(this.mirrorMode, renderSettings.mirrorMode) && this.subtitlesEnabled == renderSettings.subtitlesEnabled && this.subtitleShortChunks == renderSettings.subtitleShortChunks && this.autoSaveSrt == renderSettings.autoSaveSrt && this.blurEnabled == renderSettings.blurEnabled && Double.compare(this.blurX, renderSettings.blurX) == 0 && Double.compare(this.blurY, renderSettings.blurY) == 0 && Double.compare(this.blurW, renderSettings.blurW) == 0 && Double.compare(this.blurH, renderSettings.blurH) == 0 && this.blurStrength == renderSettings.blurStrength && AbstractC0155Dy.n(this.subtitleFontId, renderSettings.subtitleFontId) && Float.compare(this.subtitleFontScale, renderSettings.subtitleFontScale) == 0 && this.subtitleColorArgb == renderSettings.subtitleColorArgb && this.subtitleBackground == renderSettings.subtitleBackground && Float.compare(this.subtitlePosX, renderSettings.subtitlePosX) == 0 && Float.compare(this.subtitlePosBottom, renderSettings.subtitlePosBottom) == 0 && this.textWatermarkEnabled == renderSettings.textWatermarkEnabled && AbstractC0155Dy.n(this.textWatermarkText, renderSettings.textWatermarkText) && Float.compare(this.textWatermarkOpacity, renderSettings.textWatermarkOpacity) == 0 && Float.compare(this.textWatermarkSpeed, renderSettings.textWatermarkSpeed) == 0 && Float.compare(this.textWatermarkSize, renderSettings.textWatermarkSize) == 0 && Float.compare(this.textWatermarkRotation, renderSettings.textWatermarkRotation) == 0 && this.logoEnabled == renderSettings.logoEnabled && AbstractC0155Dy.n(this.logoId, renderSettings.logoId) && Float.compare(this.logoSize, renderSettings.logoSize) == 0 && Float.compare(this.logoPosX, renderSettings.logoPosX) == 0 && Float.compare(this.logoPosY, renderSettings.logoPosY) == 0 && Float.compare(this.logoOpacity, renderSettings.logoOpacity) == 0 && Float.compare(this.logoRotation, renderSettings.logoRotation) == 0 && this.positionsLocked == renderSettings.positionsLocked && this.overlaysLocked == renderSettings.overlaysLocked && this.baseLocked == renderSettings.baseLocked;
    }

    public final boolean getAutoSaveSrt() {
        return this.autoSaveSrt;
    }

    public final boolean getBaseLocked() {
        return this.baseLocked;
    }

    public final boolean getBlurEnabled() {
        return this.blurEnabled;
    }

    public final double getBlurH() {
        return this.blurH;
    }

    public final int getBlurStrength() {
        return this.blurStrength;
    }

    public final double getBlurW() {
        return this.blurW;
    }

    public final double getBlurX() {
        return this.blurX;
    }

    public final double getBlurY() {
        return this.blurY;
    }

    public final String getFrameFill() {
        return this.frameFill;
    }

    public final boolean getLogoEnabled() {
        return this.logoEnabled;
    }

    public final String getLogoId() {
        return this.logoId;
    }

    public final float getLogoOpacity() {
        return this.logoOpacity;
    }

    public final float getLogoPosX() {
        return this.logoPosX;
    }

    public final float getLogoPosY() {
        return this.logoPosY;
    }

    public final float getLogoRotation() {
        return this.logoRotation;
    }

    public final float getLogoSize() {
        return this.logoSize;
    }

    public final String getMirrorMode() {
        return this.mirrorMode;
    }

    public final double getOriginalZoom() {
        return this.originalZoom;
    }

    public final boolean getOverlaysLocked() {
        return this.overlaysLocked;
    }

    public final boolean getPositionsLocked() {
        return this.positionsLocked;
    }

    public final String getRatio() {
        return this.ratio;
    }

    public final boolean getSubtitleBackground() {
        return this.subtitleBackground;
    }

    public final int getSubtitleColorArgb() {
        return this.subtitleColorArgb;
    }

    public final String getSubtitleFontId() {
        return this.subtitleFontId;
    }

    public final float getSubtitleFontScale() {
        return this.subtitleFontScale;
    }

    public final float getSubtitlePosBottom() {
        return this.subtitlePosBottom;
    }

    public final float getSubtitlePosX() {
        return this.subtitlePosX;
    }

    public final boolean getSubtitleShortChunks() {
        return this.subtitleShortChunks;
    }

    public final boolean getSubtitlesEnabled() {
        return this.subtitlesEnabled;
    }

    public final boolean getTextWatermarkEnabled() {
        return this.textWatermarkEnabled;
    }

    public final float getTextWatermarkOpacity() {
        return this.textWatermarkOpacity;
    }

    public final float getTextWatermarkRotation() {
        return this.textWatermarkRotation;
    }

    public final float getTextWatermarkSize() {
        return this.textWatermarkSize;
    }

    public final float getTextWatermarkSpeed() {
        return this.textWatermarkSpeed;
    }

    public final String getTextWatermarkText() {
        return this.textWatermarkText;
    }

    public final long getTextWatermarkWalkSeed() {
        return this.textWatermarkWalkSeed;
    }

    public final Float getVideoPosX() {
        return this.videoPosX;
    }

    public final Float getVideoPosY() {
        return this.videoPosY;
    }

    public final float getVideoScale() {
        return this.videoScale;
    }

    public final double getZoom() {
        return this.zoom;
    }

    public final boolean getZoomSeparated() {
        return this.zoomSeparated;
    }

    public int hashCode() {
        int iA = AbstractC0329Kq.a(this.videoScale, AbstractC2146s70.c(AbstractC2146s70.e(AbstractC2146s70.c(AbstractC2146s70.d(this.ratio.hashCode() * 31, 31, this.frameFill), 31, this.zoom), 31, this.zoomSeparated), 31, this.originalZoom), 31);
        Float f = this.videoPosX;
        int iHashCode = (iA + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.videoPosY;
        int iB = AbstractC0329Kq.b(this.blurStrength, AbstractC2146s70.c(AbstractC2146s70.c(AbstractC2146s70.c(AbstractC2146s70.c(AbstractC2146s70.e(AbstractC2146s70.e(AbstractC2146s70.e(AbstractC2146s70.e(AbstractC2146s70.d(LM.b((iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31, 31, this.textWatermarkWalkSeed), 31, this.mirrorMode), 31, this.subtitlesEnabled), 31, this.subtitleShortChunks), 31, this.autoSaveSrt), 31, this.blurEnabled), 31, this.blurX), 31, this.blurY), 31, this.blurW), 31, this.blurH), 31);
        String str = this.subtitleFontId;
        int iE = AbstractC2146s70.e(AbstractC0329Kq.a(this.textWatermarkRotation, AbstractC0329Kq.a(this.textWatermarkSize, AbstractC0329Kq.a(this.textWatermarkSpeed, AbstractC0329Kq.a(this.textWatermarkOpacity, AbstractC2146s70.d(AbstractC2146s70.e(AbstractC0329Kq.a(this.subtitlePosBottom, AbstractC0329Kq.a(this.subtitlePosX, AbstractC2146s70.e(AbstractC0329Kq.b(this.subtitleColorArgb, AbstractC0329Kq.a(this.subtitleFontScale, (iB + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31, this.subtitleBackground), 31), 31), 31, this.textWatermarkEnabled), 31, this.textWatermarkText), 31), 31), 31), 31), 31, this.logoEnabled);
        String str2 = this.logoId;
        return Boolean.hashCode(this.baseLocked) + AbstractC2146s70.e(AbstractC2146s70.e(AbstractC0329Kq.a(this.logoRotation, AbstractC0329Kq.a(this.logoOpacity, AbstractC0329Kq.a(this.logoPosY, AbstractC0329Kq.a(this.logoPosX, AbstractC0329Kq.a(this.logoSize, (iE + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31, this.positionsLocked), 31, this.overlaysLocked);
    }

    public final RenderSettings normalized() {
        TO to;
        float f = (Float.isNaN(this.videoScale) || Float.isInfinite(this.videoScale)) ? 1.0f : this.videoScale;
        double d = (Double.isNaN(this.zoom) || Double.isInfinite(this.zoom)) ? 1.0d : this.zoom;
        if (this.zoomSeparated) {
            to = new TO(Float.valueOf(f), Double.valueOf(d));
        } else {
            float fY = AbstractC2205sx.y(f * ((float) d), CrownDrawing.CENTER_Y_DP, 2.5f);
            float fMin = Math.min(fY, 1.6f);
            to = new TO(Float.valueOf(fMin), Double.valueOf(fMin > CrownDrawing.CENTER_Y_DP ? AbstractC2205sx.y(fY / fMin, 1.0f, 1.3f) : 1.0f));
        }
        float fFloatValue = ((Number) to.f1166a).floatValue();
        double dDoubleValue = ((Number) to.b).doubleValue();
        List list = Z20.f1473a;
        String str = Z20.f1473a.contains(this.ratio) ? this.ratio : "16:9";
        String str2 = Z20.b.contains(this.frameFill) ? this.frameFill : "blur";
        double dX = AbstractC2205sx.x(dDoubleValue, 1.0d, 1.3d);
        float fY2 = fFloatValue == CrownDrawing.CENTER_Y_DP ? 1.0f : AbstractC2205sx.y(fFloatValue, 1.0f, 1.6f);
        Float fValueOf = Float.valueOf(posX());
        Float fValueOf2 = Float.valueOf(posY());
        String str3 = Z20.c.contains(this.mirrorMode) ? this.mirrorMode : "off";
        double dX2 = AbstractC2205sx.x(this.blurX, 0.0d, 1.0d);
        double dX3 = AbstractC2205sx.x(this.blurY, 0.0d, 1.0d);
        double dX4 = AbstractC2205sx.x(this.blurW, 0.02d, 1.0d);
        double dX5 = AbstractC2205sx.x(this.blurH, 0.02d, 1.0d);
        int iZ = AbstractC2205sx.z(this.blurStrength, 4, 40);
        float f2 = this.subtitleFontScale;
        float fY3 = f2 == CrownDrawing.CENTER_Y_DP ? 1.0f : AbstractC2205sx.y(f2, 0.2f, 2.0f);
        float f3 = this.subtitlePosX;
        float fY4 = f3 == CrownDrawing.CENTER_Y_DP ? 0.5f : AbstractC2205sx.y(f3, CrownDrawing.CENTER_Y_DP, 1.0f);
        float f4 = this.subtitlePosBottom;
        float fY5 = f4 == CrownDrawing.CENTER_Y_DP ? 0.045f : AbstractC2205sx.y(f4, CrownDrawing.CENTER_Y_DP, 0.95f);
        float fY6 = AbstractC2205sx.y(this.textWatermarkOpacity, CrownDrawing.CENTER_Y_DP, 1.0f);
        float f5 = this.textWatermarkSpeed;
        float fY7 = f5 == CrownDrawing.CENTER_Y_DP ? 1.0f : AbstractC2205sx.y(f5, 0.05f, 2.0f);
        float f6 = this.textWatermarkSize;
        float fY8 = f6 == CrownDrawing.CENTER_Y_DP ? 1.0f : AbstractC2205sx.y(f6, 0.2f, 2.0f);
        Companion companion = Companion;
        float fWrapDegrees = companion.wrapDegrees(this.textWatermarkRotation);
        float f7 = this.logoSize;
        return copy$default(this, str, str2, dX, true, 1.0d, fY2, fValueOf, fValueOf2, 0L, str3, false, false, false, false, dX2, dX3, dX4, dX5, iZ, null, fY3, 0, false, fY4, fY5, false, null, fY6, fY7, fY8, fWrapDegrees, false, null, f7 == CrownDrawing.CENTER_Y_DP ? 0.18f : AbstractC2205sx.y(f7, 0.05f, 0.6f), AbstractC2205sx.y(this.logoPosX, CrownDrawing.CENTER_Y_DP, 1.0f), AbstractC2205sx.y(this.logoPosY, CrownDrawing.CENTER_Y_DP, 1.0f), AbstractC2205sx.y(this.logoOpacity, CrownDrawing.CENTER_Y_DP, 1.0f), companion.wrapDegrees(this.logoRotation), false, false, false, -2039988992, 449, null);
    }

    public final float posX() {
        Float f = this.videoPosX;
        return sanitizePos(f != null ? f.floatValue() : 0.5f);
    }

    public final float posY() {
        Float f = this.videoPosY;
        return sanitizePos(f != null ? f.floatValue() : 0.5f);
    }

    public final String toJson() {
        String json = new Gson().toJson(normalized());
        AbstractC0155Dy.t(json, "toJson(...)");
        return json;
    }

    public String toString() {
        String str = this.ratio;
        String str2 = this.frameFill;
        double d = this.zoom;
        boolean z = this.zoomSeparated;
        double d2 = this.originalZoom;
        float f = this.videoScale;
        Float f2 = this.videoPosX;
        Float f3 = this.videoPosY;
        long j = this.textWatermarkWalkSeed;
        String str3 = this.mirrorMode;
        boolean z2 = this.subtitlesEnabled;
        boolean z3 = this.subtitleShortChunks;
        boolean z4 = this.autoSaveSrt;
        boolean z5 = this.blurEnabled;
        double d3 = this.blurX;
        double d4 = this.blurY;
        double d5 = this.blurW;
        double d6 = this.blurH;
        int i = this.blurStrength;
        String str4 = this.subtitleFontId;
        float f4 = this.subtitleFontScale;
        int i2 = this.subtitleColorArgb;
        boolean z6 = this.subtitleBackground;
        float f5 = this.subtitlePosX;
        float f6 = this.subtitlePosBottom;
        boolean z7 = this.textWatermarkEnabled;
        String str5 = this.textWatermarkText;
        float f7 = this.textWatermarkOpacity;
        float f8 = this.textWatermarkSpeed;
        float f9 = this.textWatermarkSize;
        float f10 = this.textWatermarkRotation;
        boolean z8 = this.logoEnabled;
        String str6 = this.logoId;
        float f11 = this.logoSize;
        float f12 = this.logoPosX;
        float f13 = this.logoPosY;
        float f14 = this.logoOpacity;
        float f15 = this.logoRotation;
        boolean z9 = this.positionsLocked;
        boolean z10 = this.overlaysLocked;
        boolean z11 = this.baseLocked;
        StringBuilder sbN = AbstractC2146s70.n("RenderSettings(ratio=", str, ", frameFill=", str2, ", zoom=");
        sbN.append(d);
        sbN.append(", zoomSeparated=");
        sbN.append(z);
        sbN.append(", originalZoom=");
        sbN.append(d2);
        sbN.append(", videoScale=");
        sbN.append(f);
        sbN.append(", videoPosX=");
        sbN.append(f2);
        sbN.append(", videoPosY=");
        sbN.append(f3);
        sbN.append(", textWatermarkWalkSeed=");
        sbN.append(j);
        sbN.append(", mirrorMode=");
        sbN.append(str3);
        sbN.append(", subtitlesEnabled=");
        sbN.append(z2);
        sbN.append(", subtitleShortChunks=");
        sbN.append(z3);
        sbN.append(", autoSaveSrt=");
        sbN.append(z4);
        sbN.append(", blurEnabled=");
        sbN.append(z5);
        sbN.append(", blurX=");
        sbN.append(d3);
        sbN.append(", blurY=");
        sbN.append(d4);
        sbN.append(", blurW=");
        sbN.append(d5);
        sbN.append(", blurH=");
        sbN.append(d6);
        sbN.append(", blurStrength=");
        AbstractC1324hb.x(sbN, i, ", subtitleFontId=", str4, ", subtitleFontScale=");
        sbN.append(f4);
        sbN.append(", subtitleColorArgb=");
        sbN.append(i2);
        sbN.append(", subtitleBackground=");
        sbN.append(z6);
        sbN.append(", subtitlePosX=");
        sbN.append(f5);
        sbN.append(", subtitlePosBottom=");
        sbN.append(f6);
        sbN.append(", textWatermarkEnabled=");
        sbN.append(z7);
        sbN.append(", textWatermarkText=");
        sbN.append(str5);
        sbN.append(", textWatermarkOpacity=");
        sbN.append(f7);
        sbN.append(", textWatermarkSpeed=");
        AbstractC1324hb.w(sbN, f8, ", textWatermarkSize=", f9, ", textWatermarkRotation=");
        sbN.append(f10);
        sbN.append(", logoEnabled=");
        sbN.append(z8);
        sbN.append(", logoId=");
        sbN.append(str6);
        sbN.append(", logoSize=");
        sbN.append(f11);
        sbN.append(", logoPosX=");
        AbstractC1324hb.w(sbN, f12, ", logoPosY=", f13, ", logoOpacity=");
        AbstractC1324hb.w(sbN, f14, ", logoRotation=", f15, ", positionsLocked=");
        sbN.append(z9);
        sbN.append(", overlaysLocked=");
        sbN.append(z10);
        sbN.append(", baseLocked=");
        return LM.r(sbN, z11, ")");
    }

    public RenderSettings(String str, String str2, double d, boolean z, double d2, float f, Float f2, Float f3, long j, String str3, boolean z2, boolean z3, boolean z4, boolean z5, double d3, double d4, double d5, double d6, int i, String str4, float f4, int i2, boolean z6, float f5, float f6, boolean z7, String str5, float f7, float f8, float f9, float f10, boolean z8, String str6, float f11, float f12, float f13, float f14, float f15, boolean z9, boolean z10, boolean z11) {
        AbstractC0155Dy.u(str, "ratio");
        AbstractC0155Dy.u(str2, "frameFill");
        AbstractC0155Dy.u(str3, "mirrorMode");
        AbstractC0155Dy.u(str5, "textWatermarkText");
        this.ratio = str;
        this.frameFill = str2;
        this.zoom = d;
        this.zoomSeparated = z;
        this.originalZoom = d2;
        this.videoScale = f;
        this.videoPosX = f2;
        this.videoPosY = f3;
        this.textWatermarkWalkSeed = j;
        this.mirrorMode = str3;
        this.subtitlesEnabled = z2;
        this.subtitleShortChunks = z3;
        this.autoSaveSrt = z4;
        this.blurEnabled = z5;
        this.blurX = d3;
        this.blurY = d4;
        this.blurW = d5;
        this.blurH = d6;
        this.blurStrength = i;
        this.subtitleFontId = str4;
        this.subtitleFontScale = f4;
        this.subtitleColorArgb = i2;
        this.subtitleBackground = z6;
        this.subtitlePosX = f5;
        this.subtitlePosBottom = f6;
        this.textWatermarkEnabled = z7;
        this.textWatermarkText = str5;
        this.textWatermarkOpacity = f7;
        this.textWatermarkSpeed = f8;
        this.textWatermarkSize = f9;
        this.textWatermarkRotation = f10;
        this.logoEnabled = z8;
        this.logoId = str6;
        this.logoSize = f11;
        this.logoPosX = f12;
        this.logoPosY = f13;
        this.logoOpacity = f14;
        this.logoRotation = f15;
        this.positionsLocked = z9;
        this.overlaysLocked = z10;
        this.baseLocked = z11;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RenderSettings(String str, String str2, double d, boolean z, double d2, float f, Float f2, Float f3, long j, String str3, boolean z2, boolean z3, boolean z4, boolean z5, double d3, double d4, double d5, double d6, int i, String str4, float f4, int i2, boolean z6, float f5, float f6, boolean z7, String str5, float f7, float f8, float f9, float f10, boolean z8, String str6, float f11, float f12, float f13, float f14, float f15, boolean z9, boolean z10, boolean z11, int i3, int i4, AbstractC0949cl abstractC0949cl) {
        String str7 = (i3 & 1) != 0 ? "16:9" : str;
        String str8 = (i3 & 2) != 0 ? "blur" : str2;
        double d7 = (i3 & 4) != 0 ? 1.0d : d;
        boolean z12 = (i3 & 8) != 0 ? false : z;
        double d8 = (i3 & 16) == 0 ? d2 : 1.0d;
        float f16 = (i3 & 32) != 0 ? 1.0f : f;
        Float f17 = (i3 & 64) != 0 ? null : f2;
        Float f18 = (i3 & 128) != 0 ? null : f3;
        long j2 = (i3 & 256) != 0 ? 0L : j;
        String str9 = (i3 & 512) != 0 ? "full" : str3;
        boolean z13 = (i3 & 1024) != 0 ? true : z2;
        boolean z14 = (i3 & 2048) != 0 ? true : z3;
        boolean z15 = (i3 & 4096) != 0 ? true : z4;
        boolean z16 = (i3 & 8192) != 0 ? false : z5;
        double d9 = (i3 & 16384) != 0 ? 0.3d : d3;
        double d10 = (32768 & i3) != 0 ? 0.35d : d4;
        double d11 = (65536 & i3) != 0 ? 0.4d : d5;
        double d12 = (131072 & i3) != 0 ? 0.25d : d6;
        int i5 = (262144 & i3) != 0 ? 18 : i;
        String str10 = (i3 & 524288) != 0 ? null : str4;
        float f19 = (i3 & 1048576) != 0 ? 1.0f : f4;
        int i6 = (i3 & 2097152) != 0 ? -1 : i2;
        boolean z17 = (i3 & 4194304) != 0 ? false : z6;
        float f20 = (i3 & AudioExtractorKt.COPY_BUFFER_MAX_BYTES) != 0 ? 0.5f : f5;
        float f21 = (i3 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? 0.045f : f6;
        boolean z18 = (i3 & 33554432) != 0 ? false : z7;
        String str11 = (i3 & 67108864) != 0 ? "" : str5;
        float f22 = (i3 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? 0.55f : f7;
        float f23 = (i3 & 268435456) != 0 ? 1.0f : f8;
        float f24 = (i3 & C.BUFFER_FLAG_LAST_SAMPLE) != 0 ? 1.0f : f9;
        int i7 = i3 & 1073741824;
        float f25 = CrownDrawing.CENTER_Y_DP;
        this(str7, str8, d7, z12, d8, f16, f17, f18, j2, str9, z13, z14, z15, z16, d9, d10, d11, d12, i5, str10, f19, i6, z17, f20, f21, z18, str11, f22, f23, f24, i7 != 0 ? 0.0f : f10, (i3 & Integer.MIN_VALUE) != 0 ? false : z8, (i4 & 1) != 0 ? null : str6, (i4 & 2) != 0 ? 0.18f : f11, (i4 & 4) != 0 ? 0.85f : f12, (i4 & 8) != 0 ? 0.12f : f13, (i4 & 16) == 0 ? f14 : 0.85f, (i4 & 32) == 0 ? f15 : f25, (i4 & 64) != 0 ? false : z9, (i4 & 128) != 0 ? false : z10, (i4 & 256) == 0 ? z11 : true);
    }
}
