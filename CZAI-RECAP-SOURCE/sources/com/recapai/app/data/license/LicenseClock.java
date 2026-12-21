package com.recapai.app.data.license;

/* JADX INFO: loaded from: classes.dex */
public final class LicenseClock {
    public static final int $stable = 0;
    public static final LicenseClock INSTANCE = new LicenseClock();
    public static final long OFFLINE_GRACE_MS = 259200000;
    public static final long TAMPER_TOLERANCE_MS = 300000;

    private LicenseClock() {
    }

    public final boolean isOfflineGraceSpent(long j) {
        return j > 259200000;
    }

    public final boolean isReboot(long j, long j2) {
        return j2 > 0 && j < j2;
    }

    public final boolean isTampered(long j, long j2) {
        return j2 > 0 && j < j2 - 300000;
    }

    public final long serverNowMs(long j, long j2, long j3) {
        return (j3 - j2) + j;
    }
}
