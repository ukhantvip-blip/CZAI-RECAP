package com.recapai.app.ui.screens;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import a.AbstractC2146s70;

/* JADX INFO: loaded from: classes2.dex */
public final class PauseEntrySample {
    public static final int $stable = 0;
    private final long atMs;
    private final double diff;
    private final boolean pixelsMatchSettled;
    private final SelfTestRect rect;
    private final boolean rectMatchesPlaying;
    private final boolean reliable;

    public PauseEntrySample(long j, boolean z, boolean z2, boolean z3, SelfTestRect selfTestRect, double d) {
        this.atMs = j;
        this.rectMatchesPlaying = z;
        this.pixelsMatchSettled = z2;
        this.reliable = z3;
        this.rect = selfTestRect;
        this.diff = d;
    }

    public final long component1() {
        return this.atMs;
    }

    public final boolean component2() {
        return this.rectMatchesPlaying;
    }

    public final boolean component3() {
        return this.pixelsMatchSettled;
    }

    public final boolean component4() {
        return this.reliable;
    }

    public final SelfTestRect component5() {
        return this.rect;
    }

    public final double component6() {
        return this.diff;
    }

    public final PauseEntrySample copy(long j, boolean z, boolean z2, boolean z3, SelfTestRect selfTestRect, double d) {
        return new PauseEntrySample(j, z, z2, z3, selfTestRect, d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PauseEntrySample)) {
            return false;
        }
        PauseEntrySample pauseEntrySample = (PauseEntrySample) obj;
        return this.atMs == pauseEntrySample.atMs && this.rectMatchesPlaying == pauseEntrySample.rectMatchesPlaying && this.pixelsMatchSettled == pauseEntrySample.pixelsMatchSettled && this.reliable == pauseEntrySample.reliable && AbstractC0155Dy.n(this.rect, pauseEntrySample.rect) && Double.compare(this.diff, pauseEntrySample.diff) == 0;
    }

    public final long getAtMs() {
        return this.atMs;
    }

    public final double getDiff() {
        return this.diff;
    }

    public final boolean getPixelsMatchSettled() {
        return this.pixelsMatchSettled;
    }

    public final SelfTestRect getRect() {
        return this.rect;
    }

    public final boolean getRectMatchesPlaying() {
        return this.rectMatchesPlaying;
    }

    public final boolean getReliable() {
        return this.reliable;
    }

    public int hashCode() {
        int iE = AbstractC2146s70.e(AbstractC2146s70.e(AbstractC2146s70.e(Long.hashCode(this.atMs) * 31, 31, this.rectMatchesPlaying), 31, this.pixelsMatchSettled), 31, this.reliable);
        SelfTestRect selfTestRect = this.rect;
        return Double.hashCode(this.diff) + ((iE + (selfTestRect == null ? 0 : selfTestRect.hashCode())) * 31);
    }

    public String toString() {
        return "PauseEntrySample(atMs=" + this.atMs + ", rectMatchesPlaying=" + this.rectMatchesPlaying + ", pixelsMatchSettled=" + this.pixelsMatchSettled + ", reliable=" + this.reliable + ", rect=" + this.rect + ", diff=" + this.diff + ")";
    }

    public /* synthetic */ PauseEntrySample(long j, boolean z, boolean z2, boolean z3, SelfTestRect selfTestRect, double d, int i, AbstractC0949cl abstractC0949cl) {
        this(j, z, z2, z3, (i & 16) != 0 ? null : selfTestRect, (i & 32) != 0 ? Double.NaN : d);
    }
}
