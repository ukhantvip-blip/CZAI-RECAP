package com.recapai.app.ui.screens;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class MusicSaveGuard {
    public static final int $stable = 8;
    private final AtomicBoolean busy = new AtomicBoolean(false);

    public final boolean isBusy() {
        return this.busy.get();
    }

    public final void release() {
        this.busy.set(false);
    }

    public final boolean tryAcquire() {
        return this.busy.compareAndSet(false, true);
    }
}
