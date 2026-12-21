package com.recapai.app.ui.screens;

import a.InterfaceC0721Zt;
import com.recapai.app.domain.render.RenderSettings;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class W0 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3181a;
    public final /* synthetic */ RatioChipSpec b;

    public /* synthetic */ W0(RatioChipSpec ratioChipSpec, int i) {
        this.f3181a = i;
        this.b = ratioChipSpec;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f3181a) {
            case 0:
                return RenderScreenKt$ToolPanel$5$2.invoke$lambda$73$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(this.b, (RenderSettings) obj);
            default:
                return RenderScreenKt$ToolPanel$5$2.invoke$lambda$73$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(this.b, (RenderSettings) obj);
        }
    }
}
