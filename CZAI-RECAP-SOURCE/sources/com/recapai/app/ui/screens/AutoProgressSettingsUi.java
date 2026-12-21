package com.recapai.app.ui.screens;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import a.AbstractC2146s70;
import com.recapai.app.ui.navigation.Routes;

/* JADX INFO: loaded from: classes2.dex */
public final class AutoProgressSettingsUi {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private static final AutoProgressSettingsUi sample = AutoProgressViewModelKt.settingsCardUi(AutoProgressUiStateKt.getSampleVoiceLine(), Float.valueOf(1.25f), "9:16 · 1080p", false, false, (96 & 32) != 0 ? false : false, (96 & 64) != 0 ? false : false);
    private final boolean keepOriginalOn;
    private final boolean musicOn;
    private final boolean pauseBetweenLinesOn;
    private final String render;
    private final boolean subtitlesOn;
    private final String voice;

    public static final class Companion {
        private Companion() {
        }

        public final AutoProgressSettingsUi getSample() {
            return AutoProgressSettingsUi.sample;
        }

        public /* synthetic */ Companion(AbstractC0949cl abstractC0949cl) {
            this();
        }
    }

    public AutoProgressSettingsUi(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        AbstractC0155Dy.u(str, "voice");
        AbstractC0155Dy.u(str2, Routes.RENDER);
        this.voice = str;
        this.render = str2;
        this.subtitlesOn = z;
        this.musicOn = z2;
        this.keepOriginalOn = z3;
        this.pauseBetweenLinesOn = z4;
    }

    public static /* synthetic */ AutoProgressSettingsUi copy$default(AutoProgressSettingsUi autoProgressSettingsUi, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = autoProgressSettingsUi.voice;
        }
        if ((i & 2) != 0) {
            str2 = autoProgressSettingsUi.render;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            z = autoProgressSettingsUi.subtitlesOn;
        }
        boolean z5 = z;
        if ((i & 8) != 0) {
            z2 = autoProgressSettingsUi.musicOn;
        }
        boolean z6 = z2;
        if ((i & 16) != 0) {
            z3 = autoProgressSettingsUi.keepOriginalOn;
        }
        boolean z7 = z3;
        if ((i & 32) != 0) {
            z4 = autoProgressSettingsUi.pauseBetweenLinesOn;
        }
        return autoProgressSettingsUi.copy(str, str3, z5, z6, z7, z4);
    }

    public final String component1() {
        return this.voice;
    }

    public final String component2() {
        return this.render;
    }

    public final boolean component3() {
        return this.subtitlesOn;
    }

    public final boolean component4() {
        return this.musicOn;
    }

    public final boolean component5() {
        return this.keepOriginalOn;
    }

    public final boolean component6() {
        return this.pauseBetweenLinesOn;
    }

    public final AutoProgressSettingsUi copy(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        AbstractC0155Dy.u(str, "voice");
        AbstractC0155Dy.u(str2, Routes.RENDER);
        return new AutoProgressSettingsUi(str, str2, z, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AutoProgressSettingsUi)) {
            return false;
        }
        AutoProgressSettingsUi autoProgressSettingsUi = (AutoProgressSettingsUi) obj;
        return AbstractC0155Dy.n(this.voice, autoProgressSettingsUi.voice) && AbstractC0155Dy.n(this.render, autoProgressSettingsUi.render) && this.subtitlesOn == autoProgressSettingsUi.subtitlesOn && this.musicOn == autoProgressSettingsUi.musicOn && this.keepOriginalOn == autoProgressSettingsUi.keepOriginalOn && this.pauseBetweenLinesOn == autoProgressSettingsUi.pauseBetweenLinesOn;
    }

    public final boolean getKeepOriginalOn() {
        return this.keepOriginalOn;
    }

    public final boolean getMusicOn() {
        return this.musicOn;
    }

    public final boolean getPauseBetweenLinesOn() {
        return this.pauseBetweenLinesOn;
    }

    public final String getRender() {
        return this.render;
    }

    public final boolean getSubtitlesOn() {
        return this.subtitlesOn;
    }

    public final String getVoice() {
        return this.voice;
    }

    public int hashCode() {
        return Boolean.hashCode(this.pauseBetweenLinesOn) + AbstractC2146s70.e(AbstractC2146s70.e(AbstractC2146s70.e(AbstractC2146s70.d(this.voice.hashCode() * 31, 31, this.render), 31, this.subtitlesOn), 31, this.musicOn), 31, this.keepOriginalOn);
    }

    public String toString() {
        String str = this.voice;
        String str2 = this.render;
        boolean z = this.subtitlesOn;
        boolean z2 = this.musicOn;
        boolean z3 = this.keepOriginalOn;
        boolean z4 = this.pauseBetweenLinesOn;
        StringBuilder sbN = AbstractC2146s70.n("AutoProgressSettingsUi(voice=", str, ", render=", str2, ", subtitlesOn=");
        sbN.append(z);
        sbN.append(", musicOn=");
        sbN.append(z2);
        sbN.append(", keepOriginalOn=");
        sbN.append(z3);
        sbN.append(", pauseBetweenLinesOn=");
        sbN.append(z4);
        sbN.append(")");
        return sbN.toString();
    }

    public /* synthetic */ AutoProgressSettingsUi(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, int i, AbstractC0949cl abstractC0949cl) {
        this(str, str2, z, z2, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? false : z4);
    }
}
