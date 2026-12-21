package com.recapai.app.data.remote;

import a.AbstractC0329Kq;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class GroqAllKeysRejected extends IOException {
    public static final int $stable = 0;
    private final int triedKeys;

    public GroqAllKeysRejected(int i, int i2) {
        super(AbstractC0329Kq.g("Groq transcription failed (HTTP ", i2, ", all ", i, " keys rejected)"));
        this.triedKeys = i;
    }

    public final int getTriedKeys() {
        return this.triedKeys;
    }
}
