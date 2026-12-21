package com.recapai.app.data.combine;

/* JADX INFO: loaded from: classes.dex */
public final class TrackTimer {
    public static final int $stable = 8;
    private long inCum;
    private final long inScale;
    private final long outScale;

    public TrackTimer(long j, long j2) {
        this.inScale = j;
        this.outScale = j2;
    }

    public final long scale(long j) {
        long j2 = this.inScale;
        long j3 = this.outScale;
        if (j2 == j3) {
            return j;
        }
        return Math.floorDiv((j2 / ((long) 2)) + (j * j3), j2);
    }

    public final long toOut(long j) {
        long j2 = this.inCum + j;
        this.inCum = j2;
        long j3 = this.inScale;
        long j4 = this.outScale;
        if (j3 == j4) {
            return j2;
        }
        return ((j3 / ((long) 2)) + (j2 * j4)) / j3;
    }
}
