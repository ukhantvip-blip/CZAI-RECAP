package com.recapai.app.data.media;

import a.AbstractC2146s70;

/* JADX INFO: loaded from: classes.dex */
public final class AudioPartRange {
    public static final int $stable = 0;
    private final double audioEndSec;
    private final double audioStartSec;
    private final double nominalEndSec;
    private final double nominalStartSec;

    public AudioPartRange(double d, double d2, double d3, double d4) {
        this.nominalStartSec = d;
        this.nominalEndSec = d2;
        this.audioStartSec = d3;
        this.audioEndSec = d4;
    }

    public final double component1() {
        return this.nominalStartSec;
    }

    public final double component2() {
        return this.nominalEndSec;
    }

    public final double component3() {
        return this.audioStartSec;
    }

    public final double component4() {
        return this.audioEndSec;
    }

    public final AudioPartRange copy(double d, double d2, double d3, double d4) {
        return new AudioPartRange(d, d2, d3, d4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioPartRange)) {
            return false;
        }
        AudioPartRange audioPartRange = (AudioPartRange) obj;
        return Double.compare(this.nominalStartSec, audioPartRange.nominalStartSec) == 0 && Double.compare(this.nominalEndSec, audioPartRange.nominalEndSec) == 0 && Double.compare(this.audioStartSec, audioPartRange.audioStartSec) == 0 && Double.compare(this.audioEndSec, audioPartRange.audioEndSec) == 0;
    }

    public final double getAudioEndSec() {
        return this.audioEndSec;
    }

    public final double getAudioStartSec() {
        return this.audioStartSec;
    }

    public final double getNominalEndSec() {
        return this.nominalEndSec;
    }

    public final double getNominalStartSec() {
        return this.nominalStartSec;
    }

    public int hashCode() {
        return Double.hashCode(this.audioEndSec) + AbstractC2146s70.c(AbstractC2146s70.c(Double.hashCode(this.nominalStartSec) * 31, 31, this.nominalEndSec), 31, this.audioStartSec);
    }

    public String toString() {
        return "AudioPartRange(nominalStartSec=" + this.nominalStartSec + ", nominalEndSec=" + this.nominalEndSec + ", audioStartSec=" + this.audioStartSec + ", audioEndSec=" + this.audioEndSec + ")";
    }
}
