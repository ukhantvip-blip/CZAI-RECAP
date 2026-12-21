package com.recapai.app.nara;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class NaraMemoryPressure {
    public static final NaraMemoryPressure INSTANCE = new NaraMemoryPressure();
    private static final AtomicBoolean signalled = new AtomicBoolean(false);
    public static final int $stable = 8;

    private NaraMemoryPressure() {
    }

    public final boolean consume() {
        return signalled.getAndSet(false);
    }

    public final boolean isSignalled() {
        return signalled.get();
    }

    public final void signal() {
        signalled.set(true);
    }
}
