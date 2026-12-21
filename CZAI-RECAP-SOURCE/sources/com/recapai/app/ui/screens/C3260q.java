package com.recapai.app.ui.screens;

import a.C1212g7;
import a.InterfaceC0333Ku;
import a.InterfaceC0721Zt;

/* JADX INFO: renamed from: com.recapai.app.ui.screens.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3260q implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3236a;
    public final /* synthetic */ C1212g7 b;
    public final /* synthetic */ float c;

    public /* synthetic */ C3260q(C1212g7 c1212g7, float f, int i) {
        this.f3236a = i;
        this.b = c1212g7;
        this.c = f;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f3236a) {
            case 0:
                return EpisodeMakerScreenKt$CutterPreviewCard$11$1.AnonymousClass1.invoke$lambda$17$lambda$12$lambda$11(this.b, this.c, (InterfaceC0333Ku) obj);
            case 1:
                return EpisodeMakerScreenKt$CutterPreviewCard$11$1.AnonymousClass1.invoke$lambda$20$lambda$19$lambda$18(this.b, this.c, (InterfaceC0333Ku) obj);
            case 2:
                return MusicAnimationsKt$musicRiseIn$1.invoke$lambda$4$lambda$3(this.b, this.c, (InterfaceC0333Ku) obj);
            case 3:
                return RenderScreenKt$PreviewCard$15$1$1.AnonymousClass2.AnonymousClass1.invoke$lambda$115$lambda$113$lambda$112$lambda$111(this.b, this.c, (InterfaceC0333Ku) obj);
            default:
                return RenderScreenKt$PreviewCard$15$1$1.AnonymousClass2.AnonymousClass1.invoke$lambda$118$lambda$117$lambda$116(this.b, this.c, (InterfaceC0333Ku) obj);
        }
    }
}
