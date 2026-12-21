package com.recapai.app.ui.screens;

import a.AbstractC0155Dy;
import a.AbstractC0329Kq;
import a.AbstractC0949cl;
import a.AbstractC2146s70;
import a.C1186fp;
import a.J7;
import a.LM;
import com.recapai.app.ui.navigation.Routes;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class AutoProgressListItem {
    public static final int $stable = 8;
    private final Integer currentStep;
    private final String detailLine;
    private final String doneLine;
    private final Integer failedStep;
    private final AutoProgressListGroup group;
    private final String originalUri;
    private final int percent;
    private final String projectId;
    private final String projectName;
    private final String statusLine;
    private final List<Float> stepFractions;
    private final Integer timeLeftMin;
    private final long updatedAtMs;
    private final String videoDuration;

    public AutoProgressListItem(String str, String str2, String str3, String str4, AutoProgressListGroup autoProgressListGroup, String str5, int i, Integer num, String str6, long j, Integer num2, Integer num3, List<Float> list, String str7) {
        AbstractC0155Dy.u(str, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(str2, "projectName");
        AbstractC0155Dy.u(str3, "originalUri");
        AbstractC0155Dy.u(str4, "videoDuration");
        AbstractC0155Dy.u(autoProgressListGroup, "group");
        AbstractC0155Dy.u(str5, "statusLine");
        AbstractC0155Dy.u(list, "stepFractions");
        this.projectId = str;
        this.projectName = str2;
        this.originalUri = str3;
        this.videoDuration = str4;
        this.group = autoProgressListGroup;
        this.statusLine = str5;
        this.percent = i;
        this.timeLeftMin = num;
        this.detailLine = str6;
        this.updatedAtMs = j;
        this.currentStep = num2;
        this.failedStep = num3;
        this.stepFractions = list;
        this.doneLine = str7;
    }

    public final String component1() {
        return this.projectId;
    }

    public final long component10() {
        return this.updatedAtMs;
    }

    public final Integer component11() {
        return this.currentStep;
    }

    public final Integer component12() {
        return this.failedStep;
    }

    public final List<Float> component13() {
        return this.stepFractions;
    }

    public final String component14() {
        return this.doneLine;
    }

    public final String component2() {
        return this.projectName;
    }

    public final String component3() {
        return this.originalUri;
    }

    public final String component4() {
        return this.videoDuration;
    }

    public final AutoProgressListGroup component5() {
        return this.group;
    }

    public final String component6() {
        return this.statusLine;
    }

    public final int component7() {
        return this.percent;
    }

    public final Integer component8() {
        return this.timeLeftMin;
    }

    public final String component9() {
        return this.detailLine;
    }

    public final AutoProgressListItem copy(String str, String str2, String str3, String str4, AutoProgressListGroup autoProgressListGroup, String str5, int i, Integer num, String str6, long j, Integer num2, Integer num3, List<Float> list, String str7) {
        AbstractC0155Dy.u(str, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(str2, "projectName");
        AbstractC0155Dy.u(str3, "originalUri");
        AbstractC0155Dy.u(str4, "videoDuration");
        AbstractC0155Dy.u(autoProgressListGroup, "group");
        AbstractC0155Dy.u(str5, "statusLine");
        AbstractC0155Dy.u(list, "stepFractions");
        return new AutoProgressListItem(str, str2, str3, str4, autoProgressListGroup, str5, i, num, str6, j, num2, num3, list, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AutoProgressListItem)) {
            return false;
        }
        AutoProgressListItem autoProgressListItem = (AutoProgressListItem) obj;
        return AbstractC0155Dy.n(this.projectId, autoProgressListItem.projectId) && AbstractC0155Dy.n(this.projectName, autoProgressListItem.projectName) && AbstractC0155Dy.n(this.originalUri, autoProgressListItem.originalUri) && AbstractC0155Dy.n(this.videoDuration, autoProgressListItem.videoDuration) && this.group == autoProgressListItem.group && AbstractC0155Dy.n(this.statusLine, autoProgressListItem.statusLine) && this.percent == autoProgressListItem.percent && AbstractC0155Dy.n(this.timeLeftMin, autoProgressListItem.timeLeftMin) && AbstractC0155Dy.n(this.detailLine, autoProgressListItem.detailLine) && this.updatedAtMs == autoProgressListItem.updatedAtMs && AbstractC0155Dy.n(this.currentStep, autoProgressListItem.currentStep) && AbstractC0155Dy.n(this.failedStep, autoProgressListItem.failedStep) && AbstractC0155Dy.n(this.stepFractions, autoProgressListItem.stepFractions) && AbstractC0155Dy.n(this.doneLine, autoProgressListItem.doneLine);
    }

    public final Integer getCurrentStep() {
        return this.currentStep;
    }

    public final String getDetailLine() {
        return this.detailLine;
    }

    public final String getDoneLine() {
        return this.doneLine;
    }

    public final Integer getFailedStep() {
        return this.failedStep;
    }

    public final AutoProgressListGroup getGroup() {
        return this.group;
    }

    public final String getOriginalUri() {
        return this.originalUri;
    }

    public final int getPercent() {
        return this.percent;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final String getProjectName() {
        return this.projectName;
    }

    public final String getStatusLine() {
        return this.statusLine;
    }

    public final List<Float> getStepFractions() {
        return this.stepFractions;
    }

    public final Integer getTimeLeftMin() {
        return this.timeLeftMin;
    }

    public final long getUpdatedAtMs() {
        return this.updatedAtMs;
    }

    public final String getVideoDuration() {
        return this.videoDuration;
    }

    public int hashCode() {
        int iB = AbstractC0329Kq.b(this.percent, AbstractC2146s70.d((this.group.hashCode() + AbstractC2146s70.d(AbstractC2146s70.d(AbstractC2146s70.d(this.projectId.hashCode() * 31, 31, this.projectName), 31, this.originalUri), 31, this.videoDuration)) * 31, 31, this.statusLine), 31);
        Integer num = this.timeLeftMin;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.detailLine;
        int iB2 = LM.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.updatedAtMs);
        Integer num2 = this.currentStep;
        int iHashCode2 = (iB2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.failedStep;
        int iC = LM.c(this.stepFractions, (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31, 31);
        String str2 = this.doneLine;
        return iC + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.projectId;
        String str2 = this.projectName;
        String str3 = this.originalUri;
        String str4 = this.videoDuration;
        AutoProgressListGroup autoProgressListGroup = this.group;
        String str5 = this.statusLine;
        int i = this.percent;
        Integer num = this.timeLeftMin;
        String str6 = this.detailLine;
        long j = this.updatedAtMs;
        Integer num2 = this.currentStep;
        Integer num3 = this.failedStep;
        List<Float> list = this.stepFractions;
        String str7 = this.doneLine;
        StringBuilder sbN = AbstractC2146s70.n("AutoProgressListItem(projectId=", str, ", projectName=", str2, ", originalUri=");
        J7.B(sbN, str3, ", videoDuration=", str4, ", group=");
        sbN.append(autoProgressListGroup);
        sbN.append(", statusLine=");
        sbN.append(str5);
        sbN.append(", percent=");
        sbN.append(i);
        sbN.append(", timeLeftMin=");
        sbN.append(num);
        sbN.append(", detailLine=");
        sbN.append(str6);
        sbN.append(", updatedAtMs=");
        sbN.append(j);
        sbN.append(", currentStep=");
        sbN.append(num2);
        sbN.append(", failedStep=");
        sbN.append(num3);
        sbN.append(", stepFractions=");
        sbN.append(list);
        sbN.append(", doneLine=");
        sbN.append(str7);
        sbN.append(")");
        return sbN.toString();
    }

    public /* synthetic */ AutoProgressListItem(String str, String str2, String str3, String str4, AutoProgressListGroup autoProgressListGroup, String str5, int i, Integer num, String str6, long j, Integer num2, Integer num3, List list, String str7, int i2, AbstractC0949cl abstractC0949cl) {
        this(str, str2, str3, str4, autoProgressListGroup, str5, i, num, str6, j, (i2 & 1024) != 0 ? null : num2, (i2 & 2048) != 0 ? null : num3, (i2 & 4096) != 0 ? C1186fp.f1835a : list, (i2 & 8192) != 0 ? null : str7);
    }
}
