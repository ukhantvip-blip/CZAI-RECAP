package com.recapai.app.data.license;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import a.AbstractC2146s70;
import a.J7;
import a.LM;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.recapai.app.data.JobError;
import com.recapai.app.data.JobErrorProvider;
import com.recapai.app.data.JobErrorStage;
import com.recapai.app.ui.navigation.Routes;

/* JADX INFO: loaded from: classes.dex */
public final class QueuedJobEvent {
    public static final int $stable = 0;
    private final String appVersion;
    private final String deviceModel;
    private final long enqueuedAtMs;
    private final String errorCode;
    private final Integer errorHttp;
    private final String errorMessage;
    private final String errorProvider;
    private final String errorStage;
    private final String id;
    private final String jobId;
    private final long occurredAtMs;
    private final String projectId;
    private final Long startedAtMs;
    private final String step;
    private final String type;
    private final Double videoMinutes;

    public QueuedJobEvent(String str, String str2, String str3, String str4, String str5, Double d, String str6, String str7, String str8, Integer num, String str9, Long l, long j, long j2, String str10, String str11) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(str3, "step");
        AbstractC0155Dy.u(str4, "type");
        AbstractC0155Dy.u(str10, "appVersion");
        AbstractC0155Dy.u(str11, "deviceModel");
        this.id = str;
        this.projectId = str2;
        this.step = str3;
        this.type = str4;
        this.jobId = str5;
        this.videoMinutes = d;
        this.errorCode = str6;
        this.errorStage = str7;
        this.errorProvider = str8;
        this.errorHttp = num;
        this.errorMessage = str9;
        this.startedAtMs = l;
        this.occurredAtMs = j;
        this.enqueuedAtMs = j2;
        this.appVersion = str10;
        this.deviceModel = str11;
    }

    public final String component1() {
        return this.id;
    }

    public final Integer component10() {
        return this.errorHttp;
    }

    public final String component11() {
        return this.errorMessage;
    }

    public final Long component12() {
        return this.startedAtMs;
    }

    public final long component13() {
        return this.occurredAtMs;
    }

    public final long component14() {
        return this.enqueuedAtMs;
    }

    public final String component15() {
        return this.appVersion;
    }

    public final String component16() {
        return this.deviceModel;
    }

    public final String component2() {
        return this.projectId;
    }

    public final String component3() {
        return this.step;
    }

    public final String component4() {
        return this.type;
    }

    public final String component5() {
        return this.jobId;
    }

    public final Double component6() {
        return this.videoMinutes;
    }

    public final String component7() {
        return this.errorCode;
    }

    public final String component8() {
        return this.errorStage;
    }

    public final String component9() {
        return this.errorProvider;
    }

    public final QueuedJobEvent copy(String str, String str2, String str3, String str4, String str5, Double d, String str6, String str7, String str8, Integer num, String str9, Long l, long j, long j2, String str10, String str11) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(str3, "step");
        AbstractC0155Dy.u(str4, "type");
        AbstractC0155Dy.u(str10, "appVersion");
        AbstractC0155Dy.u(str11, "deviceModel");
        return new QueuedJobEvent(str, str2, str3, str4, str5, d, str6, str7, str8, num, str9, l, j, j2, str10, str11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueuedJobEvent)) {
            return false;
        }
        QueuedJobEvent queuedJobEvent = (QueuedJobEvent) obj;
        return AbstractC0155Dy.n(this.id, queuedJobEvent.id) && AbstractC0155Dy.n(this.projectId, queuedJobEvent.projectId) && AbstractC0155Dy.n(this.step, queuedJobEvent.step) && AbstractC0155Dy.n(this.type, queuedJobEvent.type) && AbstractC0155Dy.n(this.jobId, queuedJobEvent.jobId) && AbstractC0155Dy.n(this.videoMinutes, queuedJobEvent.videoMinutes) && AbstractC0155Dy.n(this.errorCode, queuedJobEvent.errorCode) && AbstractC0155Dy.n(this.errorStage, queuedJobEvent.errorStage) && AbstractC0155Dy.n(this.errorProvider, queuedJobEvent.errorProvider) && AbstractC0155Dy.n(this.errorHttp, queuedJobEvent.errorHttp) && AbstractC0155Dy.n(this.errorMessage, queuedJobEvent.errorMessage) && AbstractC0155Dy.n(this.startedAtMs, queuedJobEvent.startedAtMs) && this.occurredAtMs == queuedJobEvent.occurredAtMs && this.enqueuedAtMs == queuedJobEvent.enqueuedAtMs && AbstractC0155Dy.n(this.appVersion, queuedJobEvent.appVersion) && AbstractC0155Dy.n(this.deviceModel, queuedJobEvent.deviceModel);
    }

    public final JobError error() {
        String str;
        JobErrorStage jobErrorStage;
        JobErrorProvider jobErrorProvider = null;
        if (!AbstractC0155Dy.n(this.type, "failed") || (str = this.errorCode) == null) {
            return null;
        }
        JobErrorStage[] jobErrorStageArrValues = JobErrorStage.values();
        int length = jobErrorStageArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                jobErrorStage = null;
                break;
            }
            jobErrorStage = jobErrorStageArrValues[i];
            if (AbstractC0155Dy.n(jobErrorStage.getServerValue(), this.errorStage)) {
                break;
            }
            i++;
        }
        JobErrorStage jobErrorStage2 = jobErrorStage == null ? JobErrorStage.OTHER : jobErrorStage;
        for (JobErrorProvider jobErrorProvider2 : JobErrorProvider.values()) {
            if (AbstractC0155Dy.n(jobErrorProvider2.getServerValue(), this.errorProvider)) {
                jobErrorProvider = jobErrorProvider2;
                break;
            }
        }
        if (jobErrorProvider == null) {
            jobErrorProvider = JobErrorProvider.OTHER;
        }
        JobErrorProvider jobErrorProvider3 = jobErrorProvider;
        Integer num = this.errorHttp;
        String str2 = this.errorMessage;
        if (str2 == null) {
            str2 = "";
        }
        return new JobError(str, jobErrorStage2, jobErrorProvider3, num, str2);
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final long getEnqueuedAtMs() {
        return this.enqueuedAtMs;
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final Integer getErrorHttp() {
        return this.errorHttp;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getErrorProvider() {
        return this.errorProvider;
    }

    public final String getErrorStage() {
        return this.errorStage;
    }

    public final String getId() {
        return this.id;
    }

    public final String getJobId() {
        return this.jobId;
    }

    public final long getOccurredAtMs() {
        return this.occurredAtMs;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final Long getStartedAtMs() {
        return this.startedAtMs;
    }

    public final String getStep() {
        return this.step;
    }

    public final String getType() {
        return this.type;
    }

    public final Double getVideoMinutes() {
        return this.videoMinutes;
    }

    public int hashCode() {
        int iD = AbstractC2146s70.d(AbstractC2146s70.d(AbstractC2146s70.d(this.id.hashCode() * 31, 31, this.projectId), 31, this.step), 31, this.type);
        String str = this.jobId;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.videoMinutes;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        String str2 = this.errorCode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.errorStage;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.errorProvider;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.errorHttp;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.errorMessage;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l = this.startedAtMs;
        return this.deviceModel.hashCode() + AbstractC2146s70.d(LM.b(LM.b((iHashCode7 + (l != null ? l.hashCode() : 0)) * 31, 31, this.occurredAtMs), 31, this.enqueuedAtMs), 31, this.appVersion);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.projectId;
        String str3 = this.step;
        String str4 = this.type;
        String str5 = this.jobId;
        Double d = this.videoMinutes;
        String str6 = this.errorCode;
        String str7 = this.errorStage;
        String str8 = this.errorProvider;
        Integer num = this.errorHttp;
        String str9 = this.errorMessage;
        Long l = this.startedAtMs;
        long j = this.occurredAtMs;
        long j2 = this.enqueuedAtMs;
        String str10 = this.appVersion;
        String str11 = this.deviceModel;
        StringBuilder sbN = AbstractC2146s70.n("QueuedJobEvent(id=", str, ", projectId=", str2, ", step=");
        J7.B(sbN, str3, ", type=", str4, ", jobId=");
        sbN.append(str5);
        sbN.append(", videoMinutes=");
        sbN.append(d);
        sbN.append(", errorCode=");
        J7.B(sbN, str6, ", errorStage=", str7, ", errorProvider=");
        sbN.append(str8);
        sbN.append(", errorHttp=");
        sbN.append(num);
        sbN.append(", errorMessage=");
        sbN.append(str9);
        sbN.append(", startedAtMs=");
        sbN.append(l);
        sbN.append(", occurredAtMs=");
        sbN.append(j);
        LM.A(sbN, ", enqueuedAtMs=", j2, ", appVersion=");
        sbN.append(str10);
        sbN.append(", deviceModel=");
        sbN.append(str11);
        sbN.append(")");
        return sbN.toString();
    }

    public /* synthetic */ QueuedJobEvent(String str, String str2, String str3, String str4, String str5, Double d, String str6, String str7, String str8, Integer num, String str9, Long l, long j, long j2, String str10, String str11, int i, AbstractC0949cl abstractC0949cl) {
        this(str, str2, str3, str4, str5, d, str6, str7, str8, num, str9, (i & 2048) != 0 ? null : l, j, (i & 8192) != 0 ? 0L : j2, str10, str11);
    }
}
