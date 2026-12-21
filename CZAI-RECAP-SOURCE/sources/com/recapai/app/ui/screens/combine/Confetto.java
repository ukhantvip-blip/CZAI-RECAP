package com.recapai.app.ui.screens.combine;

import a.AbstractC0949cl;

/* JADX INFO: loaded from: classes2.dex */
final class Confetto {
    private final float angle;
    private final long color;
    private final float delay;
    private final float dist;
    private final float spin;

    public /* synthetic */ Confetto(float f, float f2, long j, float f3, float f4, AbstractC0949cl abstractC0949cl) {
        this(f, f2, j, f3, f4);
    }

    public final float getAngle() {
        return this.angle;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m244getColor0d7_KjU() {
        return this.color;
    }

    public final float getDelay() {
        return this.delay;
    }

    public final float getDist() {
        return this.dist;
    }

    public final float getSpin() {
        return this.spin;
    }

    private Confetto(float f, float f2, long j, float f3, float f4) {
        this.angle = f;
        this.dist = f2;
        this.color = j;
        this.spin = f3;
        this.delay = f4;
    }
}
