package com.recapai.app.ui.screens;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class S5DiagPlayers {
    public static final S5DiagPlayers INSTANCE = new S5DiagPlayers();
    private static final AtomicInteger count = new AtomicInteger(0);
    public static final int $stable = 8;

    private S5DiagPlayers() {
    }

    public final int built() {
        return count.incrementAndGet();
    }

    public final int released() {
        return count.decrementAndGet();
    }
}
