package com.recapai.app.data.local;

import a.AbstractC0155Dy;
import a.AbstractC0329Kq;
import a.AbstractC0949cl;
import a.AbstractC2146s70;
import a.J7;
import a.LM;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.recapai.app.ui.navigation.Routes;

/* JADX INFO: loaded from: classes.dex */
public final class VoiceSegmentEntity {
    public static final int $stable = 0;
    private final String audioPath;
    private final long durationMs;
    private final String fingerprint;
    private final String id;
    private final String projectId;
    private final String translationId;
    private final String voice;

    public VoiceSegmentEntity(String str, String str2, String str3, String str4, long j, String str5, String str6) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(str3, "translationId");
        AbstractC0155Dy.u(str4, "audioPath");
        AbstractC0155Dy.u(str5, "fingerprint");
        AbstractC0155Dy.u(str6, "voice");
        this.id = str;
        this.projectId = str2;
        this.translationId = str3;
        this.audioPath = str4;
        this.durationMs = j;
        this.fingerprint = str5;
        this.voice = str6;
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.projectId;
    }

    public final String component3() {
        return this.translationId;
    }

    public final String component4() {
        return this.audioPath;
    }

    public final long component5() {
        return this.durationMs;
    }

    public final String component6() {
        return this.fingerprint;
    }

    public final String component7() {
        return this.voice;
    }

    public final VoiceSegmentEntity copy(String str, String str2, String str3, String str4, long j, String str5, String str6) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, Routes.ARG_PROJECT_ID);
        AbstractC0155Dy.u(str3, "translationId");
        AbstractC0155Dy.u(str4, "audioPath");
        AbstractC0155Dy.u(str5, "fingerprint");
        AbstractC0155Dy.u(str6, "voice");
        return new VoiceSegmentEntity(str, str2, str3, str4, j, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoiceSegmentEntity)) {
            return false;
        }
        VoiceSegmentEntity voiceSegmentEntity = (VoiceSegmentEntity) obj;
        return AbstractC0155Dy.n(this.id, voiceSegmentEntity.id) && AbstractC0155Dy.n(this.projectId, voiceSegmentEntity.projectId) && AbstractC0155Dy.n(this.translationId, voiceSegmentEntity.translationId) && AbstractC0155Dy.n(this.audioPath, voiceSegmentEntity.audioPath) && this.durationMs == voiceSegmentEntity.durationMs && AbstractC0155Dy.n(this.fingerprint, voiceSegmentEntity.fingerprint) && AbstractC0155Dy.n(this.voice, voiceSegmentEntity.voice);
    }

    public final String getAudioPath() {
        return this.audioPath;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final String getFingerprint() {
        return this.fingerprint;
    }

    public final String getId() {
        return this.id;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final String getTranslationId() {
        return this.translationId;
    }

    public final String getVoice() {
        return this.voice;
    }

    public int hashCode() {
        return this.voice.hashCode() + AbstractC2146s70.d(LM.b(AbstractC2146s70.d(AbstractC2146s70.d(AbstractC2146s70.d(this.id.hashCode() * 31, 31, this.projectId), 31, this.translationId), 31, this.audioPath), 31, this.durationMs), 31, this.fingerprint);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.projectId;
        String str3 = this.translationId;
        String str4 = this.audioPath;
        long j = this.durationMs;
        String str5 = this.fingerprint;
        String str6 = this.voice;
        StringBuilder sbN = AbstractC2146s70.n("VoiceSegmentEntity(id=", str, ", projectId=", str2, ", translationId=");
        J7.B(sbN, str3, ", audioPath=", str4, ", durationMs=");
        sbN.append(j);
        sbN.append(", fingerprint=");
        sbN.append(str5);
        return AbstractC0329Kq.i(sbN, ", voice=", str6, ")");
    }

    public /* synthetic */ VoiceSegmentEntity(String str, String str2, String str3, String str4, long j, String str5, String str6, int i, AbstractC0949cl abstractC0949cl) {
        this(str, str2, str3, str4, j, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? "" : str6);
    }
}
