package com.recapai.app.data.remote;

import a.AbstractC0155Dy;

/* JADX INFO: loaded from: classes.dex */
public final class OpenRouterKeyInfoResponse {
    public static final int $stable = 0;
    private final OpenRouterKeyInfoData data;

    public OpenRouterKeyInfoResponse(OpenRouterKeyInfoData openRouterKeyInfoData) {
        this.data = openRouterKeyInfoData;
    }

    public static /* synthetic */ OpenRouterKeyInfoResponse copy$default(OpenRouterKeyInfoResponse openRouterKeyInfoResponse, OpenRouterKeyInfoData openRouterKeyInfoData, int i, Object obj) {
        if ((i & 1) != 0) {
            openRouterKeyInfoData = openRouterKeyInfoResponse.data;
        }
        return openRouterKeyInfoResponse.copy(openRouterKeyInfoData);
    }

    public final OpenRouterKeyInfoData component1() {
        return this.data;
    }

    public final OpenRouterKeyInfoResponse copy(OpenRouterKeyInfoData openRouterKeyInfoData) {
        return new OpenRouterKeyInfoResponse(openRouterKeyInfoData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OpenRouterKeyInfoResponse) && AbstractC0155Dy.n(this.data, ((OpenRouterKeyInfoResponse) obj).data);
    }

    public final OpenRouterKeyInfoData getData() {
        return this.data;
    }

    public int hashCode() {
        OpenRouterKeyInfoData openRouterKeyInfoData = this.data;
        if (openRouterKeyInfoData == null) {
            return 0;
        }
        return openRouterKeyInfoData.hashCode();
    }

    public String toString() {
        return "OpenRouterKeyInfoResponse(data=" + this.data + ")";
    }
}
