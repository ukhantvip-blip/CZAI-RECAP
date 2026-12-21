package com.recapai.app.ui.screens;

/* JADX INFO: loaded from: classes2.dex */
public final class PreviewRecoveryGuard {
    public static final int $stable = 8;
    private int attempts;
    private boolean recovering;
    private boolean retryShown;
    private boolean sawBuffering;

    private final PreviewRecoverAction fail() {
        if (this.retryShown) {
            return PreviewRecoverAction.IGNORE;
        }
        if (this.recovering && !this.sawBuffering) {
            return PreviewRecoverAction.IGNORE;
        }
        if (this.attempts != 0) {
            this.retryShown = true;
            this.recovering = false;
            return PreviewRecoverAction.SHOW_RETRY;
        }
        this.attempts = 1;
        this.recovering = true;
        this.sawBuffering = false;
        return PreviewRecoverAction.RECOVER;
    }

    public final void onBuffering() {
        if (this.recovering) {
            this.sawBuffering = true;
        }
    }

    public final PreviewRecoverAction onError() {
        return fail();
    }

    public final PreviewRecoverAction onIdle(boolean z) {
        return !z ? PreviewRecoverAction.IGNORE : fail();
    }

    public final void onManualRetry() {
        onSeek();
    }

    public final void onReady() {
        onSeek();
    }

    public final void onSeek() {
        this.attempts = 0;
        this.recovering = false;
        this.sawBuffering = false;
        this.retryShown = false;
    }
}
