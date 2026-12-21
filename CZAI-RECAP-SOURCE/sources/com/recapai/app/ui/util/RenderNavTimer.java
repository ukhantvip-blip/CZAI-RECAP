package com.recapai.app.ui.util;

/* JADX INFO: loaded from: classes2.dex */
public final class RenderNavTimer {
    private static volatile long renderTapMs;
    public static final RenderNavTimer INSTANCE = new RenderNavTimer();
    public static final int $stable = 8;

    private RenderNavTimer() {
    }

    public final long getRenderTapMs() {
        return renderTapMs;
    }

    public final void setRenderTapMs(long j) {
        renderTapMs = j;
    }
}
