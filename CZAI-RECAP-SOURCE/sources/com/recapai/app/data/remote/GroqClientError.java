package com.recapai.app.data.remote;

import a.AbstractC2146s70;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class GroqClientError extends IOException {
    public static final int $stable = 0;
    private final int httpCode;

    public GroqClientError(int i) {
        super(AbstractC2146s70.h(i, "Groq transcription failed (HTTP ", ")"));
        this.httpCode = i;
    }

    public final int getHttpCode() {
        return this.httpCode;
    }
}
