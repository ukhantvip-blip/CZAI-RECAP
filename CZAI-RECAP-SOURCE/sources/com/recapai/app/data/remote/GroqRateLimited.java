package com.recapai.app.data.remote;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class GroqRateLimited extends IOException {
    public static final int $stable = 0;
    private final Long retryAfterSec;

    public GroqRateLimited(Long l) {
        super("Groq transcription failed (HTTP 429)");
        this.retryAfterSec = l;
    }

    public final Long getRetryAfterSec() {
        return this.retryAfterSec;
    }
}
