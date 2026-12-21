package com.recapai.app.ui.screens;

import a.InterfaceC0721Zt;
import a.InterfaceC1028dm;
import com.recapai.app.domain.render.RenderSettings;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O0 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3166a;
    public final /* synthetic */ int b;

    public /* synthetic */ O0(int i, int i2) {
        this.f3166a = i2;
        this.b = i;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f3166a) {
            case 0:
                return RenderScreenKt$ToolPanel$5$2.invoke$lambda$73$lambda$36$lambda$35$lambda$34(this.b, (RenderSettings) obj);
            case 1:
                return RenderScreenKt$ToolPanel$5$2.invoke$lambda$73$lambda$43$lambda$42$lambda$41(this.b, (RenderSettings) obj);
            case 2:
                return RenderScreenKt$ToolPanel$5$2.invoke$lambda$73$lambda$68$lambda$67$lambda$66$lambda$65$lambda$64(this.b, (RenderSettings) obj);
            case 3:
                return RenderScreenKt$ToolPanel$5$2.invoke$lambda$73$lambda$52$lambda$51$lambda$50(this.b, (RenderSettings) obj);
            case 4:
                return RenderScreenKt$ToolPanel$5$2.invoke$lambda$73$lambda$49$lambda$48$lambda$47(this.b, (RenderSettings) obj);
            default:
                return ThumbnailMakerScreenKt.C31361.invoke$lambda$1$lambda$0(this.b, (InterfaceC1028dm) obj);
        }
    }
}
