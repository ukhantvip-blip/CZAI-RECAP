package com.recapai.app.data.local;

import a.AbstractC0155Dy;
import a.AbstractC0329Kq;
import a.AbstractC0949cl;
import a.AbstractC1324hb;
import a.AbstractC2146s70;
import a.J7;
import a.LM;
import com.recapai.app.ui.navigation.Routes;

/* JADX INFO: loaded from: classes.dex */
public final class PipelineStateEntity {
    public static final int $stable = 0;
    private final int currentStep;
    private final String failedCode;
    private final String failedMessage;
    private final String failedRefIds;
    private final String projectId;
    private final int queuePosition;
    private final long startedAtMs;
    private final String state;
    private final String stepElapsedMsJson;
    private final String stepStatesJson;
    private final long updatedAtMs;

    public PipelineStateEntity(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, long j, long j2, int i2) {
        AbstractC0155Dy.u(str, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(str2, "state");
        AbstractC0155Dy.u(str3, "stepStatesJson");
        AbstractC0155Dy.u(str4, "stepElapsedMsJson");
        AbstractC0155Dy.u(str7, "failedRefIds");
        this.projectId = str;
        this.state = str2;
        this.currentStep = i;
        this.stepStatesJson = str3;
        this.stepElapsedMsJson = str4;
        this.failedCode = str5;
        this.failedMessage = str6;
        this.failedRefIds = str7;
        this.startedAtMs = j;
        this.updatedAtMs = j2;
        this.queuePosition = i2;
    }

    public final String component1() {
        return this.projectId;
    }

    public final long component10() {
        return this.updatedAtMs;
    }

    public final int component11() {
        return this.queuePosition;
    }

    public final String component2() {
        return this.state;
    }

    public final int component3() {
        return this.currentStep;
    }

    public final String component4() {
        return this.stepStatesJson;
    }

    public final String component5() {
        return this.stepElapsedMsJson;
    }

    public final String component6() {
        return this.failedCode;
    }

    public final String component7() {
        return this.failedMessage;
    }

    public final String component8() {
        return this.failedRefIds;
    }

    public final long component9() {
        return this.startedAtMs;
    }

    public final PipelineStateEntity copy(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, long j, long j2, int i2) {
        AbstractC0155Dy.u(str, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(str2, "state");
        AbstractC0155Dy.u(str3, "stepStatesJson");
        AbstractC0155Dy.u(str4, "stepElapsedMsJson");
        AbstractC0155Dy.u(str7, "failedRefIds");
        return new PipelineStateEntity(str, str2, i, str3, str4, str5, str6, str7, j, j2, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PipelineStateEntity)) {
            return false;
        }
        PipelineStateEntity pipelineStateEntity = (PipelineStateEntity) obj;
        return AbstractC0155Dy.n(this.projectId, pipelineStateEntity.projectId) && AbstractC0155Dy.n(this.state, pipelineStateEntity.state) && this.currentStep == pipelineStateEntity.currentStep && AbstractC0155Dy.n(this.stepStatesJson, pipelineStateEntity.stepStatesJson) && AbstractC0155Dy.n(this.stepElapsedMsJson, pipelineStateEntity.stepElapsedMsJson) && AbstractC0155Dy.n(this.failedCode, pipelineStateEntity.failedCode) && AbstractC0155Dy.n(this.failedMessage, pipelineStateEntity.failedMessage) && AbstractC0155Dy.n(this.failedRefIds, pipelineStateEntity.failedRefIds) && this.startedAtMs == pipelineStateEntity.startedAtMs && this.updatedAtMs == pipelineStateEntity.updatedAtMs && this.queuePosition == pipelineStateEntity.queuePosition;
    }

    public final int getCurrentStep() {
        return this.currentStep;
    }

    public final String getFailedCode() {
        return this.failedCode;
    }

    public final String getFailedMessage() {
        return this.failedMessage;
    }

    public final String getFailedRefIds() {
        return this.failedRefIds;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final int getQueuePosition() {
        return this.queuePosition;
    }

    public final long getStartedAtMs() {
        return this.startedAtMs;
    }

    public final String getState() {
        return this.state;
    }

    public final String getStepElapsedMsJson() {
        return this.stepElapsedMsJson;
    }

    public final String getStepStatesJson() {
        return this.stepStatesJson;
    }

    public final long getUpdatedAtMs() {
        return this.updatedAtMs;
    }

    public int hashCode() {
        int iD = AbstractC2146s70.d(AbstractC2146s70.d(AbstractC0329Kq.b(this.currentStep, AbstractC2146s70.d(this.projectId.hashCode() * 31, 31, this.state), 31), 31, this.stepStatesJson), 31, this.stepElapsedMsJson);
        String str = this.failedCode;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.failedMessage;
        return Integer.hashCode(this.queuePosition) + LM.b(LM.b(AbstractC2146s70.d((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.failedRefIds), 31, this.startedAtMs), 31, this.updatedAtMs);
    }

    public String toString() {
        String str = this.projectId;
        String str2 = this.state;
        int i = this.currentStep;
        String str3 = this.stepStatesJson;
        String str4 = this.stepElapsedMsJson;
        String str5 = this.failedCode;
        String str6 = this.failedMessage;
        String str7 = this.failedRefIds;
        long j = this.startedAtMs;
        long j2 = this.updatedAtMs;
        int i2 = this.queuePosition;
        StringBuilder sbN = AbstractC2146s70.n("PipelineStateEntity(projectId=", str, ", state=", str2, ", currentStep=");
        AbstractC1324hb.x(sbN, i, ", stepStatesJson=", str3, ", stepElapsedMsJson=");
        J7.B(sbN, str4, ", failedCode=", str5, ", failedMessage=");
        J7.B(sbN, str6, ", failedRefIds=", str7, ", startedAtMs=");
        sbN.append(j);
        LM.A(sbN, ", updatedAtMs=", j2, ", queuePosition=");
        return J7.n(sbN, i2, ")");
    }

    public /* synthetic */ PipelineStateEntity(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, long j, long j2, int i2, int i3, AbstractC0949cl abstractC0949cl) {
        this(str, str2, i, str3, str4, str5, str6, str7, j, j2, (i3 & 1024) != 0 ? 0 : i2);
    }
}
