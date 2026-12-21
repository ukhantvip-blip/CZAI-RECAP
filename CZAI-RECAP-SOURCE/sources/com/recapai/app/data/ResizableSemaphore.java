package com.recapai.app.data;

import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes.dex */
final class ResizableSemaphore extends Semaphore {
    public ResizableSemaphore(int i) {
        super(i);
    }

    public final void reduce(int i) {
        reducePermits(i);
    }
}
