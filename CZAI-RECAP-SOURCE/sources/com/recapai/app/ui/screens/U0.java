package com.recapai.app.ui.screens;

import a.InterfaceC0695Yt;
import a.InterfaceC0721Zt;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class U0 implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3177a;
    public final /* synthetic */ InterfaceC0721Zt b;
    public final /* synthetic */ int c;

    public /* synthetic */ U0(int i, int i2, InterfaceC0721Zt interfaceC0721Zt) {
        this.f3177a = i2;
        this.b = interfaceC0721Zt;
        this.c = i;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f3177a) {
            case 0:
                return RenderScreenKt$ToolPanel$5$2.invoke$lambda$73$lambda$68$lambda$67$lambda$66$lambda$65(this.b, this.c);
            case 1:
                return SettingsScreenKt.C31021.invoke$lambda$17$lambda$14$lambda$13$lambda$12$lambda$9$lambda$8(this.b, this.c);
            case 2:
                return SettingsScreenKt.C31021.invoke$lambda$17$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10(this.b, this.c);
            default:
                return TranslationScreenKt.AnonymousClass2.invoke$lambda$6$lambda$5$lambda$4$lambda$2$lambda$1(this.b, this.c);
        }
    }
}
