package com.recapai.app.ui.screens;

import a.InterfaceC0721Zt;
import a.InterfaceC1035du;

/* JADX INFO: renamed from: com.recapai.app.ui.screens.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3263s implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3241a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C3263s(Object obj, int i) {
        this.f3241a = i;
        this.b = obj;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3241a) {
            case 0:
                return EpisodeMakerScreenKt$CutterPreviewCard$11$1.AnonymousClass1.invoke$lambda$23$lambda$22((InterfaceC0721Zt) this.b, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
            case 1:
                return RenderScreenKt$PreviewCard$15$1$1.AnonymousClass2.AnonymousClass1.invoke$lambda$129$lambda$128((InterfaceC0721Zt) this.b, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
            default:
                return VoiceoverViewModel.C31871.invokeSuspend$lambda$0((VoiceoverViewModel) this.b, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
        }
    }
}
