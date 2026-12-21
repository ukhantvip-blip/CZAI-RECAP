package com.recapai.app.data.license;

import a.AbstractC0155Dy;
import a.InterfaceC0172Ep;

/* JADX INFO: loaded from: classes.dex */
public enum LockReason {
    NO_LICENSE,
    EXPIRED,
    SUSPENDED,
    CLOCK_TAMPERED,
    OFFLINE_EXPIRED,
    NEEDS_ONLINE,
    INVALID_TOKEN,
    DEVICE_BLOCKED,
    TOKEN_UNREADABLE;

    private static final /* synthetic */ InterfaceC0172Ep $ENTRIES = AbstractC0155Dy.E(values());

    public static InterfaceC0172Ep getEntries() {
        return $ENTRIES;
    }
}
