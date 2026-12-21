package com.recapai.app.domain.model;

import a.AbstractC0155Dy;
import a.InterfaceC0172Ep;

/* JADX INFO: loaded from: classes.dex */
public enum StepStatus {
    COMPLETED,
    IN_PROGRESS,
    WAITING,
    LOCKED,
    FAILED;

    private static final /* synthetic */ InterfaceC0172Ep $ENTRIES = AbstractC0155Dy.E(values());

    public static InterfaceC0172Ep getEntries() {
        return $ENTRIES;
    }
}
