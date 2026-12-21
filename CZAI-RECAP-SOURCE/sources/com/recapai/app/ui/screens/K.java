package com.recapai.app.ui.screens;

import a.InterfaceC0721Zt;
import a.InterfaceC1121f00;
import com.recapai.app.domain.render.RenderSettings;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class K implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3153a;
    public final /* synthetic */ String b;

    public /* synthetic */ K(String str, int i) {
        this.f3153a = i;
        this.b = str;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f3153a) {
            case 0:
                return EpisodeMakerScreenKt$EpisodeMakerScreen$8$2.invoke$lambda$44$lambda$33$lambda$32$lambda$31(this.b, (RenderSettings) obj);
            case 1:
                return HomeScreenKt$HomeScreen$7$2$1.invoke$lambda$9$lambda$6$lambda$2$lambda$1$lambda$0(this.b, (InterfaceC1121f00) obj);
            case 2:
                return RenderScreenKt$RenderScreen$launchSelfTest$1.invokeSuspend$lambda$3$lambda$2(this.b, (RenderSettings) obj);
            default:
                return RenderScreenKt$RenderScreen$launchSelfTest$1.invokeSuspend$lambda$11$lambda$10(this.b, (RenderSettings) obj);
        }
    }
}
