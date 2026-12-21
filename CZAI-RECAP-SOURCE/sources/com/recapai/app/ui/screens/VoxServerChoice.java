package com.recapai.app.ui.screens;

import a.AbstractC0329Kq;

/* JADX INFO: loaded from: classes2.dex */
public final class VoxServerChoice {
    public static final int $stable = 0;
    private final int failedIndex;
    private final int healthyIndex;

    public VoxServerChoice(int i, int i2) {
        this.failedIndex = i;
        this.healthyIndex = i2;
    }

    public static /* synthetic */ VoxServerChoice copy$default(VoxServerChoice voxServerChoice, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = voxServerChoice.failedIndex;
        }
        if ((i3 & 2) != 0) {
            i2 = voxServerChoice.healthyIndex;
        }
        return voxServerChoice.copy(i, i2);
    }

    public final int component1() {
        return this.failedIndex;
    }

    public final int component2() {
        return this.healthyIndex;
    }

    public final VoxServerChoice copy(int i, int i2) {
        return new VoxServerChoice(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoxServerChoice)) {
            return false;
        }
        VoxServerChoice voxServerChoice = (VoxServerChoice) obj;
        return this.failedIndex == voxServerChoice.failedIndex && this.healthyIndex == voxServerChoice.healthyIndex;
    }

    public final int getFailedIndex() {
        return this.failedIndex;
    }

    public final int getHealthyIndex() {
        return this.healthyIndex;
    }

    public int hashCode() {
        return Integer.hashCode(this.healthyIndex) + (Integer.hashCode(this.failedIndex) * 31);
    }

    public String toString() {
        return AbstractC0329Kq.g("VoxServerChoice(failedIndex=", this.failedIndex, ", healthyIndex=", this.healthyIndex, ")");
    }
}
