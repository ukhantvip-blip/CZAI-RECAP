package com.recapai.app.ui.screens;

import com.recapai.app.domain.render.PreviewBlurGeometry;

/* JADX INFO: loaded from: classes2.dex */
public final class PreviewBlurGeometryHolder {
    public static final int $stable = 8;
    private volatile PreviewBlurGeometry.EffectGeometry geometry;
    private volatile int outputHeight;
    private volatile int outputWidth;

    public final PreviewBlurGeometry.EffectGeometry getGeometry() {
        return this.geometry;
    }

    public final int getOutputHeight() {
        return this.outputHeight;
    }

    public final int getOutputWidth() {
        return this.outputWidth;
    }

    public final void setGeometry(PreviewBlurGeometry.EffectGeometry effectGeometry) {
        this.geometry = effectGeometry;
    }

    public final void setOutputHeight(int i) {
        this.outputHeight = i;
    }

    public final void setOutputWidth(int i) {
        this.outputWidth = i;
    }
}
