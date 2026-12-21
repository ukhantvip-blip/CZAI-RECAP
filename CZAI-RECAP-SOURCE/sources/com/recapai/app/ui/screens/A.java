package com.recapai.app.ui.screens;

import a.C0761aM;
import a.IU;
import a.InterfaceC0721Zt;
import a.InterfaceC2608y40;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3123a;
    public final /* synthetic */ IU b;
    public final /* synthetic */ InterfaceC2608y40 c;

    public /* synthetic */ A(IU iu, InterfaceC2608y40 interfaceC2608y40, int i) {
        this.f3123a = i;
        this.b = iu;
        this.c = interfaceC2608y40;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f3123a) {
            case 0:
                return EpisodeMakerScreenKt$CutterPreviewCard$11$1$1$12$1.invokeSuspend$lambda$0(this.b, this.c, (C0761aM) obj);
            case 1:
                return EpisodeMakerScreenKt$CutterPreviewCard$11$1$1$17$1.invokeSuspend$lambda$0(this.b, this.c, (C0761aM) obj);
            default:
                return EpisodeMakerScreenKt$CutterPreviewCard$11$1$1$22$1.invokeSuspend$lambda$0(this.b, this.c, (C0761aM) obj);
        }
    }
}
