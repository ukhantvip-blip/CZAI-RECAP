package com.recapai.app.ui.screens;

import a.EI;
import a.InterfaceC0721Zt;

/* JADX INFO: renamed from: com.recapai.app.ui.screens.m1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3252m1 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3226a;
    public final /* synthetic */ EI b;

    public /* synthetic */ C3252m1(EI ei, int i) {
        this.f3226a = i;
        this.b = ei;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        int i = this.f3226a;
        float fFloatValue = ((Float) obj).floatValue();
        switch (i) {
            case 0:
                return StorageScreenKt$StorageSettingsScreen$startCleaning$1.invokeSuspend$lambda$4(this.b, fFloatValue);
            default:
                return StorageScreenKt$StorageSettingsScreen$startCleaning$1.AnonymousClass4.invokeSuspend$lambda$0(this.b, fFloatValue);
        }
    }
}
