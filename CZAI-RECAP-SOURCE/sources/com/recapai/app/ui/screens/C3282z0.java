package com.recapai.app.ui.screens;

import a.InterfaceC0721Zt;
import a.ZI;

/* JADX INFO: renamed from: com.recapai.app.ui.screens.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3282z0 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3268a;
    public final /* synthetic */ ZI b;
    public final /* synthetic */ ZI c;

    public /* synthetic */ C3282z0(ZI zi, ZI zi2, int i) {
        this.f3268a = i;
        this.b = zi;
        this.c = zi2;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f3268a) {
            case 0:
                return RenderScreenKt$PreviewCard$seekRowContent$1.invoke$lambda$13$lambda$1$lambda$0(this.b, this.c, ((Float) obj).floatValue());
            case 1:
                return RenderScreenKt$ReadyScreen$5$1$2.invoke$lambda$98$lambda$89$lambda$86$lambda$85(this.b, this.c, ((Float) obj).floatValue());
            case 2:
                return SettingsScreenKt.C31031.C00251.invoke$lambda$8$lambda$1$lambda$0(this.b, this.c, (String) obj);
            default:
                return SettingsScreenKt.C31061.C00281.invoke$lambda$8$lambda$1$lambda$0(this.b, this.c, (String) obj);
        }
    }
}
