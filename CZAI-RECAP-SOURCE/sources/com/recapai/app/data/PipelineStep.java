package com.recapai.app.data;

import a.AbstractC0155Dy;
import a.InterfaceC0172Ep;

/* JADX INFO: loaded from: classes.dex */
public enum PipelineStep {
    TRANSCRIPTION("Transcription"),
    TRANSLATION("Translation"),
    VOICEOVER("Voice Over"),
    RENDER("Render");

    private static final /* synthetic */ InterfaceC0172Ep $ENTRIES = AbstractC0155Dy.E(values());
    private final String displayName;

    PipelineStep(String str) {
        this.displayName = str;
    }

    public static InterfaceC0172Ep getEntries() {
        return $ENTRIES;
    }

    public final String getDisplayName() {
        return this.displayName;
    }
}
