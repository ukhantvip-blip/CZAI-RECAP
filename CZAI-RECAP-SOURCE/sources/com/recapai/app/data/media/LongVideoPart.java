package com.recapai.app.data.media;

import a.AbstractC0949cl;
import a.LM;

/* JADX INFO: loaded from: classes.dex */
public final class LongVideoPart {
    public static final int $stable = 0;
    private final long audioEndMs;
    private final long audioStartMs;
    private final int index;
    private final long nominalEndMs;
    private final long nominalStartMs;
    private final boolean silenceCut;

    public LongVideoPart(int i, long j, long j2, long j3, long j4, boolean z) {
        this.index = i;
        this.nominalStartMs = j;
        this.nominalEndMs = j2;
        this.audioStartMs = j3;
        this.audioEndMs = j4;
        this.silenceCut = z;
    }

    public final int component1() {
        return this.index;
    }

    public final long component2() {
        return this.nominalStartMs;
    }

    public final long component3() {
        return this.nominalEndMs;
    }

    public final long component4() {
        return this.audioStartMs;
    }

    public final long component5() {
        return this.audioEndMs;
    }

    public final boolean component6() {
        return this.silenceCut;
    }

    public final LongVideoPart copy(int i, long j, long j2, long j3, long j4, boolean z) {
        return new LongVideoPart(i, j, j2, j3, j4, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongVideoPart)) {
            return false;
        }
        LongVideoPart longVideoPart = (LongVideoPart) obj;
        return this.index == longVideoPart.index && this.nominalStartMs == longVideoPart.nominalStartMs && this.nominalEndMs == longVideoPart.nominalEndMs && this.audioStartMs == longVideoPart.audioStartMs && this.audioEndMs == longVideoPart.audioEndMs && this.silenceCut == longVideoPart.silenceCut;
    }

    public final long getAudioEndMs() {
        return this.audioEndMs;
    }

    public final long getAudioStartMs() {
        return this.audioStartMs;
    }

    public final boolean getHasOverlap() {
        return this.audioStartMs < this.nominalStartMs;
    }

    public final int getIndex() {
        return this.index;
    }

    public final long getNominalEndMs() {
        return this.nominalEndMs;
    }

    public final long getNominalStartMs() {
        return this.nominalStartMs;
    }

    public final boolean getSilenceCut() {
        return this.silenceCut;
    }

    public int hashCode() {
        return Boolean.hashCode(this.silenceCut) + LM.b(LM.b(LM.b(LM.b(Integer.hashCode(this.index) * 31, 31, this.nominalStartMs), 31, this.nominalEndMs), 31, this.audioStartMs), 31, this.audioEndMs);
    }

    public final AudioPartRange toAudioPartRange() {
        return new AudioPartRange(this.nominalStartMs / 1000.0d, this.nominalEndMs / 1000.0d, this.audioStartMs / 1000.0d, this.audioEndMs / 1000.0d);
    }

    public String toString() {
        int i = this.index;
        long j = this.nominalStartMs;
        long j2 = this.nominalEndMs;
        long j3 = this.audioStartMs;
        long j4 = this.audioEndMs;
        boolean z = this.silenceCut;
        StringBuilder sb = new StringBuilder("LongVideoPart(index=");
        sb.append(i);
        sb.append(", nominalStartMs=");
        sb.append(j);
        LM.A(sb, ", nominalEndMs=", j2, ", audioStartMs=");
        sb.append(j3);
        LM.A(sb, ", audioEndMs=", j4, ", silenceCut=");
        return LM.r(sb, z, ")");
    }

    public /* synthetic */ LongVideoPart(int i, long j, long j2, long j3, long j4, boolean z, int i2, AbstractC0949cl abstractC0949cl) {
        this(i, j, j2, j3, j4, (i2 & 32) != 0 ? false : z);
    }
}
