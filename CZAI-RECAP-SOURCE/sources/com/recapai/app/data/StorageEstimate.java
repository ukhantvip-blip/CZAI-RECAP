package com.recapai.app.data;

import a.AbstractC0949cl;
import a.LM;

/* JADX INFO: loaded from: classes.dex */
public final class StorageEstimate {
    public static final int $stable = 0;
    private final long audioPartsBytes;
    private final long copyBytes;
    private final long marginBytes;
    private final long renderOutputBytes;
    private final long voiceClipsBytes;

    public StorageEstimate(long j, long j2, long j3, long j4, long j5) {
        this.copyBytes = j;
        this.audioPartsBytes = j2;
        this.voiceClipsBytes = j3;
        this.renderOutputBytes = j4;
        this.marginBytes = j5;
    }

    public final long component1() {
        return this.copyBytes;
    }

    public final long component2() {
        return this.audioPartsBytes;
    }

    public final long component3() {
        return this.voiceClipsBytes;
    }

    public final long component4() {
        return this.renderOutputBytes;
    }

    public final long component5() {
        return this.marginBytes;
    }

    public final StorageEstimate copy(long j, long j2, long j3, long j4, long j5) {
        return new StorageEstimate(j, j2, j3, j4, j5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StorageEstimate)) {
            return false;
        }
        StorageEstimate storageEstimate = (StorageEstimate) obj;
        return this.copyBytes == storageEstimate.copyBytes && this.audioPartsBytes == storageEstimate.audioPartsBytes && this.voiceClipsBytes == storageEstimate.voiceClipsBytes && this.renderOutputBytes == storageEstimate.renderOutputBytes && this.marginBytes == storageEstimate.marginBytes;
    }

    public final long getAudioPartsBytes() {
        return this.audioPartsBytes;
    }

    public final long getCopyBytes() {
        return this.copyBytes;
    }

    public final long getMarginBytes() {
        return this.marginBytes;
    }

    public final long getRenderOutputBytes() {
        return this.renderOutputBytes;
    }

    public final long getTotalBytes() {
        return getWorkingBytes() + this.copyBytes + this.renderOutputBytes + this.marginBytes;
    }

    public final long getVoiceClipsBytes() {
        return this.voiceClipsBytes;
    }

    public final long getWorkingBytes() {
        return this.audioPartsBytes + this.voiceClipsBytes;
    }

    public int hashCode() {
        return Long.hashCode(this.marginBytes) + LM.b(LM.b(LM.b(Long.hashCode(this.copyBytes) * 31, 31, this.audioPartsBytes), 31, this.voiceClipsBytes), 31, this.renderOutputBytes);
    }

    public String toString() {
        long j = this.copyBytes;
        long j2 = this.audioPartsBytes;
        long j3 = this.voiceClipsBytes;
        long j4 = this.renderOutputBytes;
        long j5 = this.marginBytes;
        StringBuilder sbS = LM.s("StorageEstimate(copyBytes=", j, ", audioPartsBytes=");
        sbS.append(j2);
        LM.A(sbS, ", voiceClipsBytes=", j3, ", renderOutputBytes=");
        sbS.append(j4);
        sbS.append(", marginBytes=");
        sbS.append(j5);
        sbS.append(")");
        return sbS.toString();
    }

    public /* synthetic */ StorageEstimate(long j, long j2, long j3, long j4, long j5, int i, AbstractC0949cl abstractC0949cl) {
        this(j, j2, j3, j4, (i & 16) != 0 ? 1000000000L : j5);
    }
}
