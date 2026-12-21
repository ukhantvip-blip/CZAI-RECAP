package com.recapai.app.ui.components;

import a.AbstractC0155Dy;
import a.AbstractC2146s70;
import a.J7;
import a.LM;
import androidx.media3.extractor.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes2.dex */
public final class VoicePersona {
    public static final int $stable = 0;
    private final String edgeVoiceId;
    private final String gender;
    private final String id;
    private final boolean isNative;
    private final String personaName;

    public VoicePersona(String str, String str2, String str3, String str4, boolean z) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, "personaName");
        AbstractC0155Dy.u(str3, "gender");
        AbstractC0155Dy.u(str4, "edgeVoiceId");
        this.id = str;
        this.personaName = str2;
        this.gender = str3;
        this.edgeVoiceId = str4;
        this.isNative = z;
    }

    public static /* synthetic */ VoicePersona copy$default(VoicePersona voicePersona, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = voicePersona.id;
        }
        if ((i & 2) != 0) {
            str2 = voicePersona.personaName;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = voicePersona.gender;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = voicePersona.edgeVoiceId;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            z = voicePersona.isNative;
        }
        return voicePersona.copy(str, str5, str6, str7, z);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.personaName;
    }

    public final String component3() {
        return this.gender;
    }

    public final String component4() {
        return this.edgeVoiceId;
    }

    public final boolean component5() {
        return this.isNative;
    }

    public final VoicePersona copy(String str, String str2, String str3, String str4, boolean z) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, "personaName");
        AbstractC0155Dy.u(str3, "gender");
        AbstractC0155Dy.u(str4, "edgeVoiceId");
        return new VoicePersona(str, str2, str3, str4, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoicePersona)) {
            return false;
        }
        VoicePersona voicePersona = (VoicePersona) obj;
        return AbstractC0155Dy.n(this.id, voicePersona.id) && AbstractC0155Dy.n(this.personaName, voicePersona.personaName) && AbstractC0155Dy.n(this.gender, voicePersona.gender) && AbstractC0155Dy.n(this.edgeVoiceId, voicePersona.edgeVoiceId) && this.isNative == voicePersona.isNative;
    }

    public final String getEdgeVoiceId() {
        return this.edgeVoiceId;
    }

    public final String getGender() {
        return this.gender;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPersonaName() {
        return this.personaName;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isNative) + AbstractC2146s70.d(AbstractC2146s70.d(AbstractC2146s70.d(this.id.hashCode() * 31, 31, this.personaName), 31, this.gender), 31, this.edgeVoiceId);
    }

    public final boolean isNative() {
        return this.isNative;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.personaName;
        String str3 = this.gender;
        String str4 = this.edgeVoiceId;
        boolean z = this.isNative;
        StringBuilder sbN = AbstractC2146s70.n("VoicePersona(id=", str, ", personaName=", str2, ", gender=");
        J7.B(sbN, str3, ", edgeVoiceId=", str4, ", isNative=");
        return LM.r(sbN, z, ")");
    }
}
