package com.recapai.app.data.remote;

import a.AbstractC2146s70;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class GroqServerError extends IOException {
    public static final int $stable = 0;
    private final int httpCode;
    private final Long retryAfterSec;

    public GroqServerError(Long l, int i) {
        super(AbstractC2146s70.h(i, "Groq transcription failed (HTTP ", ")"));
        this.retryAfterSec = l;
        this.httpCode = i;
    }

    public final int getHttpCode() {
        return this.httpCode;
    }

    public final Long getRetryAfterSec() {
        return this.retryAfterSec;
    }
}
