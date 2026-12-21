package com.recapai.app.data.remote;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class GeminiGenerateRequest {
    public static final int $stable = 8;
    private final List<GeminiContent> contents;
    private final GeminiGenerationConfig generationConfig;

    public GeminiGenerateRequest(List<GeminiContent> list, GeminiGenerationConfig geminiGenerationConfig) {
        AbstractC0155Dy.u(list, "contents");
        this.contents = list;
        this.generationConfig = geminiGenerationConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GeminiGenerateRequest copy$default(GeminiGenerateRequest geminiGenerateRequest, List list, GeminiGenerationConfig geminiGenerationConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            list = geminiGenerateRequest.contents;
        }
        if ((i & 2) != 0) {
            geminiGenerationConfig = geminiGenerateRequest.generationConfig;
        }
        return geminiGenerateRequest.copy(list, geminiGenerationConfig);
    }

    public final List<GeminiContent> component1() {
        return this.contents;
    }

    public final GeminiGenerationConfig component2() {
        return this.generationConfig;
    }

    public final GeminiGenerateRequest copy(List<GeminiContent> list, GeminiGenerationConfig geminiGenerationConfig) {
        AbstractC0155Dy.u(list, "contents");
        return new GeminiGenerateRequest(list, geminiGenerationConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeminiGenerateRequest)) {
            return false;
        }
        GeminiGenerateRequest geminiGenerateRequest = (GeminiGenerateRequest) obj;
        return AbstractC0155Dy.n(this.contents, geminiGenerateRequest.contents) && AbstractC0155Dy.n(this.generationConfig, geminiGenerateRequest.generationConfig);
    }

    public final List<GeminiContent> getContents() {
        return this.contents;
    }

    public final GeminiGenerationConfig getGenerationConfig() {
        return this.generationConfig;
    }

    public int hashCode() {
        int iHashCode = this.contents.hashCode() * 31;
        GeminiGenerationConfig geminiGenerationConfig = this.generationConfig;
        return iHashCode + (geminiGenerationConfig == null ? 0 : geminiGenerationConfig.hashCode());
    }

    public String toString() {
        return "GeminiGenerateRequest(contents=" + this.contents + ", generationConfig=" + this.generationConfig + ")";
    }

    public /* synthetic */ GeminiGenerateRequest(List list, GeminiGenerationConfig geminiGenerationConfig, int i, AbstractC0949cl abstractC0949cl) {
        this(list, (i & 2) != 0 ? null : geminiGenerationConfig);
    }
}
