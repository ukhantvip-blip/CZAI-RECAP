package com.recapai.app.ui.screens;

import a.AbstractC2146s70;
import a.LM;

/* JADX INFO: loaded from: classes2.dex */
public final class SelfTestSample {
    public static final int $stable = 0;
    private final double boxDiff;
    private final double controlDiff;
    private final double gradientRatio;
    private final boolean isBlack;
    private final boolean layoutOk;
    private final double meanDiffVsPrev;
    private final long positionMs;
    private final double sharpEnergy;
    private final long timeMs;

    public SelfTestSample(long j, boolean z, double d, double d2, double d3, double d4, boolean z2, long j2, double d5) {
        this.timeMs = j;
        this.isBlack = z;
        this.gradientRatio = d;
        this.sharpEnergy = d2;
        this.boxDiff = d3;
        this.controlDiff = d4;
        this.layoutOk = z2;
        this.positionMs = j2;
        this.meanDiffVsPrev = d5;
    }

    public final long component1() {
        return this.timeMs;
    }

    public final boolean component2() {
        return this.isBlack;
    }

    public final double component3() {
        return this.gradientRatio;
    }

    public final double component4() {
        return this.sharpEnergy;
    }

    public final double component5() {
        return this.boxDiff;
    }

    public final double component6() {
        return this.controlDiff;
    }

    public final boolean component7() {
        return this.layoutOk;
    }

    public final long component8() {
        return this.positionMs;
    }

    public final double component9() {
        return this.meanDiffVsPrev;
    }

    public final SelfTestSample copy(long j, boolean z, double d, double d2, double d3, double d4, boolean z2, long j2, double d5) {
        return new SelfTestSample(j, z, d, d2, d3, d4, z2, j2, d5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelfTestSample)) {
            return false;
        }
        SelfTestSample selfTestSample = (SelfTestSample) obj;
        return this.timeMs == selfTestSample.timeMs && this.isBlack == selfTestSample.isBlack && Double.compare(this.gradientRatio, selfTestSample.gradientRatio) == 0 && Double.compare(this.sharpEnergy, selfTestSample.sharpEnergy) == 0 && Double.compare(this.boxDiff, selfTestSample.boxDiff) == 0 && Double.compare(this.controlDiff, selfTestSample.controlDiff) == 0 && this.layoutOk == selfTestSample.layoutOk && this.positionMs == selfTestSample.positionMs && Double.compare(this.meanDiffVsPrev, selfTestSample.meanDiffVsPrev) == 0;
    }

    public final double getBoxDiff() {
        return this.boxDiff;
    }

    public final double getControlDiff() {
        return this.controlDiff;
    }

    public final double getGradientRatio() {
        return this.gradientRatio;
    }

    public final boolean getLayoutOk() {
        return this.layoutOk;
    }

    public final double getMeanDiffVsPrev() {
        return this.meanDiffVsPrev;
    }

    public final long getPositionMs() {
        return this.positionMs;
    }

    public final double getSharpEnergy() {
        return this.sharpEnergy;
    }

    public final long getTimeMs() {
        return this.timeMs;
    }

    public int hashCode() {
        return Double.hashCode(this.meanDiffVsPrev) + LM.b(AbstractC2146s70.e(AbstractC2146s70.c(AbstractC2146s70.c(AbstractC2146s70.c(AbstractC2146s70.c(AbstractC2146s70.e(Long.hashCode(this.timeMs) * 31, 31, this.isBlack), 31, this.gradientRatio), 31, this.sharpEnergy), 31, this.boxDiff), 31, this.controlDiff), 31, this.layoutOk), 31, this.positionMs);
    }

    public final boolean isBlack() {
        return this.isBlack;
    }

    public String toString() {
        long j = this.timeMs;
        boolean z = this.isBlack;
        double d = this.gradientRatio;
        double d2 = this.sharpEnergy;
        double d3 = this.boxDiff;
        double d4 = this.controlDiff;
        boolean z2 = this.layoutOk;
        long j2 = this.positionMs;
        double d5 = this.meanDiffVsPrev;
        StringBuilder sb = new StringBuilder("SelfTestSample(timeMs=");
        sb.append(j);
        sb.append(", isBlack=");
        sb.append(z);
        sb.append(", gradientRatio=");
        sb.append(d);
        sb.append(", sharpEnergy=");
        sb.append(d2);
        sb.append(", boxDiff=");
        sb.append(d3);
        sb.append(", controlDiff=");
        sb.append(d4);
        sb.append(", layoutOk=");
        sb.append(z2);
        LM.A(sb, ", positionMs=", j2, ", meanDiffVsPrev=");
        sb.append(d5);
        sb.append(")");
        return sb.toString();
    }
}
