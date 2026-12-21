package com.recapai.app.domain.render;

import a.AbstractC0155Dy;
import a.AbstractC0329Kq;
import a.AbstractC0949cl;
import a.AbstractC1324hb;
import a.AbstractC1768nG;
import a.AbstractC2146s70;
import a.AbstractC2205sx;
import a.J7;
import com.recapai.app.data.render.GlPartRenderer;
import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: loaded from: classes.dex */
public final class PreviewBlurGeometry {
    public static final int $stable = 0;
    public static final int BLUR_DOWNSCALE = 4;
    public static final int COVER_BLUR_RADIUS = 14;
    public static final float COVER_DARKEN = -0.06f;
    public static final float COVER_SATURATION = 0.85f;
    public static final int FILL_BLACK = 1;
    public static final int FILL_BLUR = 0;
    public static final int FILL_CROP = 2;
    public static final PreviewBlurGeometry INSTANCE = new PreviewBlurGeometry();

    public static final class FrameToOutputMap {
        public static final int $stable = 0;
        private final float scaleX;
        private final float scaleY;
        private final float translateX;
        private final float translateY;

        public FrameToOutputMap(float f, float f2, float f3, float f4) {
            this.scaleX = f;
            this.scaleY = f2;
            this.translateX = f3;
            this.translateY = f4;
        }

        public static /* synthetic */ FrameToOutputMap copy$default(FrameToOutputMap frameToOutputMap, float f, float f2, float f3, float f4, int i, Object obj) {
            if ((i & 1) != 0) {
                f = frameToOutputMap.scaleX;
            }
            if ((i & 2) != 0) {
                f2 = frameToOutputMap.scaleY;
            }
            if ((i & 4) != 0) {
                f3 = frameToOutputMap.translateX;
            }
            if ((i & 8) != 0) {
                f4 = frameToOutputMap.translateY;
            }
            return frameToOutputMap.copy(f, f2, f3, f4);
        }

        public final float component1() {
            return this.scaleX;
        }

        public final float component2() {
            return this.scaleY;
        }

        public final float component3() {
            return this.translateX;
        }

        public final float component4() {
            return this.translateY;
        }

        public final FrameToOutputMap copy(float f, float f2, float f3, float f4) {
            return new FrameToOutputMap(f, f2, f3, f4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FrameToOutputMap)) {
                return false;
            }
            FrameToOutputMap frameToOutputMap = (FrameToOutputMap) obj;
            return Float.compare(this.scaleX, frameToOutputMap.scaleX) == 0 && Float.compare(this.scaleY, frameToOutputMap.scaleY) == 0 && Float.compare(this.translateX, frameToOutputMap.translateX) == 0 && Float.compare(this.translateY, frameToOutputMap.translateY) == 0;
        }

        public final float getScaleX() {
            return this.scaleX;
        }

        public final float getScaleY() {
            return this.scaleY;
        }

        public final float getTranslateX() {
            return this.translateX;
        }

        public final float getTranslateY() {
            return this.translateY;
        }

        public int hashCode() {
            return Float.hashCode(this.translateY) + AbstractC0329Kq.a(this.translateX, AbstractC0329Kq.a(this.scaleY, Float.hashCode(this.scaleX) * 31, 31), 31);
        }

