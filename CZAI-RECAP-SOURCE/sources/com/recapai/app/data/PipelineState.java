package com.recapai.app.data;

import a.AbstractC0155Dy;
import a.AbstractC0329Kq;
import a.AbstractC0949cl;
import a.AbstractC2146s70;
import a.C1264gp;
import a.LM;
import com.recapai.app.ui.navigation.Routes;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class PipelineState {
    public static final int $stable = 8;
    private final boolean betterMode;
    private final PipelineStep currentStep;
    private final PipelineFailure failure;
    private final List<PipelineMessage> messages;
    private final float overallProgress;
    private final String projectId;
    private final String state;
    private final Map<PipelineStep, PipelineStepCounts> stepCounts;
    private final Map<PipelineStep, Long> stepElapsedMs;
    private final Map<PipelineStep, StepRunState> steps;
    private final long totalElapsedMs;

    /* JADX WARN: Multi-variable type inference failed */
    public PipelineState(String str, boolean z, String str2, PipelineStep pipelineStep, Map<PipelineStep, ? extends StepRunState> map, PipelineFailure pipelineFailure, float f, List<PipelineMessage> list, Map<PipelineStep, Long> map2, long j, Map<PipelineStep, PipelineStepCounts> map3) {
        AbstractC0155Dy.u(str, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(str2, "state");
        AbstractC0155Dy.u(map, "steps");
        AbstractC0155Dy.u(list, "messages");
        AbstractC0155Dy.u(map2, "stepElapsedMs");
        AbstractC0155Dy.u(map3, "stepCounts");
        this.projectId = str;
        this.betterMode = z;
        this.state = str2;
        this.currentStep = pipelineStep;
        this.steps = map;
        this.failure = pipelineFailure;
        this.overallProgress = f;
        this.messages = list;
        this.stepElapsedMs = map2;
        this.totalElapsedMs = j;
        this.stepCounts = map3;
    }

    public final String component1() {
        return this.projectId;
    }

    public final long component10() {
        return this.totalElapsedMs;
    }

    public final Map<PipelineStep, PipelineStepCounts> component11() {
        return this.stepCounts;
    }

    public final boolean component2() {
        return this.betterMode;
    }

    public final String component3() {
        return this.state;
    }

    public final PipelineStep component4() {
        return this.currentStep;
    }

    public final Map<PipelineStep, StepRunState> component5() {
        return this.steps;
    }

    public final PipelineFailure component6() {
        return this.failure;
    }

    public final float component7() {
        return this.overallProgress;
    }

    public final List<PipelineMessage> component8() {
        return this.messages;
    }

    public final Map<PipelineStep, Long> component9() {
        return this.stepElapsedMs;
    }

    public final PipelineState copy(String str, boolean z, String str2, PipelineStep pipelineStep, Map<PipelineStep, ? extends StepRunState> map, PipelineFailure pipelineFailure, float f, List<PipelineMessage> list, Map<PipelineStep, Long> map2, long j, Map<PipelineStep, PipelineStepCounts> map3) {
        AbstractC0155Dy.u(str, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(str2, "state");
        AbstractC0155Dy.u(map, "steps");
        AbstractC0155Dy.u(list, "messages");
        AbstractC0155Dy.u(map2, "stepElapsedMs");
        AbstractC0155Dy.u(map3, "stepCounts");
        return new PipelineState(str, z, str2, pipelineStep, map, pipelineFailure, f, list, map2, j, map3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PipelineState)) {
            return false;
        }
        PipelineState pipelineState = (PipelineState) obj;
        return AbstractC0155Dy.n(this.projectId, pipelineState.projectId) && this.betterMode == pipelineState.betterMode && AbstractC0155Dy.n(this.state, pipelineState.state) && this.currentStep == pipelineState.currentStep && AbstractC0155Dy.n(this.steps, pipelineState.steps) && AbstractC0155Dy.n(this.failure, pipelineState.failure) && Float.compare(this.overallProgress, pipelineState.overallProgress) == 0 && AbstractC0155Dy.n(this.messages, pipelineState.messages) && AbstractC0155Dy.n(this.stepElapsedMs, pipelineState.stepElapsedMs) && this.totalElapsedMs == pipelineState.totalElapsedMs && AbstractC0155Dy.n(this.stepCounts, pipelineState.stepCounts);
    }

    public final boolean getBetterMode() {
        return this.betterMode;
    }

    public final PipelineStep getCurrentStep() {
        return this.currentStep;
    }

    public final PipelineFailure getFailure() {
        return this.failure;
    }

    public final List<PipelineMessage> getMessages() {
        return this.messages;
    }

    public final float getOverallProgress() {
        return this.overallProgress;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final String getState() {
        return this.state;
    }

    public final Map<PipelineStep, PipelineStepCounts> getStepCounts() {
        return this.stepCounts;
    }

    public final Map<PipelineStep, Long> getStepElapsedMs() {
        return this.stepElapsedMs;
    }

    public final Map<PipelineStep, StepRunState> getSteps() {
        return this.steps;
    }

    public final long getTotalElapsedMs() {
        return this.totalElapsedMs;
    }

    public int hashCode() {
        int iD = AbstractC2146s70.d(AbstractC2146s70.e(this.projectId.hashCode() * 31, 31, this.betterMode), 31, this.state);
        PipelineStep pipelineStep = this.currentStep;
        int iHashCode = (this.steps.hashCode() + ((iD + (pipelineStep == null ? 0 : pipelineStep.hashCode())) * 31)) * 31;
        PipelineFailure pipelineFailure = this.failure;
        return this.stepCounts.hashCode() + LM.b((this.stepElapsedMs.hashCode() + LM.c(this.messages, AbstractC0329Kq.a(this.overallProgress, (iHashCode + (pipelineFailure != null ? pipelineFailure.hashCode() : 0)) * 31, 31), 31)) * 31, 31, this.totalElapsedMs);
    }

    public String toString() {
        return "PipelineState(projectId=" + this.projectId + ", betterMode=" + this.betterMode + ", state=" + this.state + ", currentStep=" + this.currentStep + ", steps=" + this.steps + ", failure=" + this.failure + ", overallProgress=" + this.overallProgress + ", messages=" + this.messages + ", stepElapsedMs=" + this.stepElapsedMs + ", totalElapsedMs=" + this.totalElapsedMs + ", stepCounts=" + this.stepCounts + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PipelineState(String str, boolean z, String str2, PipelineStep pipelineStep, Map map, PipelineFailure pipelineFailure, float f, List list, Map map2, long j, Map map3, int i, AbstractC0949cl abstractC0949cl) {
        int i2 = i & 256;
        C1264gp c1264gp = C1264gp.f1877a;
        this(str, z, str2, pipelineStep, map, pipelineFailure, f, list, i2 != 0 ? c1264gp : map2, (i & 512) != 0 ? 0L : j, (i & 1024) != 0 ? c1264gp : map3);
    }
}
