package com.recapai.app.data.remote;

import a.AbstractC0155Dy;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class OpenRouterListModelsResponse {
    public static final int $stable = 8;
    private final List<OpenRouterModelInfo> data;

    public OpenRouterListModelsResponse(List<OpenRouterModelInfo> list) {
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OpenRouterListModelsResponse copy$default(OpenRouterListModelsResponse openRouterListModelsResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = openRouterListModelsResponse.data;
        }
        return openRouterListModelsResponse.copy(list);
    }

    public final List<OpenRouterModelInfo> component1() {
        return this.data;
    }

    public final OpenRouterListModelsResponse copy(List<OpenRouterModelInfo> list) {
        return new OpenRouterListModelsResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OpenRouterListModelsResponse) && AbstractC0155Dy.n(this.data, ((OpenRouterListModelsResponse) obj).data);
    }

    public final List<OpenRouterModelInfo> getData() {
        return this.data;
    }

    public int hashCode() {
        List<OpenRouterModelInfo> list = this.data;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "OpenRouterListModelsResponse(data=" + this.data + ")";
    }
}
