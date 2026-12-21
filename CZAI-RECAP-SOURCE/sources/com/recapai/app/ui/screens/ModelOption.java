package com.recapai.app.ui.screens;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import a.AbstractC2146s70;
import com.recapai.app.data.LlmProvider;

/* JADX INFO: loaded from: classes2.dex */
public final class ModelOption {
    public static final int $stable = 0;
    private final String displayName;
    private final boolean isFree;
    private final String modelId;
    private final LlmProvider provider;

    public ModelOption(LlmProvider llmProvider, String str, boolean z, String str2) {
        AbstractC0155Dy.u(llmProvider, "provider");
        AbstractC0155Dy.u(str, "modelId");
        AbstractC0155Dy.u(str2, "displayName");
        this.provider = llmProvider;
        this.modelId = str;
        this.isFree = z;
        this.displayName = str2;
    }

    public static /* synthetic */ ModelOption copy$default(ModelOption modelOption, LlmProvider llmProvider, String str, boolean z, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            llmProvider = modelOption.provider;
        }
        if ((i & 2) != 0) {
            str = modelOption.modelId;
        }
        if ((i & 4) != 0) {
            z = modelOption.isFree;
        }
        if ((i & 8) != 0) {
            str2 = modelOption.displayName;
        }
        return modelOption.copy(llmProvider, str, z, str2);
    }

    public final LlmProvider component1() {
        return this.provider;
    }

    public final String component2() {
        return this.modelId;
    }

    public final boolean component3() {
        return this.isFree;
    }

    public final String component4() {
        return this.displayName;
    }

    public final ModelOption copy(LlmProvider llmProvider, String str, boolean z, String str2) {
        AbstractC0155Dy.u(llmProvider, "provider");
        AbstractC0155Dy.u(str, "modelId");
        AbstractC0155Dy.u(str2, "displayName");
        return new ModelOption(llmProvider, str, z, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModelOption)) {
            return false;
        }
        ModelOption modelOption = (ModelOption) obj;
        return this.provider == modelOption.provider && AbstractC0155Dy.n(this.modelId, modelOption.modelId) && this.isFree == modelOption.isFree && AbstractC0155Dy.n(this.displayName, modelOption.displayName);
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getModelId() {
        return this.modelId;
    }

    public final LlmProvider getProvider() {
        return this.provider;
    }

    public final String getProviderLabel() {
        return this.provider.getLabel();
    }

    public int hashCode() {
        return this.displayName.hashCode() + AbstractC2146s70.e(AbstractC2146s70.d(this.provider.hashCode() * 31, 31, this.modelId), 31, this.isFree);
    }

    public final boolean isFree() {
        return this.isFree;
    }

    public String toString() {
        return "ModelOption(provider=" + this.provider + ", modelId=" + this.modelId + ", isFree=" + this.isFree + ", displayName=" + this.displayName + ")";
    }

    public /* synthetic */ ModelOption(LlmProvider llmProvider, String str, boolean z, String str2, int i, AbstractC0949cl abstractC0949cl) {
        this(llmProvider, str, (i & 4) != 0 ? true : z, (i & 8) != 0 ? str : str2);
    }
}
