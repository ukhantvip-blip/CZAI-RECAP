package com.recapai.app.ui.screens;

import a.InterfaceC0695Yt;
import a.ZI;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3165a;
    public final /* synthetic */ InterfaceC0695Yt b;
    public final /* synthetic */ ZI c;

    public /* synthetic */ O(InterfaceC0695Yt interfaceC0695Yt, ZI zi, int i) {
        this.f3165a = i;
        this.b = interfaceC0695Yt;
        this.c = zi;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f3165a) {
            case 0:
                return HistoryScreenKt$ProjectRow$1$1$2$2$4.invoke$lambda$1$lambda$0(this.b, this.c);
            case 1:
                return HomeScreenKt.AnonymousClass7.invoke$lambda$2$lambda$1(this.b, this.c);
            case 2:
                return SettingsScreenKt$LlmKeyRow$2$2$4.invoke$lambda$1$lambda$0(this.b, this.c);
            default:
                return SettingsScreenKt$LlmKeyRow$2$2$4.invoke$lambda$3$lambda$2(this.b, this.c);
        }
    }
}
