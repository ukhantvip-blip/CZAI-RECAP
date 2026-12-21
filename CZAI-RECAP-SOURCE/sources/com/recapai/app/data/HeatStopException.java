package com.recapai.app.data;

import a.J7;

/* JADX INFO: loaded from: classes.dex */
final class HeatStopException extends RuntimeException {
    private final float tempC;

    public HeatStopException(float f) {
        super(J7.i("battery reached ", " °C", f));
        this.tempC = f;
    }

    public final float getTempC() {
        return this.tempC;
    }
}
