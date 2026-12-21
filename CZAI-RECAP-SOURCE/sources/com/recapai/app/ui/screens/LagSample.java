package com.recapai.app.ui.screens;

import a.AbstractC2146s70;

/* JADX INFO: loaded from: classes2.dex */
public final class LagSample {
    public static final int $stable = 0;
    private final long atMs;
    private final boolean matchesOld;
    private final boolean matchesTarget;

    public LagSample(long j, boolean z, boolean z2) {
        this.atMs = j;
        this.matchesTarget = z;
        this.matchesOld = z2;
    }

    public static /* synthetic */ LagSample copy$default(LagSample lagSample, long j, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = lagSample.atMs;
        }
        if ((i & 2) != 0) {
            z = lagSample.matchesTarget;
        }
        if ((i & 4) != 0) {
            z2 = lagSample.matchesOld;
        }
        return lagSample.copy(j, z, z2);
    }

    public final long component1() {
        return this.atMs;
    }

    public final boolean component2() {
        return this.matchesTarget;
    }

    public final boolean component3() {
        return this.matchesOld;
    }

    public final LagSample copy(long j, boolean z, boolean z2) {
        return new LagSample(j, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LagSample)) {
            return false;
        }
        LagSample lagSample = (LagSample) obj;
        return this.atMs == lagSample.atMs && this.matchesTarget == lagSample.matchesTarget && this.matchesOld == lagSample.matchesOld;
    }

    public final long getAtMs() {
        return this.atMs;
    }

    public final boolean getMatchesOld() {
        return this.matchesOld;
    }

    public final boolean getMatchesTarget() {
        return this.matchesTarget;
    }

    public int hashCode() {
        return Boolean.hashCode(this.matchesOld) + AbstractC2146s70.e(Long.hashCode(this.atMs) * 31, 31, this.matchesTarget);
    }

    public String toString() {
        return "LagSample(atMs=" + this.atMs + ", matchesTarget=" + this.matchesTarget + ", matchesOld=" + this.matchesOld + ")";
    }
}
