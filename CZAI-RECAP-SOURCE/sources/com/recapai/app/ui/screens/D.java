package com.recapai.app.ui.screens;

import a.InterfaceC0721Zt;
import com.recapai.app.domain.render.RenderSettings;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class D implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3132a;
    public final /* synthetic */ double b;
    public final /* synthetic */ double c;

    public /* synthetic */ D(int i, double d, double d2) {
        this.f3132a = i;
        this.b = d;
        this.c = d2;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f3132a) {
            case 0:
                return EpisodeMakerScreenKt$EpisodeMakerScreen$8$2.invoke$lambda$44$lambda$14$lambda$13$lambda$12(this.b, this.c, (RenderSettings) obj);
            default:
                return EpisodeMakerScreenKt$EpisodeMakerScreen$8$2.invoke$lambda$44$lambda$8$lambda$7$lambda$6(this.b, this.c, (RenderSettings) obj);
        }
    }
}
