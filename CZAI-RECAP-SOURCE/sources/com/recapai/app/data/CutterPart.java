package com.recapai.app.data;

import a.LM;

/* JADX INFO: loaded from: classes.dex */
public final class CutterPart {
    public static final int $stable = 0;
    private final long endMs;
    private final long startMs;

    public CutterPart(long j, long j2) {
        this.startMs = j;
        this.endMs = j2;
    }

    public static /* synthetic */ CutterPart copy$default(CutterPart cutterPart, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = cutterPart.startMs;
        }
        if ((i & 2) != 0) {
            j2 = cutterPart.endMs;
        }
        return cutterPart.copy(j, j2);
    }

    public final long component1() {
        return this.startMs;
    }

    public final long component2() {
        return this.endMs;
    }

    public final CutterPart copy(long j, long j2) {
        return new CutterPart(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutterPart)) {
            return false;
        }
        CutterPart cutterPart = (CutterPart) obj;
        return this.startMs == cutterPart.startMs && this.endMs == cutterPart.endMs;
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
        return LM.j(this.endMs, ")", LM.s("CutterPart(startMs=", this.startMs, ", endMs="));
    }
}
