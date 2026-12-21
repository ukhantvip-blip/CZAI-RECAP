package com.recapai.app.data;

import a.InterfaceC1035du;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class ApiTranslationControl {
    public static final int $stable = 8;
    private InterfaceC1035du onOpenRouterSlow;
    private final AtomicBoolean paused = new AtomicBoolean(false);
    private final AtomicBoolean stopped = new AtomicBoolean(false);

    public final InterfaceC1035du getOnOpenRouterSlow() {
        return this.onOpenRouterSlow;
    }

    public final boolean isPaused() {
        return this.paused.get();
    }

    public final boolean isStopped() {
        return this.stopped.get();
    }

    public final void requestPause() {
        this.paused.set(true);
    }

    public final void requestStop() {
        this.stopped.set(true);
    }

    public final void resume() {
        this.paused.set(false);
    }

    public final void setOnOpenRouterSlow(InterfaceC1035du interfaceC1035du) {
        this.onOpenRouterSlow = interfaceC1035du;
    }
}
