package com.recapai.app.data;

import a.AbstractC0155Dy;

/* JADX INFO: loaded from: classes.dex */
public final class AutoCandidate {
    public static final int $stable = 0;
    private final String model;
    private final LlmProvider provider;

    public AutoCandidate(LlmProvider llmProvider, String str) {
        AbstractC0155Dy.u(llmProvider, "provider");
        AbstractC0155Dy.u(str, "model");
        this.provider = llmProvider;
        this.model = str;
    }

    public static /* synthetic */ AutoCandidate copy$default(AutoCandidate autoCandidate, LlmProvider llmProvider, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            llmProvider = autoCandidate.provider;
        }
        if ((i & 2) != 0) {
            str = autoCandidate.model;
        }
        return autoCandidate.copy(llmProvider, str);
    }

    public final LlmProvider component1() {
        return this.provider;
    }

    public final String component2() {
        return this.model;
    }

    public final AutoCandidate copy(LlmProvider llmProvider, String str) {
        AbstractC0155Dy.u(llmProvider, "provider");
        AbstractC0155Dy.u(str, "model");
        return new AutoCandidate(llmProvider, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AutoCandidate)) {
            return false;
        }
        AutoCandidate autoCandidate = (AutoCandidate) obj;
        return this.provider == autoCandidate.provider && AbstractC0155Dy.n(this.model, autoCandidate.model);
    }

    public final String getModel() {
        return this.model;
    }

    public final LlmProvider getProvider() {
        return this.provider;
    }

    public int hashCode() {
        return this.model.hashCode() + (this.provider.hashCode() * 31);
    }

    public String toString() {
        return "AutoCandidate(provider=" + this.provider + ", model=" + this.model + ")";
    }
}
