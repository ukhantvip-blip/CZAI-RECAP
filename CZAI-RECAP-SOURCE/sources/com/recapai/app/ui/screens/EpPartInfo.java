package com.recapai.app.ui.screens;

import a.LM;

/* JADX INFO: loaded from: classes2.dex */
public final class EpPartInfo {
    public static final int $stable = 0;
    private final long durationMs;
    private final long sizeBytes;

    public EpPartInfo(long j, long j2) {
        this.durationMs = j;
        this.sizeBytes = j2;
    }

    public static /* synthetic */ EpPartInfo copy$default(EpPartInfo epPartInfo, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = epPartInfo.durationMs;
        }
        if ((i & 2) != 0) {
            j2 = epPartInfo.sizeBytes;
        }
        return epPartInfo.copy(j, j2);
    }

    public final long component1() {
        return this.durationMs;
    }

    public final long component2() {
        return this.sizeBytes;
    }

    public final EpPartInfo copy(long j, long j2) {
        return new EpPartInfo(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EpPartInfo)) {
            return false;
        }
        EpPartInfo epPartInfo = (EpPartInfo) obj;
        return this.durationMs == epPartInfo.durationMs && this.sizeBytes == epPartInfo.sizeBytes;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final long getSizeBytes() {
        return this.sizeBytes;
    }

    public int hashCode() {
        return Long.hashCode(this.sizeBytes) + (Long.hashCode(this.durationMs) * 31);
    }

    public String toString() {
        return LM.j(this.sizeBytes, ")", LM.s("EpPartInfo(durationMs=", this.durationMs, ", sizeBytes="));
    }
}
