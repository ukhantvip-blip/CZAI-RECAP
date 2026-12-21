package com.recapai.app.data.remote;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import a.LM;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class OpenRouterChatRequest {
    public static final int $stable = 8;

    @SerializedName("max_tokens")
    private final Integer maxTokens;
    private final List<OpenRouterMessage> messages;
    private final String model;
    private final OpenRouterReasoning reasoning;

    public OpenRouterChatRequest(String str, List<OpenRouterMessage> list, Integer num, OpenRouterReasoning openRouterReasoning) {
        AbstractC0155Dy.u(str, "model");
        AbstractC0155Dy.u(list, "messages");
        this.model = str;
        this.messages = list;
        this.maxTokens = num;
        this.reasoning = openRouterReasoning;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OpenRouterChatRequest copy$default(OpenRouterChatRequest openRouterChatRequest, String str, List list, Integer num, OpenRouterReasoning openRouterReasoning, int i, Object obj) {
        if ((i & 1) != 0) {
            str = openRouterChatRequest.model;
        }
        if ((i & 2) != 0) {
            list = openRouterChatRequest.messages;
        }
        if ((i & 4) != 0) {
            num = openRouterChatRequest.maxTokens;
        }
        if ((i & 8) != 0) {
            openRouterReasoning = openRouterChatRequest.reasoning;
        }
        return openRouterChatRequest.copy(str, list, num, openRouterReasoning);
    }

    public final String component1() {
        return this.model;
    }

    public final List<OpenRouterMessage> component2() {
        return this.messages;
    }

    public final Integer component3() {
        return this.maxTokens;
    }

    public final OpenRouterReasoning component4() {
        return this.reasoning;
    }

    public final OpenRouterChatRequest copy(String str, List<OpenRouterMessage> list, Integer num, OpenRouterReasoning openRouterReasoning) {
        AbstractC0155Dy.u(str, "model");
        AbstractC0155Dy.u(list, "messages");
        return new OpenRouterChatRequest(str, list, num, openRouterReasoning);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenRouterChatRequest)) {
            return false;
        }
        OpenRouterChatRequest openRouterChatRequest = (OpenRouterChatRequest) obj;
        return AbstractC0155Dy.n(this.model, openRouterChatRequest.model) && AbstractC0155Dy.n(this.messages, openRouterChatRequest.messages) && AbstractC0155Dy.n(this.maxTokens, openRouterChatRequest.maxTokens) && AbstractC0155Dy.n(this.reasoning, openRouterChatRequest.reasoning);
    }

    public final Integer getMaxTokens() {
        return this.maxTokens;
    }

    public final List<OpenRouterMessage> getMessages() {
        return this.messages;
    }

    public final String getModel() {
        return this.model;
    }

    public final OpenRouterReasoning getReasoning() {
        return this.reasoning;
    }

    public int hashCode() {
        int iC = LM.c(this.messages, this.model.hashCode() * 31, 31);
        Integer num = this.maxTokens;
        int iHashCode = (iC + (num == null ? 0 : num.hashCode())) * 31;
        OpenRouterReasoning openRouterReasoning = this.reasoning;
        return iHashCode + (openRouterReasoning != null ? openRouterReasoning.hashCode() : 0);
    }

    public String toString() {
        return "OpenRouterChatRequest(model=" + this.model + ", messages=" + this.messages + ", maxTokens=" + this.maxTokens + ", reasoning=" + this.reasoning + ")";
    }

    public /* synthetic */ OpenRouterChatRequest(String str, List list, Integer num, OpenRouterReasoning openRouterReasoning, int i, AbstractC0949cl abstractC0949cl) {
        this(str, list, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : openRouterReasoning);
    }
}
