package com.recapai.app.data.local;

import a.AbstractC0155Dy;
import a.AbstractC0329Kq;
import a.AbstractC0949cl;
import a.AbstractC2146s70;
import a.J7;
import a.LM;
import com.recapai.app.ui.navigation.Routes;

/* JADX INFO: loaded from: classes.dex */
public final class VoiceoverJobEntity {
    public static final int $stable = 0;
    private final int completedSegments;
    private final String edgeVoiceId;
    private final String errorMessage;
    private final String failedSegmentIds;
    private final String masterAudioPath;
    private final String personaName;
    private final float progress;
    private final String projectId;
    private final float speed;
    private final String stageLabel;
    private final String status;
    private final int totalSegments;
    private final long updatedAt;
    private final String voiceId;

    public VoiceoverJobEntity(String str, String str2, String str3, String str4, float f, String str5, float f2, String str6, int i, int i2, String str7, String str8, long j, String str9) {
        AbstractC0155Dy.u(str, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(str2, "voiceId");
        AbstractC0155Dy.u(str3, "personaName");
        AbstractC0155Dy.u(str4, "edgeVoiceId");
        AbstractC0155Dy.u(str5, "status");
        AbstractC0155Dy.u(str6, "stageLabel");
        AbstractC0155Dy.u(str9, "failedSegmentIds");
        this.projectId = str;
        this.voiceId = str2;
        this.personaName = str3;
        this.edgeVoiceId = str4;
        this.speed = f;
        this.status = str5;
        this.progress = f2;
        this.stageLabel = str6;
        this.completedSegments = i;
        this.totalSegments = i2;
        this.errorMessage = str7;
        this.masterAudioPath = str8;
        this.updatedAt = j;
        this.failedSegmentIds = str9;
    }

    public final String component1() {
        return this.projectId;
    }

    public final int component10() {
        return this.totalSegments;
    }

    public final String component11() {
        return this.errorMessage;
    }

    public final String component12() {
        return this.masterAudioPath;
    }

    public final long component13() {
        return this.updatedAt;
    }

    public final String component14() {
        return this.failedSegmentIds;
    }

    public final String component2() {
        return this.voiceId;
    }

    public final String component3() {
        return this.personaName;
    }

    public final String component4() {
        return this.edgeVoiceId;
    }

    public final float component5() {
        return this.speed;
    }

    public final String component6() {
        return this.status;
    }

    public final float component7() {
        return this.progress;
    }

    public final String component8() {
        return this.stageLabel;
    }

    public final int component9() {
        return this.completedSegments;
    }

    public final VoiceoverJobEntity copy(String str, String str2, String str3, String str4, float f, String str5, float f2, String str6, int i, int i2, String str7, String str8, long j, String str9) {
        AbstractC0155Dy.u(str, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(str2, "voiceId");
        AbstractC0155Dy.u(str3, "personaName");
        AbstractC0155Dy.u(str4, "edgeVoiceId");
        AbstractC0155Dy.u(str5, "status");
        AbstractC0155Dy.u(str6, "stageLabel");
        AbstractC0155Dy.u(str9, "failedSegmentIds");
        return new VoiceoverJobEntity(str, str2, str3, str4, f, str5, f2, str6, i, i2, str7, str8, j, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoiceoverJobEntity)) {
            return false;
        }
        VoiceoverJobEntity voiceoverJobEntity = (VoiceoverJobEntity) obj;
        return AbstractC0155Dy.n(this.projectId, voiceoverJobEntity.projectId) && AbstractC0155Dy.n(this.voiceId, voiceoverJobEntity.voiceId) && AbstractC0155Dy.n(this.personaName, voiceoverJobEntity.personaName) && AbstractC0155Dy.n(this.edgeVoiceId, voiceoverJobEntity.edgeVoiceId) && Float.compare(this.speed, voiceoverJobEntity.speed) == 0 && AbstractC0155Dy.n(this.status, voiceoverJobEntity.status) && Float.compare(this.progress, voiceoverJobEntity.progress) == 0 && AbstractC0155Dy.n(this.stageLabel, voiceoverJobEntity.stageLabel) && this.completedSegments == voiceoverJobEntity.completedSegments && this.totalSegments == voiceoverJobEntity.totalSegments && AbstractC0155Dy.n(this.errorMessage, voiceoverJobEntity.errorMessage) && AbstractC0155Dy.n(this.masterAudioPath, voiceoverJobEntity.masterAudioPath) && this.updatedAt == voiceoverJobEntity.updatedAt && AbstractC0155Dy.n(this.failedSegmentIds, voiceoverJobEntity.failedSegmentIds);
    }

    public final int getCompletedSegments() {
        return this.completedSegments;
    }

    public final String getEdgeVoiceId() {
        return this.edgeVoiceId;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getFailedSegmentIds() {
        return this.failedSegmentIds;
    }

    public final String getMasterAudioPath() {
        return this.masterAudioPath;
    }

    public final String getPersonaName() {
        return this.personaName;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public final String getStageLabel() {
        return this.stageLabel;
    }

    public final String getStatus() {
        return this.status;
    }

    public final int getTotalSegments() {
        return this.totalSegments;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final String getVoiceId() {
        return this.voiceId;
    }

    public int hashCode() {
        int iB = AbstractC0329Kq.b(this.totalSegments, AbstractC0329Kq.b(this.completedSegments, AbstractC2146s70.d(AbstractC0329Kq.a(this.progress, AbstractC2146s70.d(AbstractC0329Kq.a(this.speed, AbstractC2146s70.d(AbstractC2146s70.d(AbstractC2146s70.d(this.projectId.hashCode() * 31, 31, this.voiceId), 31, this.personaName), 31, this.edgeVoiceId), 31), 31, this.status), 31), 31, this.stageLabel), 31), 31);
        String str = this.errorMessage;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.masterAudioPath;
        return this.failedSegmentIds.hashCode() + LM.b((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.updatedAt);
    }

    public String toString() {
        String str = this.projectId;
        String str2 = this.voiceId;
        String str3 = this.personaName;
        String str4 = this.edgeVoiceId;
        float f = this.speed;
        String str5 = this.status;
        float f2 = this.progress;
        String str6 = this.stageLabel;
        int i = this.completedSegments;
        int i2 = this.totalSegments;
        String str7 = this.errorMessage;
        String str8 = this.masterAudioPath;
        long j = this.updatedAt;
        String str9 = this.failedSegmentIds;
        StringBuilder sbN = AbstractC2146s70.n("VoiceoverJobEntity(projectId=", str, ", voiceId=", str2, ", personaName=");
        J7.B(sbN, str3, ", edgeVoiceId=", str4, ", speed=");
        sbN.append(f);
        sbN.append(", status=");
        sbN.append(str5);
        sbN.append(", progress=");
        sbN.append(f2);
        sbN.append(", stageLabel=");
        sbN.append(str6);
        sbN.append(", completedSegments=");
        J7.z(sbN, i, ", totalSegments=", i2, ", errorMessage=");
        J7.B(sbN, str7, ", masterAudioPath=", str8, ", updatedAt=");
        sbN.append(j);
        sbN.append(", failedSegmentIds=");
        sbN.append(str9);
        sbN.append(")");
        return sbN.toString();
    }

    public /* synthetic */ VoiceoverJobEntity(String str, String str2, String str3, String str4, float f, String str5, float f2, String str6, int i, int i2, String str7, String str8, long j, String str9, int i3, AbstractC0949cl abstractC0949cl) {
        this(str, str2, str3, str4, f, str5, f2, str6, i, i2, str7, str8, j, (i3 & 8192) != 0 ? "" : str9);
    }
}
