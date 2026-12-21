package com.recapai.app.data;

import a.AbstractC0949cl;
import a.LM;

/* JADX INFO: loaded from: classes.dex */
public final class LlmCallTimeoutException extends Exception {
    public static final int $stable = 0;
    private final long timeoutMs;

    public /* synthetic */ LlmCallTimeoutException(long j, Throwable th, int i, AbstractC0949cl abstractC0949cl) {
        this(j, (i & 2) != 0 ? null : th);
    }

    public final long getTimeoutMs() {
        return this.timeoutMs;
    }

    public LlmCallTimeoutException(long j, Throwable th) {
        super(LM.m("LLM call timed out after ", j, "ms"), th);
        this.timeoutMs = j;
    }
}
