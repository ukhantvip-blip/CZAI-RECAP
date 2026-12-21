package com.recapai.app.data.remote;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class OpenRouterChatResponse {
    public static final int $stable = 8;
    private final List<OpenRouterChoice> choices;
    private final OpenRouterUsage usage;

    public OpenRouterChatResponse(List<OpenRouterChoice> list, OpenRouterUsage openRouterUsage) {
        this.choices = list;
        this.usage = openRouterUsage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OpenRouterChatResponse copy$default(OpenRouterChatResponse openRouterChatResponse, List list, OpenRouterUsage openRouterUsage, int i, Object obj) {
        if ((i & 1) != 0) {
            list = openRouterChatResponse.choices;
        }
        if ((i & 2) != 0) {
            openRouterUsage = openRouterChatResponse.usage;
        }
        return openRouterChatResponse.copy(list, openRouterUsage);
    }

    public final List<OpenRouterChoice> component1() {
        return this.choices;
    }

    public final OpenRouterUsage component2() {
        return this.usage;
    }

    public final OpenRouterChatResponse copy(List<OpenRouterChoice> list, OpenRouterUsage openRouterUsage) {
        return new OpenRouterChatResponse(list, openRouterUsage);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenRouterChatResponse)) {
            return false;
        }
        OpenRouterChatResponse openRouterChatResponse = (OpenRouterChatResponse) obj;
        return AbstractC0155Dy.n(this.choices, openRouterChatResponse.choices) && AbstractC0155Dy.n(this.usage, openRouterChatResponse.usage);
    }

    public final List<OpenRouterChoice> getChoices() {
        return this.choices;
    }

    public final OpenRouterUsage getUsage() {
        return this.usage;
    }

    public int hashCode() {
        List<OpenRouterChoice> list = this.choices;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        OpenRouterUsage openRouterUsage = this.usage;
        return iHashCode + (openRouterUsage != null ? openRouterUsage.hashCode() : 0);
    }

    public String toString() {
        return "OpenRouterChatResponse(choices=" + this.choices + ", usage=" + this.usage + ")";
    }

    public /* synthetic */ OpenRouterChatResponse(List list, OpenRouterUsage openRouterUsage, int i, AbstractC0949cl abstractC0949cl) {
        this(list, (i & 2) != 0 ? null : openRouterUsage);
    }
}
