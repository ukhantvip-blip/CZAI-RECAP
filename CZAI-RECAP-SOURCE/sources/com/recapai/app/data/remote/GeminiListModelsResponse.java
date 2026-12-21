package com.recapai.app.data.remote;

import a.AbstractC0155Dy;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class GeminiListModelsResponse {
    public static final int $stable = 8;
    private final List<GeminiModelInfo> models;

    public GeminiListModelsResponse(List<GeminiModelInfo> list) {
        this.models = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GeminiListModelsResponse copy$default(GeminiListModelsResponse geminiListModelsResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = geminiListModelsResponse.models;
        }
        return geminiListModelsResponse.copy(list);
    }

    public final List<GeminiModelInfo> component1() {
        return this.models;
    }

    public final GeminiListModelsResponse copy(List<GeminiModelInfo> list) {
        return new GeminiListModelsResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GeminiListModelsResponse) && AbstractC0155Dy.n(this.models, ((GeminiListModelsResponse) obj).models);
    }

    public final List<GeminiModelInfo> getModels() {
        return this.models;
    }

    public int hashCode() {
        List<GeminiModelInfo> list = this.models;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "GeminiListModelsResponse(models=" + this.models + ")";
    }
}
