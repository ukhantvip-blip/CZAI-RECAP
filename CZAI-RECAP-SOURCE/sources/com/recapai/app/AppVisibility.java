package com.recapai.app;

/* JADX INFO: loaded from: classes.dex */
public final class AppVisibility {
    private static volatile boolean isBackgrounded;
    public static final AppVisibility INSTANCE = new AppVisibility();
    public static final int $stable = 8;

    private AppVisibility() {
    }

    public final boolean isBackgrounded() {
        return isBackgrounded;
    }

    public final void setBackgrounded(boolean z) {
        isBackgrounded = z;
    }
}
