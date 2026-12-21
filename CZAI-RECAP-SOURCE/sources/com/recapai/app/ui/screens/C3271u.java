package com.recapai.app.ui.screens;

import a.InterfaceC0721Zt;
import a.InterfaceC1028dm;
import com.recapai.app.domain.render.RenderSettings;

/* JADX INFO: renamed from: com.recapai.app.ui.screens.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3271u implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3252a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;

    public /* synthetic */ C3271u(int i, float f, float f2) {
        this.f3252a = i;
        this.b = f;
        this.c = f2;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f3252a) {
            case 0:
                return EpisodeMakerScreenKt$CutterPreviewCard$11$1.AnonymousClass1.invoke$lambda$27$lambda$26(this.b, this.c, (InterfaceC1028dm) obj);
            case 1:
                return MusicWaveformViewKt.AnonymousClass2.invoke$lambda$4$lambda$3(this.b, this.c, (InterfaceC1028dm) obj);
            case 2:
                return RenderScreenKt$PreviewCard$15$1$1.AnonymousClass2.AnonymousClass1.invoke$lambda$120$lambda$119(this.b, this.c, (InterfaceC1028dm) obj);
            default:
                return RenderScreenKt$PreviewCard$15$1$1$2$1$27$1.AnonymousClass1.invokeSuspend$applyCaption$lambda$2(this.b, this.c, (RenderSettings) obj);
        }
    }
}
