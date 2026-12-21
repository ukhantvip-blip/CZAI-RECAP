package com.recapai.app.data.local;

import a.AbstractC0155Dy;
import a.AbstractC0329Kq;
import a.AbstractC2146s70;
import a.J7;
import a.LM;
import com.recapai.app.ui.navigation.Routes;

/* JADX INFO: loaded from: classes.dex */
public final class RenderJobEntity {
    public static final int $stable = 0;
    private final int completedParts;
    private final String errorMessage;
    private final String outputPath;
    private final float progress;
    private final String projectId;
    private final String settingsJson;
    private final String srtPath;
    private final String stageLabel;
    private final String status;
    private final int totalParts;
    private final long updatedAt;

    public RenderJobEntity(String str, String str2, float f, String str3, int i, int i2, String str4, String str5, String str6, String str7, long j) {
        AbstractC0155Dy.u(str, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(str2, "status");
        AbstractC0155Dy.u(str3, "stageLabel");
        AbstractC0155Dy.u(str7, "settingsJson");
        this.projectId = str;
        this.status = str2;
        this.progress = f;
        this.stageLabel = str3;
        this.completedParts = i;
        this.totalParts = i2;
        this.outputPath = str4;
        this.srtPath = str5;
        this.errorMessage = str6;
        this.settingsJson = str7;
        this.updatedAt = j;
    }

    public final String component1() {
        return this.projectId;
    }

    public final String component10() {
        return this.settingsJson;
    }

    public final long component11() {
        return this.updatedAt;
    }

    public final String component2() {
        return this.status;
    }

    public final float component3() {
        return this.progress;
    }

    public final String component4() {
        return this.stageLabel;
    }

    public final int component5() {
        return this.completedParts;
    }

    public final int component6() {
        return this.totalParts;
    }

    public final String component7() {
        return this.outputPath;
    }

    public final String component8() {
        return this.srtPath;
    }

    public final String component9() {
        return this.errorMessage;
    }

    public final RenderJobEntity copy(String str, String str2, float f, String str3, int i, int i2, String str4, String str5, String str6, String str7, long j) {
        AbstractC0155Dy.u(str, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(str2, "status");
        AbstractC0155Dy.u(str3, "stageLabel");
        AbstractC0155Dy.u(str7, "settingsJson");
        return new RenderJobEntity(str, str2, f, str3, i, i2, str4, str5, str6, str7, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RenderJobEntity)) {
            return false;
        }
        RenderJobEntity renderJobEntity = (RenderJobEntity) obj;
        return AbstractC0155Dy.n(this.projectId, renderJobEntity.projectId) && AbstractC0155Dy.n(this.status, renderJobEntity.status) && Float.compare(this.progress, renderJobEntity.progress) == 0 && AbstractC0155Dy.n(this.stageLabel, renderJobEntity.stageLabel) && this.completedParts == renderJobEntity.completedParts && this.totalParts == renderJobEntity.totalParts && AbstractC0155Dy.n(this.outputPath, renderJobEntity.outputPath) && AbstractC0155Dy.n(this.srtPath, renderJobEntity.srtPath) && AbstractC0155Dy.n(this.errorMessage, renderJobEntity.errorMessage) && AbstractC0155Dy.n(this.settingsJson, renderJobEntity.settingsJson) && this.updatedAt == renderJobEntity.updatedAt;
    }

    public final int getCompletedParts() {
        return this.completedParts;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getOutputPath() {
        return this.outputPath;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final String getSettingsJson() {
        return this.settingsJson;
    }

    public final String getSrtPath() {
        return this.srtPath;
    }

    public final String getStageLabel() {
        return this.stageLabel;
    }

    public final String getStatus() {
        return this.status;
    }

    public final int getTotalParts() {
        return this.totalParts;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public int hashCode() {
        int iB = AbstractC0329Kq.b(this.totalParts, AbstractC0329Kq.b(this.completedParts, AbstractC2146s70.d(AbstractC0329Kq.a(this.progress, AbstractC2146s70.d(this.projectId.hashCode() * 31, 31, this.status), 31), 31, this.stageLabel), 31), 31);
        String str = this.outputPath;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.srtPath;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.errorMessage;
        return Long.hashCode(this.updatedAt) + AbstractC2146s70.d((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.settingsJson);
    }

    public String toString() {
        String str = this.projectId;
        String str2 = this.status;
        float f = this.progress;
        String str3 = this.stageLabel;
        int i = this.completedParts;
        int i2 = this.totalParts;
        String str4 = this.outputPath;
        String str5 = this.srtPath;
        String str6 = this.errorMessage;
        String str7 = this.settingsJson;
        long j = this.updatedAt;
        StringBuilder sbN = AbstractC2146s70.n("RenderJobEntity(projectId=", str, ", status=", str2, ", progress=");
        sbN.append(f);
        sbN.append(", stageLabel=");
        sbN.append(str3);
        sbN.append(", completedParts=");
        J7.z(sbN, i, ", totalParts=", i2, ", outputPath=");
        J7.B(sbN, str4, ", srtPath=", str5, ", errorMessage=");
        J7.B(sbN, str6, ", settingsJson=", str7, ", updatedAt=");
        return LM.j(j, ")", sbN);
    }
}
