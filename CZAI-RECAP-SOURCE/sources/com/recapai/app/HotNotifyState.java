package com.recapai.app;

import a.AbstractC0949cl;
import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: loaded from: classes.dex */
public final class HotNotifyState {
    public static final int $stable = 8;
    private boolean fired;
    private final float rearmC;
    private final float thresholdC;

    /* JADX WARN: Illegal instructions before constructor call */
    public HotNotifyState() {
        float f = CrownDrawing.CENTER_Y_DP;
        this(f, f, 3, null);
    }

    public final boolean onTemperature(Float f) {
        if (f == null) {
            return false;
        }
        if (!this.fired && f.floatValue() >= this.thresholdC) {
            this.fired = true;
            return true;
        }
        if (this.fired && f.floatValue() <= this.rearmC) {
            this.fired = false;
        }
        return false;
    }

    public final void reset() {
        this.fired = false;
    }

    public HotNotifyState(float f, float f2) {
        this.thresholdC = f;
        this.rearmC = f2;
    }

    public /* synthetic */ HotNotifyState(float f, float f2, int i, AbstractC0949cl abstractC0949cl) {
        this((i & 1) != 0 ? 43.0f : f, (i & 2) != 0 ? 39.0f : f2);
    }
}
