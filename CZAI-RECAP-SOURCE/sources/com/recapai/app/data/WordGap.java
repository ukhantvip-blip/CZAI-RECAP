package com.recapai.app.data;

import a.LM;

/* JADX INFO: loaded from: classes.dex */
public final class WordGap {
    public static final int $stable = 0;
    private final long endMs;
    private final long startMs;

    public WordGap(long j, long j2) {
        this.startMs = j;
        this.endMs = j2;
    }

    public static /* synthetic */ WordGap copy$default(WordGap wordGap, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = wordGap.startMs;
        }
        if ((i & 2) != 0) {
            j2 = wordGap.endMs;
        }
        return wordGap.copy(j, j2);
    }

    public final long component1() {
        return this.startMs;
    }

    public final long component2() {
        return this.endMs;
    }

    public final WordGap copy(long j, long j2) {
        return new WordGap(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WordGap)) {
            return false;
        }
        WordGap wordGap = (WordGap) obj;
        return this.startMs == wordGap.startMs && this.endMs == wordGap.endMs;
    }

    public final double getDurationSec() {
        return (this.endMs - this.startMs) / 1000.0d;
    }

    public final long getEndMs() {
        return this.endMs;
    }

    public final long getStartMs() {
        return this.startMs;
    }

    public int hashCode() {
        return Long.hashCode(this.endMs) + (Long.hashCode(this.startMs) * 31);
    }

    public String toString() {
        return LM.j(this.endMs, ")", LM.s("WordGap(startMs=", this.startMs, ", endMs="));
    }
}
