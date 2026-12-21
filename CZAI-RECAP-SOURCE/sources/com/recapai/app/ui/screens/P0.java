package com.recapai.app.ui.screens;

import a.InterfaceC0721Zt;
import com.recapai.app.domain.render.RenderSettings;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class P0 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3168a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ P0(boolean z, int i) {
        this.f3168a = i;
        this.b = z;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f3168a) {
            case 0:
                return RenderScreenKt$ToolPanel$5$2.invoke$lambda$73$lambda$55$lambda$54$lambda$53(this.b, (RenderSettings) obj);
            case 1:
                return RenderScreenKt$ToolPanel$5$2$1$20.invoke$lambda$2$lambda$1$lambda$0(this.b, (RenderSettings) obj);
            case 2:
                return RenderScreenKt$ToolPanel$5$2$1$21.invoke$lambda$2$lambda$1$lambda$0(this.b, (RenderSettings) obj);
            case 3:
                return RenderScreenKt$ToolPanel$5$2$1$22.invoke$lambda$2$lambda$1$lambda$0(this.b, (RenderSettings) obj);
            case 4:
                return RenderScreenKt$ToolPanel$5$2$1$23.invoke$lambda$2$lambda$1$lambda$0(this.b, (RenderSettings) obj);
            case 5:
                return RenderScreenKt$ToolPanel$5$2$1$24.invoke$lambda$2$lambda$1$lambda$0(this.b, (RenderSettings) obj);
            case 6:
                return RenderScreenKt$ToolPanel$5$2$1$28$2.invoke$lambda$2$lambda$1$lambda$0(this.b, (RenderSettings) obj);
            default:
                return RenderViewModel.AnonymousClass7.invokeSuspend$lambda$0(this.b, (RenderSettings) obj);
        }
    }
}
