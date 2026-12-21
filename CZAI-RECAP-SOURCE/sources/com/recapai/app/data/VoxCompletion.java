package com.recapai.app.data;

import a.LM;

/* JADX INFO: loaded from: classes.dex */
public final class VoxCompletion {
    public static final int $stable = 0;
    private final long completedAtMs;
    private final long totalMs;

    public VoxCompletion(long j, long j2) {
        this.completedAtMs = j;
        this.totalMs = j2;
    }

    public static /* synthetic */ VoxCompletion copy$default(VoxCompletion voxCompletion, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = voxCompletion.completedAtMs;
        }
        if ((i & 2) != 0) {
            j2 = voxCompletion.totalMs;
        }
        return voxCompletion.copy(j, j2);
    }

    public final long component1() {
        return this.completedAtMs;
    }

    public final long component2() {
        return this.totalMs;
    }

    public final VoxCompletion copy(long j, long j2) {
        return new VoxCompletion(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoxCompletion)) {
            return false;
        }
        VoxCompletion voxCompletion = (VoxCompletion) obj;
        return this.completedAtMs == voxCompletion.completedAtMs && this.totalMs == voxCompletion.totalMs;
    }

    public final long getCompletedAtMs() {
        return this.completedAtMs;
    }

    public final long getTotalMs() {
        return this.totalMs;
    }

    public int hashCode() {
        return Long.hashCode(this.totalMs) + (Long.hashCode(this.completedAtMs) * 31);
    }

    public String toString() {
        return LM.j(this.totalMs, ")", LM.s("VoxCompletion(completedAtMs=", this.completedAtMs, ", totalMs="));
    }
}
