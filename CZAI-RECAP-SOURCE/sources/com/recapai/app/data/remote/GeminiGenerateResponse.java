package com.recapai.app.data.remote;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class GeminiGenerateResponse {
    public static final int $stable = 8;
    private final List<GeminiCandidate> candidates;
    private final GeminiUsageMetadata usageMetadata;

    public GeminiGenerateResponse(List<GeminiCandidate> list, GeminiUsageMetadata geminiUsageMetadata) {
        this.candidates = list;
        this.usageMetadata = geminiUsageMetadata;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GeminiGenerateResponse copy$default(GeminiGenerateResponse geminiGenerateResponse, List list, GeminiUsageMetadata geminiUsageMetadata, int i, Object obj) {
        if ((i & 1) != 0) {
            list = geminiGenerateResponse.candidates;
        }
        if ((i & 2) != 0) {
            geminiUsageMetadata = geminiGenerateResponse.usageMetadata;
        }
        return geminiGenerateResponse.copy(list, geminiUsageMetadata);
    }

    public final List<GeminiCandidate> component1() {
        return this.candidates;
    }

    public final GeminiUsageMetadata component2() {
        return this.usageMetadata;
    }

    public final GeminiGenerateResponse copy(List<GeminiCandidate> list, GeminiUsageMetadata geminiUsageMetadata) {
        return new GeminiGenerateResponse(list, geminiUsageMetadata);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeminiGenerateResponse)) {
            return false;
        }
        GeminiGenerateResponse geminiGenerateResponse = (GeminiGenerateResponse) obj;
        return AbstractC0155Dy.n(this.candidates, geminiGenerateResponse.candidates) && AbstractC0155Dy.n(this.usageMetadata, geminiGenerateResponse.usageMetadata);
    }

    public final List<GeminiCandidate> getCandidates() {
        return this.candidates;
    }

    public final GeminiUsageMetadata getUsageMetadata() {
        return this.usageMetadata;
    }

    public int hashCode() {
        List<GeminiCandidate> list = this.candidates;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        GeminiUsageMetadata geminiUsageMetadata = this.usageMetadata;
        return iHashCode + (geminiUsageMetadata != null ? geminiUsageMetadata.hashCode() : 0);
    }

    public String toString() {
        return "GeminiGenerateResponse(candidates=" + this.candidates + ", usageMetadata=" + this.usageMetadata + ")";
    }

    public /* synthetic */ GeminiGenerateResponse(List list, GeminiUsageMetadata geminiUsageMetadata, int i, AbstractC0949cl abstractC0949cl) {
        this(list, (i & 2) != 0 ? null : geminiUsageMetadata);
    }
}
