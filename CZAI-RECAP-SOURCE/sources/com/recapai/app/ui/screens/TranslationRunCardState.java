package com.recapai.app.ui.screens;

import a.AbstractC0155Dy;
import a.AbstractC0329Kq;
import a.AbstractC2146s70;
import a.J7;
import a.LM;
import com.recapai.app.data.TranslationRunPhase;

/* JADX INFO: loaded from: classes2.dex */
public final class TranslationRunCardState {
    public static final int $stable = 0;
    private final int completedParts;
    private final long elapsedMs;
    private final long estimatedRemainingMs;
    private final boolean isDone;
    private final int part;
    private final TranslationRunPhase phase;
    private final float progress;
    private final String providerLabel;
    private final int runEpoch;
    private final String stageLabel;
    private final int totalParts;
    private final String warning;

    public TranslationRunCardState(TranslationRunPhase translationRunPhase, int i, int i2, int i3, float f, String str, long j, long j2, String str2, boolean z, String str3, int i4) {
        AbstractC0155Dy.u(translationRunPhase, "phase");
        AbstractC0155Dy.u(str, "stageLabel");
        AbstractC0155Dy.u(str3, "providerLabel");
        this.phase = translationRunPhase;
        this.part = i;
        this.totalParts = i2;
        this.completedParts = i3;
        this.progress = f;
        this.stageLabel = str;
        this.elapsedMs = j;
        this.estimatedRemainingMs = j2;
        this.warning = str2;
        this.isDone = z;
        this.providerLabel = str3;
        this.runEpoch = i4;
    }

    public final TranslationRunPhase component1() {
        return this.phase;
    }

    public final boolean component10() {
        return this.isDone;
    }

    public final String component11() {
        return this.providerLabel;
    }

    public final int component12() {
        return this.runEpoch;
    }

    public final int component2() {
        return this.part;
    }

    public final int component3() {
        return this.totalParts;
    }

    public final int component4() {
        return this.completedParts;
    }

    public final float component5() {
        return this.progress;
    }

    public final String component6() {
        return this.stageLabel;
    }

    public final long component7() {
        return this.elapsedMs;
    }

    public final long component8() {
        return this.estimatedRemainingMs;
    }

    public final String component9() {
        return this.warning;
    }

    public final TranslationRunCardState copy(TranslationRunPhase translationRunPhase, int i, int i2, int i3, float f, String str, long j, long j2, String str2, boolean z, String str3, int i4) {
        AbstractC0155Dy.u(translationRunPhase, "phase");
        AbstractC0155Dy.u(str, "stageLabel");
        AbstractC0155Dy.u(str3, "providerLabel");
        return new TranslationRunCardState(translationRunPhase, i, i2, i3, f, str, j, j2, str2, z, str3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TranslationRunCardState)) {
            return false;
        }
        TranslationRunCardState translationRunCardState = (TranslationRunCardState) obj;
        return this.phase == translationRunCardState.phase && this.part == translationRunCardState.part && this.totalParts == translationRunCardState.totalParts && this.completedParts == translationRunCardState.completedParts && Float.compare(this.progress, translationRunCardState.progress) == 0 && AbstractC0155Dy.n(this.stageLabel, translationRunCardState.stageLabel) && this.elapsedMs == translationRunCardState.elapsedMs && this.estimatedRemainingMs == translationRunCardState.estimatedRemainingMs && AbstractC0155Dy.n(this.warning, translationRunCardState.warning) && this.isDone == translationRunCardState.isDone && AbstractC0155Dy.n(this.providerLabel, translationRunCardState.providerLabel) && this.runEpoch == translationRunCardState.runEpoch;
    }

    public final int getCompletedParts() {
        return this.completedParts;
    }

    public final long getElapsedMs() {
        return this.elapsedMs;
    }

    public final long getEstimatedRemainingMs() {
        return this.estimatedRemainingMs;
    }

    public final int getPart() {
        return this.part;
    }

    public final TranslationRunPhase getPhase() {
        return this.phase;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final String getProviderLabel() {
        return this.providerLabel;
    }

    public final int getRunEpoch() {
        return this.runEpoch;
    }

    public final String getStageLabel() {
        return this.stageLabel;
    }

    public final int getTotalParts() {
        return this.totalParts;
    }

    public final String getWarning() {
        return this.warning;
    }

    public int hashCode() {
        int iB = LM.b(LM.b(AbstractC2146s70.d(AbstractC0329Kq.a(this.progress, AbstractC0329Kq.b(this.completedParts, AbstractC0329Kq.b(this.totalParts, AbstractC0329Kq.b(this.part, this.phase.hashCode() * 31, 31), 31), 31), 31), 31, this.stageLabel), 31, this.elapsedMs), 31, this.estimatedRemainingMs);
        String str = this.warning;
        return Integer.hashCode(this.runEpoch) + AbstractC2146s70.d(AbstractC2146s70.e((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.isDone), 31, this.providerLabel);
    }

    public final boolean isDone() {
        return this.isDone;
    }

    public String toString() {
        TranslationRunPhase translationRunPhase = this.phase;
        int i = this.part;
        int i2 = this.totalParts;
        int i3 = this.completedParts;
        float f = this.progress;
        String str = this.stageLabel;
        long j = this.elapsedMs;
        long j2 = this.estimatedRemainingMs;
        String str2 = this.warning;
        boolean z = this.isDone;
        String str3 = this.providerLabel;
        int i4 = this.runEpoch;
        StringBuilder sb = new StringBuilder("TranslationRunCardState(phase=");
        sb.append(translationRunPhase);
        sb.append(", part=");
        sb.append(i);
        sb.append(", totalParts=");
        J7.z(sb, i2, ", completedParts=", i3, ", progress=");
        sb.append(f);
        sb.append(", stageLabel=");
        sb.append(str);
        sb.append(", elapsedMs=");
        sb.append(j);
        LM.A(sb, ", estimatedRemainingMs=", j2, ", warning=");
        sb.append(str2);
        sb.append(", isDone=");
        sb.append(z);
        sb.append(", providerLabel=");
        sb.append(str3);
        sb.append(", runEpoch=");
        sb.append(i4);
        sb.append(")");
        return sb.toString();
    }
}
