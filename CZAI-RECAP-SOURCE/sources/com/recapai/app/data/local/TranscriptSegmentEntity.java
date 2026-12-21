package com.recapai.app.data.local;

import a.AbstractC0155Dy;
import a.AbstractC2146s70;
import a.LM;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.recapai.app.ui.navigation.Routes;

/* JADX INFO: loaded from: classes.dex */
public final class TranscriptSegmentEntity {
    public static final int $stable = 0;
    private final double confidence;
    private final long endMs;
    private final String id;
    private final String projectId;
    private final long startMs;
    private final String text;

    public TranscriptSegmentEntity(String str, String str2, String str3, long j, long j2, double d) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(str3, "text");
        this.id = str;
        this.projectId = str2;
        this.text = str3;
        this.startMs = j;
        this.endMs = j2;
        this.confidence = d;
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.projectId;
    }

    public final String component3() {
        return this.text;
    }

    public final long component4() {
        return this.startMs;
    }

    public final long component5() {
        return this.endMs;
    }

    public final double component6() {
        return this.confidence;
    }

    public final TranscriptSegmentEntity copy(String str, String str2, String str3, long j, long j2, double d) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(str3, "text");
        return new TranscriptSegmentEntity(str, str2, str3, j, j2, d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TranscriptSegmentEntity)) {
            return false;
        }
        TranscriptSegmentEntity transcriptSegmentEntity = (TranscriptSegmentEntity) obj;
        return AbstractC0155Dy.n(this.id, transcriptSegmentEntity.id) && AbstractC0155Dy.n(this.projectId, transcriptSegmentEntity.projectId) && AbstractC0155Dy.n(this.text, transcriptSegmentEntity.text) && this.startMs == transcriptSegmentEntity.startMs && this.endMs == transcriptSegmentEntity.endMs && Double.compare(this.confidence, transcriptSegmentEntity.confidence) == 0;
    }

    public final double getConfidence() {
        return this.confidence;
    }

    public final long getEndMs() {
        return this.endMs;
    }

    public final String getId() {
        return this.id;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final long getStartMs() {
        return this.startMs;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return Double.hashCode(this.confidence) + LM.b(LM.b(AbstractC2146s70.d(AbstractC2146s70.d(this.id.hashCode() * 31, 31, this.projectId), 31, this.text), 31, this.startMs), 31, this.endMs);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.projectId;
        String str3 = this.text;
        long j = this.startMs;
        long j2 = this.endMs;
        double d = this.confidence;
        StringBuilder sbN = AbstractC2146s70.n("TranscriptSegmentEntity(id=", str, ", projectId=", str2, ", text=");
        sbN.append(str3);
        sbN.append(", startMs=");
        sbN.append(j);
        LM.A(sbN, ", endMs=", j2, ", confidence=");
        sbN.append(d);
        sbN.append(")");
        return sbN.toString();
    }
}