        public String toString() {
            return "FrameToOutputMap(scaleX=" + this.scaleX + ", scaleY=" + this.scaleY + ", translateX=" + this.translateX + ", translateY=" + this.translateY + ")";
        }
    }

    public static final class PxRect {
        public static final int $stable = 0;
        private final float bottom;
        private final float left;
        private final float right;
        private final float top;

        public PxRect(float f, float f2, float f3, float f4) {
            this.left = f;
            this.top = f2;
            this.right = f3;
            this.bottom = f4;
        }

        public static /* synthetic */ PxRect copy$default(PxRect pxRect, float f, float f2, float f3, float f4, int i, Object obj) {
            if ((i & 1) != 0) {
                f = pxRect.left;
            }
            if ((i & 2) != 0) {
                f2 = pxRect.top;
            }
            if ((i & 4) != 0) {
                f3 = pxRect.right;
            }
            if ((i & 8) != 0) {
                f4 = pxRect.bottom;
            }
            return pxRect.copy(f, f2, f3, f4);
        }

        public final float component1() {
            return this.left;
        }

        public final float component2() {
            return this.top;
        }

        public final float component3() {
            return this.right;
        }

        public final float component4() {
            return this.bottom;
        }

        public final PxRect copy(float f, float f2, float f3, float f4) {
            return new PxRect(f, f2, f3, f4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PxRect)) {
                return false;
            }
            PxRect pxRect = (PxRect) obj;
            return Float.compare(this.left, pxRect.left) == 0 && Float.compare(this.top, pxRect.top) == 0 && Float.compare(this.right, pxRect.right) == 0 && Float.compare(this.bottom, pxRect.bottom) == 0;
        }

        public final float getBottom() {
            return this.bottom;
        }

        public final float getHeight() {
            return this.bottom - this.top;
        }

        public final float getLeft() {
            return this.left;
        }

        public final float getRight() {
            return this.right;
        }

        public final float getTop() {
            return this.top;
        }

        public final float getWidth() {
            return this.right - this.left;
        }

        public int hashCode() {
            return Float.hashCode(this.bottom) + AbstractC0329Kq.a(this.right, AbstractC0329Kq.a(this.top, Float.hashCode(this.left) * 31, 31), 31);
        }

        public final boolean isEmpty() {
            return getWidth() <= CrownDrawing.CENTER_Y_DP || getHeight() <= CrownDrawing.CENTER_Y_DP;
        }

        public String toString() {
            return "PxRect(left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + ")";
        }
    }

    private PreviewBlurGeometry() {
    }

    public final EffectGeometry compute(int i, int i2, float f, float f2, float f3, float f4, int i3, int i4, boolean z, float f5, float f6, float f7, float f8, int i5, boolean z2, float f9, PxRect pxRect, float f10, String str) {
        float f11;
        float fY;
        AbstractC0155Dy.u(str, "frameFill");
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("card size must be positive".toString());
        }
        if (i3 <= 0 || i4 <= 0) {
            throw new IllegalArgumentException("video size must be positive".toString());
        }
        if (f3 <= f || f4 <= f2) {
            throw new IllegalArgumentException("video rect must be non-empty".toString());
        }
        float f12 = f3 - f;
        float f13 = f4 - f2;
        float left = pxRect != null ? pxRect.getLeft() : CrownDrawing.CENTER_Y_DP;
        float top = pxRect != null ? pxRect.getTop() : CrownDrawing.CENTER_Y_DP;
        float width = pxRect != null ? pxRect.getWidth() : i;
        float height = pxRect != null ? pxRect.getHeight() : i2;
        float f14 = i;
        float f15 = f / f14;
        float f16 = f3 / f14;
        float f17 = i2;
        float f18 = 1.0f - (f2 / f17);
        float f19 = 1.0f - (f4 / f17);
        float f20 = 1.0f / (f16 - f15);
        float f21 = 1.0f / (f18 - f19);
        float f22 = (-f15) * f20;
        float f23 = (-f19) * f21;
        float f24 = i3;
        float f25 = i4;
        float fMax = Math.max(width / f24, height / f25);
        float f26 = f24 * fMax;
        float f27 = f25 * fMax;
        float f28 = ((width - f26) / 2.0f) + left;
        float f29 = ((height - f27) / 2.0f) + top;
        float f30 = f28 / f14;
        float f31 = 1.0f - ((f29 + f27) / f17);
        float f32 = 1.0f / (((f28 + f26) / f14) - f30);
        float f33 = 1.0f / ((1.0f - (f29 / f17)) - f31);
        float f34 = (-f30) * f32;
        float f35 = (-f31) * f33;
        if (Float.isNaN(f9) || Float.isInfinite(f9)) {
            f11 = 1.0f;
            fY = 1.0f;
        } else {
            f11 = 1.0f;
            fY = AbstractC2205sx.y(f9, 1.0f, 1.3f);
        }
        float f36 = 0.5f - (0.5f / fY);
        float f37 = f11 / fY;
        float[] fArr = {f36, f36, f37, f37};
        float f38 = z2 ? fArr[0] + fArr[2] : fArr[0];
        float f39 = fArr[1];
        float f40 = z2 ? -fArr[2] : fArr[2];
        float f41 = fArr[3];
        float f42 = 4;
        int iMax = Math.max(1, AbstractC1768nG.S(f12 / f42));
        int iMax2 = Math.max(1, AbstractC1768nG.S(f13 / f42));
        int iMax3 = Math.max(1, (Math.min(iMax, iMax2) / 2) - 1);
        int iMax4 = Math.max(1, Math.min(AbstractC1768nG.S(14 * f10), iMax3));
        int iMax5 = z ? Math.max(1, Math.min(AbstractC1768nG.S(GlPartRenderer.Companion.blurBoxBlurRadius(i5) * f10), iMax3)) : 0;
        if (!z) {
            return new EffectGeometry(f15, f19, f16, f18, f20, f21, f22, f23, f32, f33, f34, f35, f38, f39, f40, f41, iMax, iMax2, iMax4, iMax5, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, CrownDrawing.CENTER_Y_DP, false, fillModeFor(str));
        }
        float f43 = left + width;
        float fY2 = AbstractC2205sx.y((f5 * width) + left, left, f43);
        float f44 = top + height;
        float fY3 = AbstractC2205sx.y((f6 * height) + top, top, f44);
        float fY4 = AbstractC2205sx.y(f7 * width, CrownDrawing.CENTER_Y_DP, f43 - fY2);
        float fY5 = AbstractC2205sx.y(height * f8, CrownDrawing.CENTER_Y_DP, f44 - fY3);
        GlPartRenderer.Companion.BlurBoxGeometry blurBoxGeometry = GlPartRenderer.Companion.blurBoxGeometry(fY2, (f17 - fY3) - fY5, fY4, fY5, i, i2, (64 & 64) != 0 ? 0.0f : CrownDrawing.CENTER_Y_DP);
        return new EffectGeometry(f15, f19, f16, f18, f20, f21, f22, f23, f32, f33, f34, f35, f38, f39, f40, f41, iMax, iMax2, iMax4, iMax5, blurBoxGeometry.getMaskX0(), blurBoxGeometry.getMaskY0(), blurBoxGeometry.getMaskX1(), blurBoxGeometry.getMaskY1(), blurBoxGeometry.getCornerBL(), blurBoxGeometry.getCornerBR(), blurBoxGeometry.getCornerTL(), blurBoxGeometry.getCornerTR(), blurBoxGeometry.getFeatherPx(), true, fillModeFor(str));
    }

    public final FrameToOutputMap coverMap(EffectGeometry effectGeometry, int i, int i2, int i3, int i4) {
        AbstractC0155Dy.u(effectGeometry, "<this>");
        return frameToOutputMap(effectGeometry.getCropScaleU(), effectGeometry.getCropScaleV(), effectGeometry.getCropOffsetU(), effectGeometry.getCropOffsetV(), effectGeometry.getContentU0(), effectGeometry.getContentV0(), effectGeometry.getContentUW(), effectGeometry.getContentVH(), i, i2, i3, i4);
    }

    public final int fillModeFor(String str) {
        AbstractC0155Dy.u(str, "frameFill");
        if (str.equals("black")) {
            return 1;
        }
        return str.equals("crop") ? 2 : 0;
    }

    public final FrameToOutputMap frameToOutputMap(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, int i, int i2, int i3, int i4) {
        if (i > 0 && i2 > 0 && i3 > 0 && i4 > 0) {
            float f9 = i;
            float f10 = ((f * f7) * f9) / i3;
            float f11 = ((f3 * f7) + f5) * f9;
            float f12 = f2 * f8;
            float f13 = i2;
            float f14 = (f12 * f13) / i4;
            float f15 = (((1.0f - f6) - (f4 * f8)) - f12) * f13;
            if (Math.abs(f10) >= 1.0E-6f && Math.abs(f14) >= 1.0E-6f) {
                return new FrameToOutputMap(1.0f / f10, 1.0f / f14, (-f11) / f10, (-f15) / f14);
            }
        }
        return null;
    }

    public final PxRect maskRectPx(EffectGeometry effectGeometry, int i) {
        AbstractC0155Dy.u(effectGeometry, "<this>");
        float f = i;
        return new PxRect(effectGeometry.getMaskX0(), f - effectGeometry.getMaskY1(), effectGeometry.getMaskX1(), f - effectGeometry.getMaskY0());
    }

    public final FrameToOutputMap sharpMap(EffectGeometry effectGeometry, int i, int i2, int i3, int i4) {
        AbstractC0155Dy.u(effectGeometry, "<this>");
        return frameToOutputMap(effectGeometry.getFitScaleU(), effectGeometry.getFitScaleV(), effectGeometry.getFitOffsetU(), effectGeometry.getFitOffsetV(), effectGeometry.getContentU0(), effectGeometry.getContentV0(), effectGeometry.getContentUW(), effectGeometry.getContentVH(), i, i2, i3, i4);
    }

    public final PxRect videoRectPx(EffectGeometry effectGeometry, int i, int i2) {
        AbstractC0155Dy.u(effectGeometry, "<this>");
        float f = i;
        float f2 = i2;
        return new PxRect(effectGeometry.getVideoU0() * f, (1.0f - effectGeometry.getVideoV1()) * f2, effectGeometry.getVideoU1() * f, (1.0f - effectGeometry.getVideoV0()) * f2);
    }

    public static final class EffectGeometry {
        public static final int $stable = 0;
        private final boolean blurEnabled;
        private final int boxRadius;
        private final float contentU0;
        private final float contentUW;
        private final float contentV0;
        private final float contentVH;
        private final float cornerBL;
        private final float cornerBR;
        private final float cornerTL;
        private final float cornerTR;
        private final int coverRadius;
        private final float cropOffsetU;
        private final float cropOffsetV;
        private final float cropScaleU;
        private final float cropScaleV;
        private final int downH;
        private final int downW;
        private final float featherPx;
        private final int fillMode;
        private final float fitOffsetU;
        private final float fitOffsetV;
        private final float fitScaleU;
        private final float fitScaleV;
        private final float maskX0;
        private final float maskX1;
        private final float maskY0;
        private final float maskY1;
        private final float videoU0;
        private final float videoU1;
        private final float videoV0;
        private final float videoV1;

        public EffectGeometry(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, int i, int i2, int i3, int i4, float f17, float f18, float f19, float f20, float f21, float f22, float f23, float f24, float f25, boolean z, int i5) {
            this.videoU0 = f;
            this.videoV0 = f2;
            this.videoU1 = f3;
            this.videoV1 = f4;
            this.fitScaleU = f5;
            this.fitScaleV = f6;
            this.fitOffsetU = f7;
            this.fitOffsetV = f8;
            this.cropScaleU = f9;
            this.cropScaleV = f10;
            this.cropOffsetU = f11;
            this.cropOffsetV = f12;
            this.contentU0 = f13;
            this.contentV0 = f14;
            this.contentUW = f15;
            this.contentVH = f16;
            this.downW = i;
            this.downH = i2;
            this.coverRadius = i3;
            this.boxRadius = i4;
            this.maskX0 = f17;
            this.maskY0 = f18;
            this.maskX1 = f19;
            this.maskY1 = f20;
            this.cornerBL = f21;
            this.cornerBR = f22;
            this.cornerTL = f23;
            this.cornerTR = f24;
            this.featherPx = f25;
            this.blurEnabled = z;
            this.fillMode = i5;
        }

        public final float component1() {
            return this.videoU0;
        }

        public final float component10() {
            return this.cropScaleV;
        }

        public final float component11() {
            return this.cropOffsetU;
        }

        public final float component12() {
            return this.cropOffsetV;
        }

        public final float component13() {
            return this.contentU0;
        }

        public final float component14() {
            return this.contentV0;
        }

        public final float component15() {
            return this.contentUW;
        }

        public final float component16() {
            return this.contentVH;
        }

        public final int component17() {
            return this.downW;
        }

        public final int component18() {
            return this.downH;
        }

        public final int component19() {
            return this.coverRadius;
        }

        public final float component2() {
            return this.videoV0;
        }

        public final int component20() {
            return this.boxRadius;
        }

        public final float component21() {
            return this.maskX0;
        }

        public final float component22() {
            return this.maskY0;
        }

        public final float component23() {
            return this.maskX1;
        }

        public final float component24() {
            return this.maskY1;
        }

        public final float component25() {
            return this.cornerBL;
        }

        public final float component26() {
            return this.cornerBR;
        }

        public final float component27() {
            return this.cornerTL;
        }

        public final float component28() {
            return this.cornerTR;
        }

        public final float component29() {
            return this.featherPx;
        }

        public final float component3() {
            return this.videoU1;
        }

        public final boolean component30() {
            return this.blurEnabled;
        }

        public final int component31() {
            return this.fillMode;
        }

        public final float component4() {
            return this.videoV1;
        }

        public final float component5() {
            return this.fitScaleU;
        }

        public final float component6() {
            return this.fitScaleV;
        }

        public final float component7() {
            return this.fitOffsetU;
        }

        public final float component8() {
            return this.fitOffsetV;
        }

        public final float component9() {
            return this.cropScaleU;
        }

        public final EffectGeometry copy(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, int i, int i2, int i3, int i4, float f17, float f18, float f19, float f20, float f21, float f22, float f23, float f24, float f25, boolean z, int i5) {
            return new EffectGeometry(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, i, i2, i3, i4, f17, f18, f19, f20, f21, f22, f23, f24, f25, z, i5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EffectGeometry)) {
                return false;
            }
            EffectGeometry effectGeometry = (EffectGeometry) obj;
            return Float.compare(this.videoU0, effectGeometry.videoU0) == 0 && Float.compare(this.videoV0, effectGeometry.videoV0) == 0 && Float.compare(this.videoU1, effectGeometry.videoU1) == 0 && Float.compare(this.videoV1, effectGeometry.videoV1) == 0 && Float.compare(this.fitScaleU, effectGeometry.fitScaleU) == 0 && Float.compare(this.fitScaleV, effectGeometry.fitScaleV) == 0 && Float.compare(this.fitOffsetU, effectGeometry.fitOffsetU) == 0 && Float.compare(this.fitOffsetV, effectGeometry.fitOffsetV) == 0 && Float.compare(this.cropScaleU, effectGeometry.cropScaleU) == 0 && Float.compare(this.cropScaleV, effectGeometry.cropScaleV) == 0 && Float.compare(this.cropOffsetU, effectGeometry.cropOffsetU) == 0 && Float.compare(this.cropOffsetV, effectGeometry.cropOffsetV) == 0 && Float.compare(this.contentU0, effectGeometry.contentU0) == 0 && Float.compare(this.contentV0, effectGeometry.contentV0) == 0 && Float.compare(this.contentUW, effectGeometry.contentUW) == 0 && Float.compare(this.contentVH, effectGeometry.contentVH) == 0 && this.downW == effectGeometry.downW && this.downH == effectGeometry.downH && this.coverRadius == effectGeometry.coverRadius && this.boxRadius == effectGeometry.boxRadius && Float.compare(this.maskX0, effectGeometry.maskX0) == 0 && Float.compare(this.maskY0, effectGeometry.maskY0) == 0 && Float.compare(this.maskX1, effectGeometry.maskX1) == 0 && Float.compare(this.maskY1, effectGeometry.maskY1) == 0 && Float.compare(this.cornerBL, effectGeometry.cornerBL) == 0 && Float.compare(this.cornerBR, effectGeometry.cornerBR) == 0 && Float.compare(this.cornerTL, effectGeometry.cornerTL) == 0 && Float.compare(this.cornerTR, effectGeometry.cornerTR) == 0 && Float.compare(this.featherPx, effectGeometry.featherPx) == 0 && this.blurEnabled == effectGeometry.blurEnabled && this.fillMode == effectGeometry.fillMode;
        }

        public final boolean getBlurEnabled() {
            return this.blurEnabled;
        }

        public final int getBoxRadius() {
            return this.boxRadius;
        }

        public final float getContentU0() {
            return this.contentU0;
        }

        public final float getContentUW() {
            return this.contentUW;
        }

        public final float getContentV0() {
            return this.contentV0;
        }

        public final float getContentVH() {
            return this.contentVH;
        }

        public final float getCornerBL() {
            return this.cornerBL;
        }

        public final float getCornerBR() {
            return this.cornerBR;
        }

        public final float getCornerTL() {
            return this.cornerTL;
        }

        public final float getCornerTR() {
            return this.cornerTR;
        }

        public final int getCoverRadius() {
            return this.coverRadius;
        }

        public final float getCropOffsetU() {
            return this.cropOffsetU;
        }

        public final float getCropOffsetV() {
            return this.cropOffsetV;
        }

        public final float getCropScaleU() {
            return this.cropScaleU;
        }

        public final float getCropScaleV() {
            return this.cropScaleV;
        }

        public final int getDownH() {
            return this.downH;
        }

        public final int getDownW() {
            return this.downW;
        }

        public final float getFeatherPx() {
            return this.featherPx;
        }

        public final int getFillMode() {
            return this.fillMode;
        }

        public final float getFitOffsetU() {
            return this.fitOffsetU;
        }

        public final float getFitOffsetV() {
            return this.fitOffsetV;
        }

        public final float getFitScaleU() {
            return this.fitScaleU;
        }

        public final float getFitScaleV() {
            return this.fitScaleV;
        }

        public final float getMaskX0() {
            return this.maskX0;
        }

        public final float getMaskX1() {
            return this.maskX1;
        }

        public final float getMaskY0() {
            return this.maskY0;
        }

        public final float getMaskY1() {
            return this.maskY1;
        }

        public final float getVideoU0() {
            return this.videoU0;
        }

        public final float getVideoU1() {
            return this.videoU1;
        }

        public final float getVideoV0() {
            return this.videoV0;
        }

        public final float getVideoV1() {
            return this.videoV1;
        }

        public int hashCode() {
            return Integer.hashCode(this.fillMode) + AbstractC2146s70.e(AbstractC0329Kq.a(this.featherPx, AbstractC0329Kq.a(this.cornerTR, AbstractC0329Kq.a(this.cornerTL, AbstractC0329Kq.a(this.cornerBR, AbstractC0329Kq.a(this.cornerBL, AbstractC0329Kq.a(this.maskY1, AbstractC0329Kq.a(this.maskX1, AbstractC0329Kq.a(this.maskY0, AbstractC0329Kq.a(this.maskX0, AbstractC0329Kq.b(this.boxRadius, AbstractC0329Kq.b(this.coverRadius, AbstractC0329Kq.b(this.downH, AbstractC0329Kq.b(this.downW, AbstractC0329Kq.a(this.contentVH, AbstractC0329Kq.a(this.contentUW, AbstractC0329Kq.a(this.contentV0, AbstractC0329Kq.a(this.contentU0, AbstractC0329Kq.a(this.cropOffsetV, AbstractC0329Kq.a(this.cropOffsetU, AbstractC0329Kq.a(this.cropScaleV, AbstractC0329Kq.a(this.cropScaleU, AbstractC0329Kq.a(this.fitOffsetV, AbstractC0329Kq.a(this.fitOffsetU, AbstractC0329Kq.a(this.fitScaleV, AbstractC0329Kq.a(this.fitScaleU, AbstractC0329Kq.a(this.videoV1, AbstractC0329Kq.a(this.videoU1, AbstractC0329Kq.a(this.videoV0, Float.hashCode(this.videoU0) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31, this.blurEnabled);
        }

        public String toString() {
            float f = this.videoU0;
            float f2 = this.videoV0;
            float f3 = this.videoU1;
            float f4 = this.videoV1;
            float f5 = this.fitScaleU;
            float f6 = this.fitScaleV;
            float f7 = this.fitOffsetU;
            float f8 = this.fitOffsetV;
            float f9 = this.cropScaleU;
            float f10 = this.cropScaleV;
            float f11 = this.cropOffsetU;
            float f12 = this.cropOffsetV;
            float f13 = this.contentU0;
            float f14 = this.contentV0;
            float f15 = this.contentUW;
            float f16 = this.contentVH;
            int i = this.downW;
            int i2 = this.downH;
            int i3 = this.coverRadius;
            int i4 = this.boxRadius;
            float f17 = this.maskX0;
            float f18 = this.maskY0;
            float f19 = this.maskX1;
            float f20 = this.maskY1;
            float f21 = this.cornerBL;
            float f22 = this.cornerBR;
            float f23 = this.cornerTL;
            float f24 = this.cornerTR;
            float f25 = this.featherPx;
            boolean z = this.blurEnabled;
            int i5 = this.fillMode;
            StringBuilder sb = new StringBuilder("EffectGeometry(videoU0=");
            sb.append(f);
            sb.append(", videoV0=");
            sb.append(f2);
            sb.append(", videoU1=");
            AbstractC1324hb.w(sb, f3, ", videoV1=", f4, ", fitScaleU=");
            AbstractC1324hb.w(sb, f5, ", fitScaleV=", f6, ", fitOffsetU=");
            AbstractC1324hb.w(sb, f7, ", fitOffsetV=", f8, ", cropScaleU=");
            AbstractC1324hb.w(sb, f9, ", cropScaleV=", f10, ", cropOffsetU=");
            AbstractC1324hb.w(sb, f11, ", cropOffsetV=", f12, ", contentU0=");
            AbstractC1324hb.w(sb, f13, ", contentV0=", f14, ", contentUW=");
            AbstractC1324hb.w(sb, f15, ", contentVH=", f16, ", downW=");
            J7.z(sb, i, ", downH=", i2, ", coverRadius=");
            J7.z(sb, i3, ", boxRadius=", i4, ", maskX0=");
            AbstractC1324hb.w(sb, f17, ", maskY0=", f18, ", maskX1=");
            AbstractC1324hb.w(sb, f19, ", maskY1=", f20, ", cornerBL=");
            AbstractC1324hb.w(sb, f21, ", cornerBR=", f22, ", cornerTL=");
            AbstractC1324hb.w(sb, f23, ", cornerTR=", f24, ", featherPx=");
            sb.append(f25);
            sb.append(", blurEnabled=");
            sb.append(z);
            sb.append(", fillMode=");
            return J7.n(sb, i5, ")");
        }

        public /* synthetic */ EffectGeometry(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, int i, int i2, int i3, int i4, float f17, float f18, float f19, float f20, float f21, float f22, float f23, float f24, float f25, boolean z, int i5, int i6, AbstractC0949cl abstractC0949cl) {
            this(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, i, i2, i3, i4, f17, f18, f19, f20, f21, f22, f23, f24, f25, z, (i6 & 1073741824) != 0 ? 0 : i5);
        }
    }
}
