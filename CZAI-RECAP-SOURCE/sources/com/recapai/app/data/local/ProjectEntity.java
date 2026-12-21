package com.recapai.app.data.local;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import a.AbstractC2146s70;
import a.J7;
import a.LM;
import androidx.media3.extractor.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes.dex */
public final class ProjectEntity {
    public static final int $stable = 0;
    private final boolean betterMode;
    private final long createdAt;
    private final long durationMs;
    private final String id;
    private final String name;
    private final String originalUri;
    private final String sourceLanguage;
    private final boolean subtitleMode;
    private final String transcriptionError;
    private final String transcriptionStatus;

    public ProjectEntity(String str, String str2, String str3, long j, long j2, String str4, String str5, String str6, boolean z, boolean z2) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, "name");
        AbstractC0155Dy.u(str3, "originalUri");
        AbstractC0155Dy.u(str4, "transcriptionStatus");
        this.id = str;
        this.name = str2;
        this.originalUri = str3;
        this.durationMs = j;
        this.createdAt = j2;
        this.transcriptionStatus = str4;
        this.transcriptionError = str5;
        this.sourceLanguage = str6;
        this.betterMode = z;
        this.subtitleMode = z2;
    }

    public final String component1() {
        return this.id;
    }

    public final boolean component10() {
        return this.subtitleMode;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.originalUri;
    }

    public final long component4() {
        return this.durationMs;
    }

    public final long component5() {
        return this.createdAt;
    }

    public final String component6() {
        return this.transcriptionStatus;
    }

    public final String component7() {
        return this.transcriptionError;
    }

    public final String component8() {
        return this.sourceLanguage;
    }

    public final boolean component9() {
        return this.betterMode;
    }

    public final ProjectEntity copy(String str, String str2, String str3, long j, long j2, String str4, String str5, String str6, boolean z, boolean z2) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, "name");
        AbstractC0155Dy.u(str3, "originalUri");
        AbstractC0155Dy.u(str4, "transcriptionStatus");
        return new ProjectEntity(str, str2, str3, j, j2, str4, str5, str6, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProjectEntity)) {
            return false;
        }
        ProjectEntity projectEntity = (ProjectEntity) obj;
        return AbstractC0155Dy.n(this.id, projectEntity.id) && AbstractC0155Dy.n(this.name, projectEntity.name) && AbstractC0155Dy.n(this.originalUri, projectEntity.originalUri) && this.durationMs == projectEntity.durationMs && this.createdAt == projectEntity.createdAt && AbstractC0155Dy.n(this.transcriptionStatus, projectEntity.transcriptionStatus) && AbstractC0155Dy.n(this.transcriptionError, projectEntity.transcriptionError) && AbstractC0155Dy.n(this.sourceLanguage, projectEntity.sourceLanguage) && this.betterMode == projectEntity.betterMode && this.subtitleMode == projectEntity.subtitleMode;
    }

    public final boolean getBetterMode() {
        return this.betterMode;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOriginalUri() {
        return this.originalUri;
    }

    public final String getSourceLanguage() {
        return this.sourceLanguage;
    }

    public final boolean getSubtitleMode() {
        return this.subtitleMode;
    }

    public final String getTranscriptionError() {
        return this.transcriptionError;
    }

    public final String getTranscriptionStatus() {
        return this.transcriptionStatus;
    }

    public int hashCode() {
        int iD = AbstractC2146s70.d(LM.b(LM.b(AbstractC2146s70.d(AbstractC2146s70.d(this.id.hashCode() * 31, 31, this.name), 31, this.originalUri), 31, this.durationMs), 31, this.createdAt), 31, this.transcriptionStatus);
        String str = this.transcriptionError;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sourceLanguage;
        return Boolean.hashCode(this.subtitleMode) + AbstractC2146s70.e((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.betterMode);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.originalUri;
        long j = this.durationMs;
        long j2 = this.createdAt;
        String str4 = this.transcriptionStatus;
        String str5 = this.transcriptionError;
        String str6 = this.sourceLanguage;
        boolean z = this.betterMode;
        boolean z2 = this.subtitleMode;
        StringBuilder sbN = AbstractC2146s70.n("ProjectEntity(id=", str, ", name=", str2, ", originalUri=");
        sbN.append(str3);
        sbN.append(", durationMs=");
        sbN.append(j);
        LM.A(sbN, ", createdAt=", j2, ", transcriptionStatus=");
        J7.B(sbN, str4, ", transcriptionError=", str5, ", sourceLanguage=");
        sbN.append(str6);
        sbN.append(", betterMode=");
        sbN.append(z);
        sbN.append(", subtitleMode=");
        return LM.r(sbN, z2, ")");
    }

    public /* synthetic */ ProjectEntity(String str, String str2, String str3, long j, long j2, String str4, String str5, String str6, boolean z, boolean z2, int i, AbstractC0949cl abstractC0949cl) {
        this(str, str2, str3, j, j2, (i & 32) != 0 ? "WAITING" : str4, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? false : z, (i & 512) != 0 ? false : z2);
    }
}
