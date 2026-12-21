package com.recapai.app.ui.screens;

import a.InterfaceC0695Yt;
import a.InterfaceC0721Zt;
import a.ZI;

/* JADX INFO: renamed from: com.recapai.app.ui.screens.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3224d1 implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3199a;
    public final /* synthetic */ InterfaceC0721Zt b;
    public final /* synthetic */ ZI c;

    public /* synthetic */ C3224d1(InterfaceC0721Zt interfaceC0721Zt, ZI zi, int i) {
        this.f3199a = i;
        this.b = interfaceC0721Zt;
        this.c = zi;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f3199a) {
            case 0:
                return SettingsScreenKt.AnonymousClass1.C00231.invoke$lambda$5$lambda$4$lambda$3$lambda$2(this.b, this.c);
            case 1:
                return SettingsScreenKt.C31031.C00251.invoke$lambda$8$lambda$7$lambda$6$lambda$5(this.b, this.c);
            case 2:
                return SettingsScreenKt.C31061.C00281.invoke$lambda$8$lambda$7$lambda$6$lambda$5(this.b, this.c);
            default:
                return TranslationScreenKt.AnonymousClass3.invoke$lambda$11$lambda$8$lambda$7$lambda$6(this.b, this.c);
        }
    }
}
