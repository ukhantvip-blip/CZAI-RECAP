package com.recapai.app.domain.model;

import a.AbstractC0155Dy;

/* JADX INFO: loaded from: classes.dex */
public final class ResolvedDuration {
    public static final int $stable = 0;
    private final long ms;
    private final DurationSource source;

    public ResolvedDuration(long j, DurationSource durationSource) {
        AbstractC0155Dy.u(durationSource, "source");
        this.ms = j;
        this.source = durationSource;
    }

    public static /* synthetic */ ResolvedDuration copy$default(ResolvedDuration resolvedDuration, long j, DurationSource durationSource, int i, Object obj) {
        if ((i & 1) != 0) {
            j = resolvedDuration.ms;
        }
        if ((i & 2) != 0) {
            durationSource = resolvedDuration.source;
        }
        return resolvedDuration.copy(j, durationSource);
    }

    public final long component1() {
        return this.ms;
    }

    public final DurationSource component2() {
        return this.source;
    }

    public final ResolvedDuration copy(long j, DurationSource durationSource) {
        AbstractC0155Dy.u(durationSource, "source");
        return new ResolvedDuration(j, durationSource);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResolvedDuration)) {
            return false;
        }
        ResolvedDuration resolvedDuration = (ResolvedDuration) obj;
        return this.ms == resolvedDuration.ms && this.source == resolvedDuration.source;
    }

    public final long getMs() {
        return this.ms;
    }

    public final DurationSource getSource() {
        return this.source;
    }

    public int hashCode() {
        return this.source.hashCode() + (Long.hashCode(this.ms) * 31);
    }

    public String toString() {
        return "ResolvedDuration(ms=" + this.ms + ", source=" + this.source + ")";
    }
}
