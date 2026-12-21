package com.recapai.app.data;

import a.AbstractC0155Dy;
import a.InterfaceC0172Ep;

/* JADX INFO: loaded from: classes.dex */
public enum RateLimitScope {
    PER_MINUTE,
    PER_DAY,
    UNKNOWN;

    private static final /* synthetic */ InterfaceC0172Ep $ENTRIES = AbstractC0155Dy.E(values());

    public static InterfaceC0172Ep getEntries() {
        return $ENTRIES;
    }
}
