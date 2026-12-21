package com.recapai.app.data.secure;

import a.AbstractC0155Dy;
import a.InterfaceC0172Ep;

/* JADX INFO: loaded from: classes.dex */
public enum ApiKeyStatus {
    UNKNOWN,
    WORKS,
    LIMIT_REACHED,
    DAILY_LIMIT,
    NO_FREE_TIER,
    INVALID;

    private static final /* synthetic */ InterfaceC0172Ep $ENTRIES = AbstractC0155Dy.E(values());

    public static InterfaceC0172Ep getEntries() {
        return $ENTRIES;
    }
}
