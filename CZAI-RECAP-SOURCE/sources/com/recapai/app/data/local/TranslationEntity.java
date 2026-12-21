package com.recapai.app.data.local;

import a.AbstractC0155Dy;
import a.AbstractC2146s70;
import a.J7;
import a.LM;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.recapai.app.ui.navigation.Routes;

/* JADX INFO: loaded from: classes.dex */
public final class TranslationEntity {
    public static final int $stable = 0;
    private final long createdAt;
    private final long endMs;
    private final String id;
    private final String model;
    private final String projectId;
    private final String segmentId;
    private final long startMs;
    private final String targetLanguage;
    private final String text;

    public TranslationEntity(String str, String str2, String str3, String str4, String str5, long j, long j2, String str6, long j3) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, "segmentId");
        AbstractC0155Dy.u(str3, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(str4, "targetLanguage");
        AbstractC0155Dy.u(str5, "text");
        AbstractC0155Dy.u(str6, "model");
        this.id = str;
        this.segmentId = str2;
        this.projectId = str3;
        this.targetLanguage = str4;
        this.text = str5;
        this.startMs = j;
        this.endMs = j2;
        this.model = str6;
        this.createdAt = j3;
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.segmentId;
    }

    public final String component3() {
        return this.projectId;
    }

    public final String component4() {
        return this.targetLanguage;
    }

    public final String component5() {
        return this.text;
    }

    public final long component6() {
        return this.startMs;
    }

    public final long component7() {
        return this.endMs;
    }

    public final String component8() {
        return this.model;
    }

    public final long component9() {
        return this.createdAt;
    }

    public final TranslationEntity copy(String str, String str2, String str3, String str4, String str5, long j, long j2, String str6, long j3) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, "segmentId");
        AbstractC0155Dy.u(str3, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(str4, "targetLanguage");
        AbstractC0155Dy.u(str5, "text");
        AbstractC0155Dy.u(str6, "model");
        return new TranslationEntity(str, str2, str3, str4, str5, j, j2, str6, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TranslationEntity)) {
            return false;
        }
        TranslationEntity translationEntity = (TranslationEntity) obj;
        return AbstractC0155Dy.n(this.id, translationEntity.id) && AbstractC0155Dy.n(this.segmentId, translationEntity.segmentId) && AbstractC0155Dy.n(this.projectId, translationEntity.projectId) && AbstractC0155Dy.n(this.targetLanguage, translationEntity.targetLanguage) && AbstractC0155Dy.n(this.text, translationEntity.text) && this.startMs == translationEntity.startMs && this.endMs == translationEntity.endMs && AbstractC0155Dy.n(this.model, translationEntity.model) && this.createdAt == translationEntity.createdAt;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final long getEndMs() {
        return this.endMs;
    }

    public final String getId() {
        return this.id;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final String getSegmentId() {
        return this.segmentId;
    }

    public final long getStartMs() {
        return this.startMs;
    }

    public final String getTargetLanguage() {
        return this.targetLanguage;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return Long.hashCode(this.createdAt) + AbstractC2146s70.d(LM.b(LM.b(AbstractC2146s70.d(AbstractC2146s70.d(AbstractC2146s70.d(AbstractC2146s70.d(this.id.hashCode() * 31, 31, this.segmentId), 31, this.projectId), 31, this.targetLanguage), 31, this.text), 31, this.startMs), 31, this.endMs), 31, this.model);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.segmentId;
        String str3 = this.projectId;
        String str4 = this.targetLanguage;
        String str5 = this.text;
        long j = this.startMs;
        long j2 = this.endMs;
        String str6 = this.model;
        long j3 = this.createdAt;
        StringBuilder sbN = AbstractC2146s70.n("TranslationEntity(id=", str, ", segmentId=", str2, ", projectId=");
        J7.B(sbN, str3, ", targetLanguage=", str4, ", text=");
        sbN.append(str5);
        sbN.append(", startMs=");
        sbN.append(j);
        LM.A(sbN, ", endMs=", j2, ", model=");
        sbN.append(str6);
        sbN.append(", createdAt=");
        sbN.append(j3);
        sbN.append(")");
        return sbN.toString();
    }
}
