package com.recapai.app.ui.screens;

/* JADX INFO: loaded from: classes2.dex */
public final class StorageScanSummary {
    private static Long totalBytes;
    public static final StorageScanSummary INSTANCE = new StorageScanSummary();
    public static final int $stable = 8;

    private StorageScanSummary() {
    }

    public final Long getTotalBytes() {
        return totalBytes;
    }

    public final void setTotalBytes(Long l) {
        totalBytes = l;
    }
}
