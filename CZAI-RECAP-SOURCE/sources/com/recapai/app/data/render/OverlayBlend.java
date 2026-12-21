package com.recapai.app.data.render;

/* JADX INFO: loaded from: classes.dex */
public final class OverlayBlend {
    public static final int $stable = 0;
    public static final int DST_FACTOR = 771;
    public static final OverlayBlend INSTANCE = new OverlayBlend();
    public static final int SRC_FACTOR = 1;

    private OverlayBlend() {
    }

    public final float channel(float f, float f2, float f3) {
        return ((1.0f - f2) * f3) + f;
    }
}
